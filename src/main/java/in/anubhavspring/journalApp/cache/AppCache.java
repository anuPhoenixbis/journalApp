package in.anubhavspring.journalApp.cache;

import in.anubhavspring.journalApp.entity.ConfigJournalAppEntity;
import in.anubhavspring.journalApp.repository.ConfigJournalAppRepo;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class AppCache {

    public enum keys{
        WEATHER_API;
    }

    public Map<String,String> cache;//we shouldn't initialize here if the things get changed in db then, this isn't re-initialized
//    and we will have duplicate configuration k,v pairs, to avoid that initialize them in the postConstruct fn

    @Autowired
    private ConfigJournalAppRepo configJournalAppRepo;

//    whenever this AppCache bean is created
//    this postConstruct annotated method gets initialized and cache on the client side
//    so if pass in those API db call here they on startup there is a bit of latency as the db is being made and cached
//    after that the API url is reused from the cache of the client

//    refresh this cache every passing of certain time using cron as after all its cache we have to refresh is after some time
    @PostConstruct
    public void init(){
        cache = new HashMap<>();//to avoid dupe keys re-initialize here
//        to get all the <K,V> pairs here from the db cache
        List<ConfigJournalAppEntity> all = configJournalAppRepo.findAll();
        for(ConfigJournalAppEntity c : all){
//            now every k,v pair is copied to the cache map and hence cached
            cache.put(c.getKey(),c.getValue());
        }
    }
}
