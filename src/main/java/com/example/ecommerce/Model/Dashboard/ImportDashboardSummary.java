package com.example.ecommerce.Model.Dashboard;

import java.math.BigDecimal;
import java.util.List;

public record ImportDashboardSummary(
        BigDecimal totalWeight,
        BigDecimal totalNetWeightAmount,
        Long activeImporters,
        List<ImportScrapTypeSummary> totalScrapCategories,
        List<ImporterDispatch> totalDispatch,
        List<ImportMonthlyDispatch> monthlyDispatch
) {}
