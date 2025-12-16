package com.rental.service;

//import com.rental_space.cache.AppCache;
import com.rental.exception.ApiException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Service
@Slf4j
@RequiredArgsConstructor
public class SMSService {

    @Value("${fast2sms.api-key}")
    private String apiKey;

    @Value("${fast2sms.sender-id}")
    private String senderID;

    private final RestTemplate restTemplate;
//    private final AppCache appCache;

    public void sendOtp(String mobile, String otp) {
        try {
            String message = URLEncoder.encode("Your OTP code is: " + otp, StandardCharsets.UTF_8);

            String url = "https://www.fast2sms.com/dev/bulkV2";

            HttpHeaders headers = new HttpHeaders();
            headers.set("authorization", apiKey);
            headers.setContentType(MediaType.APPLICATION_JSON);

            String jsonBody = "{"
                    + "\"sender_id\":\"" + senderID + "\","
                    + "\"message\":\"" + message + "\","
                    + "\"language\":\"english\","
                    + "\"route\":\"otp\","
                    + "\"numbers\":\"" + mobile + "\""
                    + "}";

            HttpEntity<String> entity = new HttpEntity<>(jsonBody, headers);

            String response = restTemplate.postForObject(url, entity, String.class);

            log.info("SMS sent to {}. Response: {}", mobile, response);
        } catch (Exception e) {
            log.error("Failed to send SMS to {}", mobile, e);
            throw new ApiException("Failed to send SMS");
        }

    }
}
