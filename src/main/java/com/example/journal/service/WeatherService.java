package com.example.journal.service;

import com.example.journal.config.WeatherConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
@Slf4j
public class WeatherService {
    private final WeatherConfig weatherConfig;
    private final RestTemplate restTemplate;

    public String getCurrentWeather(){

        String url = weatherConfig.getUrl()
                + "?q=" + weatherConfig.getCity()
                + "&appid=" + weatherConfig.getKey()
                + "&units=metric";

        log.info("Calling weather API");

        ResponseEntity<String> response =
                restTemplate.getForEntity(url, String.class);

        return response.getBody();
    }
}
