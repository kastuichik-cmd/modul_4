package com.service.message.bean;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class LifecycleBean {

    @PostConstruct
    public void init() {
        System.out.println("LifecycleBean init");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("LifecycleBean destroy");
    }
}
