package com.example.ecommerce.Model.Dashboard;

import java.math.BigDecimal;

public record ImportScrapTypeSummary(
        String scrapTypeName,
        Long importCount,
        BigDecimal totalWeight,
        BigDecimal totalNetWeightAmount
) {}
