package com.SpringSecurity.spring_security_client.entity.listener;

import com.SpringSecurity.spring_security_client.entity.User;
import com.SpringSecurity.spring_security_client.event.RegistrationCompleteEvent;
import com.SpringSecurity.spring_security_client.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;

import java.util.UUID;

@Slf4j
public class RegistrationCompleteEventListener implements ApplicationListener<RegistrationCompleteEvent> {

    @Autowired
    private UserService userService;
    @Override
    public void onApplicationEvent(RegistrationCompleteEvent event) {
        //Create the verification token for the user with link
       User user=event.getUser();
       String token= UUID.randomUUID().toString();
     userService.saveVerificationTokenForUser(token,user);
        //send the email
        String url=event.getApplicationUrl() + "verifiyregistration="
                                              + token;
        log.info("click the link to verify your account: {}",url);

    }


}
