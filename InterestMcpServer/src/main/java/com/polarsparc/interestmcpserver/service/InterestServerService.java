/*
 * Name:   InterestServerService
 * Author: Bhaskar S
 * Date:   01/10/2026
 * Blog:   https://polarsparc.github.io
 */

package com.polarsparc.interestmcpserver.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

@Service
public class InterestServerService {
    private static final Logger LOGGER = LoggerFactory.getLogger(InterestServerService.class);

    @Tool(name="Simple-Interest", description="Tool to compute simple interest rate for a year.")
    public float annualSimpleInterest(@ToolParam(description="Principal Amount", required=true) float principal,
                                      @ToolParam(description="Interest Rate", required=true) float rate) {
        LOGGER.info("Simple interest -> Principal: {}, Rate: {}", principal, rate);
        return principal * rate / 100.00f;
    }

    @Tool(name="Compound-Interest", description="Tool to compute compound interest rate for a year.")
    public float annualCompoundInterest(@ToolParam(description="Principal Amount", required=true) float principal,
                                        @ToolParam(description="Interest Rate", required=true) float rate) {
        LOGGER.info("Compound interest -> Principal: {}, Rate: {}", principal, rate);
        return principal * (1 + rate / 100.0f);
    }
}
