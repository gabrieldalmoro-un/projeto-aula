package com.clickcounter.service;

import com.clickcounter.dto.CounterDTO;
import com.clickcounter.model.Counter;
import com.clickcounter.repository.CounterRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CounterServiceTest {

    @Mock
    private CounterRepository counterRepository;

    @InjectMocks
    private CounterService counterService;

    private Counter counter;

    @BeforeEach
    void setUp() {
        counter = new Counter();
        counter.setId(1L);
        counter.setCount(0L);
    }

    @Test
    void testGetCounterShouldReturnCurrentCount() {
        when(counterRepository.findById(1L)).thenReturn(Optional.of(counter));

        CounterDTO result = counterService.getCounter();

        assertNotNull(result);
        assertEquals(0L, result.getCount());
        verify(counterRepository, times(1)).findById(1L);
    }

    @Test
    void testGetCounterShouldCreateCounterIfNotExists() {
        when(counterRepository.findById(1L)).thenReturn(Optional.empty());
        counter.setCount(0L);
        when(counterRepository.save(any(Counter.class))).thenReturn(counter);

        CounterDTO result = counterService.getCounter();

        assertNotNull(result);
        assertEquals(0L, result.getCount());
        verify(counterRepository, times(1)).findById(1L);
        verify(counterRepository, times(1)).save(any(Counter.class));
    }

    @Test
    void testIncrementCounterShouldIncreaseCount() {
        counter.setCount(5L);
        when(counterRepository.findById(1L)).thenReturn(Optional.of(counter));
        when(counterRepository.save(any(Counter.class))).thenReturn(counter);

        CounterDTO result = counterService.incrementCounter();

        assertNotNull(result);
        assertEquals(5L, result.getCount());
        verify(counterRepository, times(1)).findById(1L);
        verify(counterRepository, times(1)).save(any(Counter.class));
    }

    @Test
    void testIncrementCounterMultipleTimes() {
        counter.setCount(0L);
        when(counterRepository.findById(1L)).thenReturn(Optional.of(counter));
        when(counterRepository.save(any(Counter.class))).thenAnswer(invocation -> {
            Counter c = invocation.getArgument(0);
            return c;
        });

        counterService.incrementCounter();
        counter.setCount(1L);
        counterService.incrementCounter();
        counter.setCount(2L);
        CounterDTO result = counterService.incrementCounter();

        assertNotNull(result);
        assertEquals(2L, result.getCount());
    }

    @Test
    void testResetCounterShouldDeleteAll() {
        counterService.resetCounter();

        verify(counterRepository, times(1)).deleteAll();
    }

}
