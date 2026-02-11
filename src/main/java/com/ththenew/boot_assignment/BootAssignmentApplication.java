package com.ththenew.boot_assignment;

import com.ththenew.boot_assignment.ques2.FeatureProperties;
import com.ththenew.boot_assignment.ques2.LoginService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class BootAssignmentApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(BootAssignmentApplication.class, args);

        LoginService loginService = context.getBean(LoginService.class);
        loginService.login("Himanshu");


    }

}
