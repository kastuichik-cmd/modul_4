package com.service.message.bean;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty (name = "feature.toggle.enable", havingValue = "true")
public class ConditionalFeatureBean {

    public ConditionalFeatureBean() {
        System.out.println("ConditionalFeatureBean создан");
    }
}
