package com.example.ecommerce.Repository;


import com.example.ecommerce.Model.ImportDetails.ImportDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ImportDetailsRepository
        extends JpaRepository<ImportDetails, Long> {
    List<ImportDetails> findByUser_IdAndDateDateOrderByIdDesc(
            Long userId,
            LocalDate date
    );
}