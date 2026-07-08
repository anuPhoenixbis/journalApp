package in.anubhavspring.journalApp.repository;

import in.anubhavspring.journalApp.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class UserRepoImplementationTest {

    @Autowired
    private UserRepoImplementation userRepo;

    @Test
    public void testGetUsersForSentimentAnalysis() {
        List<User> users = userRepo.getUserForSA();
        assertNotNull(users);

        assertTrue(users.stream().allMatch(u->u.isSentimentAnalysis()));
    }
}
