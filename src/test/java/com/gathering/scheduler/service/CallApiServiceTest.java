package com.gathering.scheduler.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gathering.scheduler.service.impl.CallServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@SpringBootTest
public class CallApiServiceTest {
    @Mock
    private RestTemplate restTemplate;

    @Mock
    private ObjectMapper objectMapper;

    @InjectMocks
    private CallServiceImpl callApiService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }


    @Test
    public void testCallTrafficHourlyStat() throws Exception {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHH");
        LocalDateTime now = LocalDateTime.now();
        String statDt = now.minusHours(1).format(formatter);

        String api_url = "http://api.jejuits.go.kr/api/getFrafficInfoHourlyStat?code=860637&statDt=" + statDt + "&type=L";
        System.out.println(api_url);
    }

}
