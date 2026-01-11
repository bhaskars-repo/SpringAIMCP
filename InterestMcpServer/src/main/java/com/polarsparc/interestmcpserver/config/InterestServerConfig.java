/*
 * Name:   InterestServerConfig
 * Author: Bhaskar S
 * Date:   01/10/2026
 * Blog:   https://polarsparc.github.io
 */

package com.polarsparc.interestmcpserver.config;

import com.polarsparc.interestmcpserver.service.InterestServerService;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InterestServerConfig {
    @Bean
    public ToolCallbackProvider interestCalculatorTools(InterestServerService interestCalculatorService) {
        return MethodToolCallbackProvider.builder().toolObjects(interestCalculatorService).build();
    }
}
