/*
 * Name:   InterestClientController
 * Author: Bhaskar S
 * Date:   01/10/2026
 * Blog:   https://polarsparc.github.io
 */

package com.polarsparc.interestmcpclient.controller;

import com.polarsparc.interestmcpclient.service.InterestClientService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class InterestClientController {
    private static final Logger LOGGER = LoggerFactory.getLogger(InterestClientController.class);

    private final InterestClientService interestClientService;

    public InterestClientController(InterestClientService interestClientService) {
        this.interestClientService = interestClientService;
    }

    @PostMapping("/mcpchat")
    public ResponseEntity<String> mcpChat(@RequestBody String message) {
        LOGGER.info("Received request for mcpchat: {}", message);

        String response = interestClientService.calculateInterest(message);
        return ResponseEntity.ok(response);
    }
}
