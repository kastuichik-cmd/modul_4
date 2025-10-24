package com.service.message.bean;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class CounterBean {

    private int count = 0;

    public int incrementAndGet() {
        count++;
        return count;
    }
}
