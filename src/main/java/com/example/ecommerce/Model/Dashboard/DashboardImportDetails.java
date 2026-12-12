package com.example.ecommerce.Model.Dashboard;

import java.math.BigDecimal;
import java.time.LocalDate;

public record DashboardImportDetails(
        Long id,
        LocalDate dateDate,
        String scrapTypeName,
        Long importerId,
        String importerName,
        String thirdPartyExporter,
        String vehicleNo,
        BigDecimal weight,
        BigDecimal perKgRate,
        BigDecimal netWeightAmount,
        BigDecimal cgstAmount,
        BigDecimal sgstAmount,
        BigDecimal igstAmount
) {}
