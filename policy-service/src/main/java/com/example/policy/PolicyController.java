package com.example.policy;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PolicyController {

    @GetMapping("/")
    public String home() {

        return "Policy Service is running successfully";
    }

    @GetMapping("/api/policies")
    public String policies() {

        return "Policy Service - All Policies";
    }

    @GetMapping("/api/policies/{policyId}")
    public String getPolicy(
            @PathVariable String policyId) {

        return "Policy Details for Policy ID: " + policyId;
    }

    @GetMapping("/api/policies/validate/{policyId}")
    public String validatePolicy(
            @PathVariable String policyId) {

        return "Policy " + policyId + " is valid for claim processing";
    }
}