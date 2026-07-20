package in.anubhavspring.journalApp.controller;

import in.anubhavspring.journalApp.entity.User;
import in.anubhavspring.journalApp.service.UserDetailsServiceImplementation;
import in.anubhavspring.journalApp.service.UserService;
import in.anubhavspring.journalApp.utils.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserDetailsServiceImplementation userDetailsService;

    @Autowired
    private JwtUtil jwtUtil;

//    to check if the REST api works or not for our project
    @GetMapping("/health-check")
    public String healthCheck(){
        return "ok";
    }

//    so that everyone can create a user
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody User user){
        boolean isPassed = userService.saveNewUser(user);

        if(isPassed){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user){
        try{
//        to authenticate the user with there hashed pass
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));

        UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());

        String jwt = jwtUtil.generateToken(userDetails.getUsername());
        return new ResponseEntity<>(jwt,HttpStatus.OK);

        } catch (org.springframework.security.core.AuthenticationException e) {
            log.warn("Authentication Failed for user {}", user.getUsername());
            return new ResponseEntity<>("Incorrect username or password", HttpStatus.BAD_REQUEST);
        }
        catch(Exception e){
            log.error("Exception occurred during login", e);
            return new ResponseEntity<>("Login failed",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
