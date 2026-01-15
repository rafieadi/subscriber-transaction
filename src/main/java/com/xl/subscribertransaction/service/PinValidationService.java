package com.xl.subscribertransaction.service;

import com.xl.subscribertransaction.dto.PinResponse;
import com.xl.subscribertransaction.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PinValidationService {

    private final RestTemplate restTemplate;

    public PinValidationService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String getValidPin(String msisdn) {
        String url = "https://4k38m.wiremockapi.cloud/subscriber/" + msisdn + "/pin";

        try {
            PinResponse response =
                    restTemplate.getForObject(url, PinResponse.class);

            return response.getData();

        } catch (Exception e) {
            throw new NotFoundException("subscriber not found");
        }
    }
}

