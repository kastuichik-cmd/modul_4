package com.service.message.service;

import com.service.message.bean.CounterBean;
import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.stereotype.Service;

@Service
public class CounterService {

    @Lookup
    public CounterBean createCounterBean() {
        return null;
    }

    public int getNewCounterValue() {
        CounterBean counter1 = createCounterBean();
        return counter1.incrementAndGet();
    }

}
