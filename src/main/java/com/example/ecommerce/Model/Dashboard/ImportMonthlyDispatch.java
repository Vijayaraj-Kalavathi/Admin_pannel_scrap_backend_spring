package com.example.ecommerce.Model.Dashboard;

import java.math.BigDecimal;

public record ImportMonthlyDispatch(
        String month,
        Long importCount,
        BigDecimal totalWeight,
        BigDecimal totalNetWeightAmount
) {}
