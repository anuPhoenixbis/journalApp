package in.anubhavspring.journalApp.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import in.anubhavspring.journalApp.api.response.WeatherResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class RedisService {

    private final ObjectMapper objectMapper = new ObjectMapper();//resuing the same object mapper as its thread-safe

    @Autowired
    private RedisTemplate redisTemplate;

//    make the object received as generic, and so we return a generic type as well
    public <T> T get(String key, Class<T> entityClass){
        try {
//        Object obj = redisTemplate.opsForValue().get(key);
//        ObjectMapper objectMapper = new ObjectMapper();//to map objects as KV pairs
//        String jsonValue = objectMapper.writeValueAsString(obj);
//        return objectMapper.readValue(jsonValue,entityClass);//get the obj and convert it to string based on the passed class

            String jsonValue = (String) redisTemplate.opsForValue().get(key);
            if (jsonValue == null) return null;
            return objectMapper.readValue(jsonValue, entityClass);
        } catch (Exception e) {
            log.error(e.getMessage());
            return null;
        }
    }
    public void set(String key, Object obj, Long ttl){//ttl is the expiry time of this KV pair
        try {
//        redisTemplate.opsForValue().set(key,obj.toString(),ttl, TimeUnit.SECONDS);
            String jsonValue = objectMapper.writeValueAsString(obj);
            redisTemplate.opsForValue().set(key, jsonValue, ttl, TimeUnit.SECONDS);
        } catch (Exception e) {
            log.error(e.getMessage());
        }
    }
}
