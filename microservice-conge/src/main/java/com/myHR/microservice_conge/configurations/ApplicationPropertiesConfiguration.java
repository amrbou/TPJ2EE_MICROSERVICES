package com.myHR.microservice_conge.configurations;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("mes-configs")
@RefreshScope
public class ApplicationPropertiesConfiguration {

    private int limitDeConge;

    public int getLimitDeConge() {
        return limitDeConge;
    }

    public void setLimitDeConge(int limitDeConge) {
        this.limitDeConge = limitDeConge;
    }
}