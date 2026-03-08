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
    private final RedisService redisService;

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

//    public WeatherResponse getWeather(String city) {
//        WeatherResponse weatherResponse = redisService.get("weather_of_" + city, WeatherResponse.class);
//        if (weatherResponse != null) {
//            return weatherResponse;
//        } else {
//            String finalAPI = appCache.appCache.get(AppCache.keys.WEATHER_API.toString()).replace(Placeholders.CITY, city).replace(Placeholders.API_KEY, apiKey);
//            ResponseEntity<WeatherResponse> response = restTemplate.exchange(finalAPI, HttpMethod.POST, null, WeatherResponse.class);
//            WeatherResponse body = response.getBody();
//            if (body != null) {
//                redisService.set("weather_of_" + city, body, 300l);
//            }
//            return body;
//        }
//
//    }
}
