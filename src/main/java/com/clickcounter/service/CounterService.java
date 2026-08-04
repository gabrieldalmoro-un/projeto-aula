package com.clickcounter.service;

import com.clickcounter.dto.CounterDTO;
import com.clickcounter.model.Counter;
import com.clickcounter.repository.CounterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CounterService {
    
    private final CounterRepository counterRepository;
    
    private static final Long COUNTER_ID = 1L;
    
    @Transactional(readOnly = true)
    public CounterDTO getCounter() {
        Counter counter = counterRepository.findById(COUNTER_ID)
            .orElseGet(() -> {
                Counter newCounter = new Counter();
                newCounter.setId(COUNTER_ID);
                newCounter.setCount(0L);
                return counterRepository.save(newCounter);
            });
        return new CounterDTO(counter.getCount());
    }
    
    @Transactional
    public CounterDTO incrementCounter() {
        Counter counter = counterRepository.findById(COUNTER_ID)
            .orElseGet(() -> {
                Counter newCounter = new Counter();
                newCounter.setId(COUNTER_ID);
                newCounter.setCount(0L);
                return newCounter;
            });
        
        counter.setCount(counter.getCount() + 1);
        counter = counterRepository.save(counter);
        return new CounterDTO(counter.getCount());
    }
    
    @Transactional
    public void resetCounter() {
        counterRepository.deleteAll();
    }
    
}
