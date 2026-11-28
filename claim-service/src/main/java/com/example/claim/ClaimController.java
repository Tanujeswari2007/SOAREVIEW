package com.example.claim;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/claims")
public class ClaimController {

    @GetMapping("/health")
    public String health() {

        return "Claim Service is running successfully";
    }

    @GetMapping
    public String getClaims() {

        return "All insurance claims";
    }

    @GetMapping("/{claimId}")
    public String getClaim(
            @PathVariable String claimId) {

        return "Claim Details for Claim ID: " + claimId;
    }

    @PostMapping
    public String submitClaim(
            @RequestBody String claimData) {

        return "Claim submitted successfully: " + claimData;
    }

    @GetMapping("/validate/{claimId}")
    public String validateClaim(
            @PathVariable String claimId) {

        return "Claim " + claimId +
               " validated successfully";
    }
}