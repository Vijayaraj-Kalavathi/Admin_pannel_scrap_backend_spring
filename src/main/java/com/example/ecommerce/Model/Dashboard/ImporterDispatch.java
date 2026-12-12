package com.example.ecommerce.Model.Dashboard;

import java.math.BigDecimal;

public record ImporterDispatch(
        Long importerId,
        String importerName,
        Long importCount,
        BigDecimal totalWeight,
        BigDecimal totalNetWeightAmount
) {}
