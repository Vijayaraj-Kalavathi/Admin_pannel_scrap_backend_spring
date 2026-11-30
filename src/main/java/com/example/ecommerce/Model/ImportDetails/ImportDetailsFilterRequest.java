package com.example.ecommerce.Model.ImportDetails;

import java.time.LocalDate;

public record ImportDetailsFilterRequest(
        Long userId,
        LocalDate date
) {
}