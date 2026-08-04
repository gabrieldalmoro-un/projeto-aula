package com.clickcounter.controller;

import com.clickcounter.dto.CounterDTO;
import com.clickcounter.service.CounterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/counter")
@RequiredArgsConstructor
public class CounterController {
    
    private final CounterService counterService;
    
    @GetMapping
    public ResponseEntity<CounterDTO> getCounter() {
        return ResponseEntity.ok(counterService.getCounter());
    }
    
    @PostMapping("/increment")
    public ResponseEntity<CounterDTO> incrementCounter() {
        return ResponseEntity.ok(counterService.incrementCounter());
    }
    
    @PostMapping("/reset")
    public ResponseEntity<Void> resetCounter() {
        counterService.resetCounter();
        return ResponseEntity.noContent().build();
    }
    
}
