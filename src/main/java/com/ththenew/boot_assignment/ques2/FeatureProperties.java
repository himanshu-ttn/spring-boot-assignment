package com.ththenew.boot_assignment.ques2;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "feature")
public class FeatureProperties {

    private boolean loginEnabled;
    private boolean darkModeEnabled;
    private boolean betaDashboardEnabled;
    private int maxLoginAttempts;

    public boolean isLoginEnabled() {
        return loginEnabled;
    }

    public void setLoginEnabled(boolean loginEnabled) {
        this.loginEnabled = loginEnabled;
    }

    public boolean isDarkModeEnabled() {
        return darkModeEnabled;
    }

    public void setDarkModeEnabled(boolean darkModeEnabled) {
        this.darkModeEnabled = darkModeEnabled;
    }

    public boolean isBetaDashboardEnabled() {
        return betaDashboardEnabled;
    }

    public void setBetaDashboardEnabled(boolean betaDashboardEnabled) {
        this.betaDashboardEnabled = betaDashboardEnabled;
    }

    public int getMaxLoginAttempt() {
        return maxLoginAttempts;
    }

    public void setMaxLoginAttempts(int maxLoginAttempts) {
        this.maxLoginAttempts = maxLoginAttempts;
    }
}
