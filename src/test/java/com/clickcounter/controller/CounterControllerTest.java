package com.clickcounter.controller;

import com.clickcounter.dto.CounterDTO;
import com.clickcounter.service.CounterService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CounterController.class)
class CounterControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CounterService counterService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGetCounterShouldReturn200() throws Exception {
        CounterDTO counterDTO = new CounterDTO(5L);
        when(counterService.getCounter()).thenReturn(counterDTO);

        mockMvc.perform(get("/api/counter"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(5L));

        verify(counterService, times(1)).getCounter();
    }

    @Test
    void testIncrementCounterShouldReturn200() throws Exception {
        CounterDTO counterDTO = new CounterDTO(6L);
        when(counterService.incrementCounter()).thenReturn(counterDTO);

        mockMvc.perform(post("/api/counter/increment"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(6L));

        verify(counterService, times(1)).incrementCounter();
    }

    @Test
    void testResetCounterShouldReturn204() throws Exception {
        doNothing().when(counterService).resetCounter();

        mockMvc.perform(post("/api/counter/reset"))
                .andExpect(status().isNoContent());

        verify(counterService, times(1)).resetCounter();
    }

    @Test
    void testGetCounterWithZeroValue() throws Exception {
        CounterDTO counterDTO = new CounterDTO(0L);
        when(counterService.getCounter()).thenReturn(counterDTO);

        mockMvc.perform(get("/api/counter"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(0L));
    }

}
