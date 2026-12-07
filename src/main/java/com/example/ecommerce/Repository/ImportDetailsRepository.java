package com.example.ecommerce.Repository;


import com.example.ecommerce.Model.ImportDetails.ImportDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ImportDetailsRepository
        extends JpaRepository<ImportDetails, Long> {

    @Query("""
    SELECT i FROM ImportDetails i
    WHERE i.user.id = :userId
    AND i.dateDate = :date
    AND (:scrapTypeId IS NULL OR i.scrapType.id = :scrapTypeId)
    AND (:customerId IS NULL OR i.importer.customer_id = :customerId)
    ORDER BY i.id DESC
""")
    List<ImportDetails> findImportsByOptionalFilters(
            @Param("userId") Long userId,
            @Param("date") LocalDate date,
            @Param("scrapTypeId") Long scrapTypeId,
            @Param("customerId") Long customerId
    );

    @Query("""
        SELECT i FROM ImportDetails i
        LEFT JOIN FETCH i.scrapType s
        LEFT JOIN FETCH i.importer c
        WHERE i.user.id = :userId
        AND i.dateDate = :date
        AND (:scrapTypeId IS NULL OR s.id = :scrapTypeId)
        AND (:customerId IS NULL OR c.customer_id = :customerId)
        ORDER BY i.id DESC
    """)
    List<ImportDetails> findImportPrintDetails(
            @Param("userId") Long userId,
            @Param("date") LocalDate date,
            @Param("scrapTypeId") Long scrapTypeId,
            @Param("customerId") Long customerId
    );
}