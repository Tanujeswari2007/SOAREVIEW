package com.example.settlement;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/settlements")
public class SettlementController {

    @GetMapping("/health")
    public String health() {

        return "Settlement Service is running successfully";
    }

    @PostMapping("/process/{claimId}/{amount}")
    public String processSettlement(
            @PathVariable String claimId,
            @PathVariable double amount) {

        System.out.println(
            "Processing settlement for Claim: "
            + claimId
        );

        System.out.println(
            "Settlement Amount: "
            + amount
        );

        return "PAYOUT_APPROVED - Amount ₹"
                + amount
                + " for Claim "
                + claimId;
    }
}