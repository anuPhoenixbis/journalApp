package in.anubhavspring.journalApp.scheduler;

import in.anubhavspring.journalApp.cache.AppCache;
import in.anubhavspring.journalApp.entity.JournalEntry;
import in.anubhavspring.journalApp.entity.User;
import in.anubhavspring.journalApp.enums.Sentiment;
import in.anubhavspring.journalApp.model.SentimentData;
import in.anubhavspring.journalApp.repository.UserRepoImplementation;
import in.anubhavspring.journalApp.service.EmailService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Component
public class UserScheduler {

    @Autowired
    private UserRepoImplementation userRepo;

    @Autowired
    private AppCache appCache;

    @Autowired
    private EmailService emailService;

    @Autowired
    private KafkaTemplate<String, SentimentData> kafkaTemplate;

    @Scheduled(cron = "0 0 17 * * SUN", zone = "Asia/Kolkata")
    public void fetchUsersAndSendMail(){
        List<User> users = userRepo.getUserForSA();
        LocalDateTime cutoff = LocalDateTime.now().minus(7,ChronoUnit.DAYS);
        for(User user : users){
            List<JournalEntry> journalEntries = user.getJournalEntries();//fetch the journal entries for each user to do the SA
            List<Sentiment> filteredEntries = journalEntries
                    .stream()
                    .filter(x->x.getDate()!=null && x.getDate().isAfter(cutoff))
                    .map(x->x.getSentiment())
                    .collect(Collectors.toList());
//            filtered entries which is written from now to 7 days ago and just get there content

//            join and create a single string to be passed in the SA model
//            String entry = String.join(" ",filteredEntries);
//
//            String sentiment =  sentimentAnalysisService.getSentiment(entry);//get the sentiment from the model

//            to get the sentiment which appeared the most
            Map<Sentiment,Integer> sentimentCounts = new HashMap<>();
            for(Sentiment sentiment : filteredEntries){
                if(sentiment!=null) sentimentCounts.put(sentiment,sentimentCounts.getOrDefault(sentiment,0)+1);
            }

            if (sentimentCounts.isEmpty()) {
                continue;
            }

            Sentiment mostFrequentSentiment = Collections.max(sentimentCounts.entrySet(), Map.Entry.comparingByValue()).getKey();

//            pass the email to the users
            if(mostFrequentSentiment != null){
                try{
//                    using kafka brokers to send the email
                    SentimentData sentimentData = SentimentData.builder().email(user.getEmail()).sentiment("Sentiment for last 7 days: "+mostFrequentSentiment.name()).build();
                    try{
                        //if kafka fails we use regular emailService as a fallback
                        kafkaTemplate.send("weekly_sentiments",sentimentData.getEmail(),sentimentData).get();//get() allows us to await the kafka synchronously so the fallback is triggered only when its needed to

                    }catch (Exception e){
                        emailService.sendMail(sentimentData.getEmail(),"Sentiment for last 7 days", sentimentData.getSentiment());
                    }
                } catch (Exception e) {
                    log.error("Failed to send mail for last 7 days to {}", user.getEmail(), e);//sending email using kafka brokers
                }
            }
        }
    }

//    refresh the cache using cron jobs
    @Scheduled(cron = "0 */10 * * * *", zone = "Asia/Kolkata")
    public void clearAppCache(){
        appCache.init();//re-loads the cache
    }
}
