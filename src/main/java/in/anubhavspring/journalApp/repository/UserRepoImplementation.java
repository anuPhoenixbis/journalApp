package in.anubhavspring.journalApp.repository;

import in.anubhavspring.journalApp.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class UserRepoImplementation {

//    to fetch the users whose emails are present and opted for sentiment analysis
//    since it's a complex query than getter and setter we will use criteria to do it

    /**
     * Criteria -> WHAT conditions should match?
     * Query    -> Combines criteria + options (limit, sort, skip, etc.)
     *
     * MongoRepository  -> Easy CRUD
     * MongoTemplate    -> Full control over MongoDB
     *
     * basically with mongoTemplate we don't have to create Repos to save entries or docs
     * we can do that all in one place we just have to add in the class where we wanna save it.
     * On top of that huge level of flexibility and query transparency
     */

    @Autowired
    private MongoTemplate mongoTemplate;

    public List<User> getUserForSA(){
        final String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        Criteria criteria = Criteria
                .where("email")
                .regex(emailRegex);
        Query query = new Query();
        query.addCriteria(criteria);
        query.addCriteria(Criteria.where("sentimentAnalysis").is(true));

        List<User> users = mongoTemplate.find(query, User.class);


        return users;
    }

//    we will integrate cron jobs to send a mail to some xyz users for there sentiment analysis
}
