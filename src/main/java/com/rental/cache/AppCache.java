package com.rental.cache;//package com.rental_space.cache;
//
//import com.rental_space.entity.APIConfig;
//import com.rental_space.repository.APIConfigRepo;
//import jakarta.annotation.PostConstruct;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Component;
//
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//@Component
//@RequiredArgsConstructor
//public class AppCache {
//
//    public enum ApiKeys{
//        weather_api,
//        sms_api;
//    }
//
//    private final APIConfigRepo apiConfigRepo;
//
//    public Map<String, String> appCacheMap;
//
//    @PostConstruct
//    public void init(){
//        appCacheMap = new HashMap<>();
//        List<APIConfig> list = apiConfigRepo.findAll();
//        for (APIConfig APIConfig : list){
//            appCacheMap.put(APIConfig.getKey(), APIConfig.getValue());
//        }
//    }
//
//}
