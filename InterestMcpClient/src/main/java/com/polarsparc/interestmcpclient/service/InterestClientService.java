/*
 * Name:   InterestClientService
 * Author: Bhaskar S
 * Date:   01/10/2026
 * Blog:   https://polarsparc.github.io
 */

package com.polarsparc.interestmcpclient.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class InterestClientService {
    private static final Logger LOGGER = LoggerFactory.getLogger(InterestClientService.class);

    private final ChatClient chatClient;

    public InterestClientService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String calculateInterest(String prompt) {
        LOGGER.info("User provided prompt for using tools: {}",  prompt);

        if (chatClient != null) {
            String response = chatClient.prompt()
                    .user(prompt)
                    .call()
                    .content();

            LOGGER.info("Response from chat using tools: {}", response);

            return response;
        } else {
            LOGGER.warn("Chat client NOT initialized !!!");
        }

        return "No Response";
    }
}
