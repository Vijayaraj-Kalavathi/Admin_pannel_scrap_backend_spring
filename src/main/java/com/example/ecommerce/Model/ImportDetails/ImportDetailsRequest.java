package com.example.ecommerce.Model.ImportDetails;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ImportDetailsRequest(

        Long userId,
        LocalDate dateDate,
        Long scrapTypeId,
        Long importerId,
        String thirdPartyExporter,
        BigDecimal weight,
        BigDecimal perKgRate,
        BigDecimal netWeightAmount

) {
}