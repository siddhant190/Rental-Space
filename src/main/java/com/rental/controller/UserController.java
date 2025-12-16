package com.rental.controller;//package com.rentalSpace.controller;
//
//import com.rentalSpace.apiResponse.WeatherResponse;
//import com.rentalSpace.cache.AppCache;
//import com.rentalSpace.dto.UserDTO;
//import com.rentalSpace.service.UserService;
//import com.rentalSpace.service.WeatherService;
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.web.bind.annotation.*;
//import java.util.List;
//
//@Slf4j
//@RestController
//@Tag(name = "User API's", description = "Get, Update, Delete")
//public class UserController {
//
//    @Autowired
//    private UserService userService;
//    @Autowired
//    private WeatherService weatherService;
//    @Autowired
//    private AppCache appCache;
//
//    @GetMapping("/public/all-Users")
//    @Operation(summary = "Get all user profile", security = {})
//    public List<UserDTO> getAllUser(){
//        return userService.getAll();
//    }
//
//
//    @PutMapping("/user/update-user-profile")
//    @Operation(summary = "Update user profile")
//    public ResponseEntity<?> updateUser(@RequestBody UserDTO newUserDTO){
//        UserDTO userDTO = userService.updateUser(newUserDTO);
//        return new ResponseEntity<>(userDTO, HttpStatus.OK);
//    }
//
//    @DeleteMapping("/delete-user")
//    @Operation(summary = "Delete user")
//    public ResponseEntity<?> deleteUser(){
//        userService.deleteUser();
//        return new ResponseEntity<>("User deleted successfully", HttpStatus.NO_CONTENT);
//    }
//
//    @GetMapping("/user/greeting")
//    @Operation(summary = "Get weather")
//    public ResponseEntity<?> greeting(){
//        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//        WeatherResponse weatherResponse = weatherService.getWeather("Mumbai");
//        String greeting = "";
//        if (weatherResponse != null){
//            greeting = ", Weather : "+weatherResponse.getCurrent().getTemperature();
//        }
//
//        return new ResponseEntity<>("Hi " + authentication.getName() + greeting, HttpStatus.OK);
//    }
//
//    @GetMapping("/user/clear-app-cache")
//    @Operation(summary = "Clear the app cache")
//    public ResponseEntity<?> clearCache(){
//        appCache.init();
//        return new ResponseEntity<>("Cache is cleared ", HttpStatus.OK);
//    }
//
//}
