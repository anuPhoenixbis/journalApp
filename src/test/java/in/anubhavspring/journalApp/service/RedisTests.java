package in.anubhavspring.journalApp.service;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class RedisTests {

    @Autowired
    private RedisTemplate redisTemplate;

    @Disabled("Requires a running Redis instance")
    @Test
    void testSendEmail(){
        redisTemplate.opsForValue().set("email","anubhavbiswas55@gmail.com");//setting a <K,V> pair and then checking for that in the next line


        Object email = redisTemplate.opsForValue().get("email");
        assertEquals("anubhavbiswas55@gmail.com", String.valueOf(email));
    }
}
