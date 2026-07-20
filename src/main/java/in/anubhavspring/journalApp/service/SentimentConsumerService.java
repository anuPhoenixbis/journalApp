package in.anubhavspring.journalApp.service;

import in.anubhavspring.journalApp.model.SentimentData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class SentimentConsumerService {

    @Autowired
    private EmailService emailService;

//    here we handle the logic of the kafka consumer
    @KafkaListener(topics = "weekly_sentiments", groupId = "weekly_sentiment_group")
    public void listenSentimentData(SentimentData sentimentData) {
        sendEmail(sentimentData);
    }

    private void sendEmail(SentimentData sentimentData) {
        emailService.sendMail(sentimentData.getEmail(), "Sentiment for previous week", sentimentData.getSentiment());
    }
}
