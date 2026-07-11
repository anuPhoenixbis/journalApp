package in.anubhavspring.journalApp.service;

import in.anubhavspring.journalApp.api.response.WeatherResponse;
import in.anubhavspring.journalApp.cache.AppCache;
import in.anubhavspring.journalApp.constants.Placeholders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class WeatherService {

    @Value("${weatherstack.api.key}")
    private String apiKey;
    //never keep an apikey or other credentials as static as they are defined once per class and not per instance created
//    thus when we hit the 2nd req the apikey hits null as its was used in the 1st instance


    @Autowired
    private AppCache cache;
//    we should put these in db call from there for security reason, but now we have no latency as they are situated right within our code
//    but within db we will experience latency as each call will separately call the url
//    we can cache it using the application cache in the client side that is a better alternative

    @Autowired
    private RestTemplate restTemplate;
//    used to config and our api requests seamlessly

    @Autowired
    private RedisService redisService;

    public WeatherResponse getWeather(String city){
//        we pass the key along with the city and get class of what kind of object we require
        WeatherResponse weatherResponse = redisService.get("weather_of_"+city, WeatherResponse.class);

//        first check the cache if present otherwise we hit the api
        if(weatherResponse!=null){
            return weatherResponse;
        }
        String weatherApi = cache.cache.get(AppCache.keys.WEATHER_API.toString()).replace(Placeholders.CITY,city).replace(Placeholders.API_KEY,apiKey);
//        better uri component
            String finalApi = UriComponentsBuilder
                    .fromUriString(weatherApi)
                    .queryParam("access_key",apiKey)
                    .queryParam("query",city)
                    .build(true)
                    .toUriString();

//        requestEntity is sent when POST,PUT and DELETE we pass in the body with the request
//        which is then received by the API server.
//        we just have to change the HttpMethod to the respective POST,PUT and DELETE type
//        we can pass the HttpHeaders as well as <K,V> pairs

        try{
            ResponseEntity<WeatherResponse> response = restTemplate.exchange(finalApi, HttpMethod.GET,null, WeatherResponse.class);//pass in our api url, http method type, request entity and finally our POJO class

            if(response.getStatusCode().is2xxSuccessful()){
                redisService.set("weather_of_"+city, response.getBody(),300l);
            }
            return response.getStatusCode().is2xxSuccessful() ? response.getBody() : null;
        } catch (Exception e) {
            return null;
        }
    }
}
