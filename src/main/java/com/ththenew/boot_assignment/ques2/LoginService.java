package com.ththenew.boot_assignment.ques2;

import org.springframework.stereotype.Service;

@Service
public class LoginService {
    private final FeatureProperties featureProperties;

    public LoginService(FeatureProperties featureProperties) {
        this.featureProperties = featureProperties;
    }

    public void login(String username) {
        if (!featureProperties.isLoginEnabled()) {
            System.out.println("Login is disabled");
            return;
        }
        System.out.println("Login successful for: " + username);

        System.out.println("Max login attempt allowed: " +
                featureProperties.getMaxLoginAttempt());

        if (featureProperties.isDarkModeEnabled()) {
            System.out.println("Dark mode enabled for user");
        }

        if (featureProperties.isBetaDashboardEnabled()) {
            System.out.println("User can access the beta dashboard");
        }
    }

}
