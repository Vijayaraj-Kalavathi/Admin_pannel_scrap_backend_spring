package com.example.ecommerce.Repository;


import com.example.ecommerce.Model.Dashboard.ImporterDispatch;
import com.example.ecommerce.Model.Dashboard.ImportMonthlyDispatch;
import com.example.ecommerce.Model.Dashboard.ImportScrapTypeSummary;
import com.example.ecommerce.Model.ImportDetails.ImportDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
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

    @Query("""
        SELECT i FROM ImportDetails i
        LEFT JOIN FETCH i.scrapType
        LEFT JOIN FETCH i.importer
        WHERE i.user.id = :userId
        AND i.dateDate BETWEEN :fromDate AND :toDate
        AND (:customerId IS NULL OR :customerId = 0 OR i.importer.customer_id = :customerId)
        ORDER BY i.dateDate DESC, i.id DESC
    """)
    List<ImportDetails> findImportsForDashboard(
            @Param("userId") Long userId,
            @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate,
            @Param("customerId") Long customerId
    );

    @Query("""
        SELECT SUM(i.weight)
        FROM ImportDetails i
        WHERE i.user.id = :userId
        AND i.dateDate BETWEEN :fromDate AND :toDate
        AND (:customerId IS NULL OR :customerId = 0 OR i.importer.customer_id = :customerId)
    """)
    BigDecimal getDashboardTotalWeight(
            @Param("userId") Long userId,
            @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate,
            @Param("customerId") Long customerId
    );

    @Query("""
        SELECT SUM(i.netWeightAmount)
        FROM ImportDetails i
        WHERE i.user.id = :userId
        AND i.dateDate BETWEEN :fromDate AND :toDate
        AND (:customerId IS NULL OR :customerId = 0 OR i.importer.customer_id = :customerId)
    """)
    BigDecimal getDashboardTotalNetWeightAmount(
            @Param("userId") Long userId,
            @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate,
            @Param("customerId") Long customerId
    );

    @Query("""
        SELECT COUNT(DISTINCT i.importer.customer_id)
        FROM ImportDetails i
        WHERE i.user.id = :userId
        AND i.dateDate BETWEEN :fromDate AND :toDate
        AND i.importer IS NOT NULL
        AND (:customerId IS NULL OR :customerId = 0 OR i.importer.customer_id = :customerId)
    """)
    Long getDashboardActiveImporterCount(
            @Param("userId") Long userId,
            @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate,
            @Param("customerId") Long customerId
    );

    @Query("""
        SELECT new com.example.ecommerce.Model.Dashboard.ImportScrapTypeSummary(
            i.scrapType.scrapName,
            COUNT(i),
            SUM(i.weight),
            SUM(i.netWeightAmount)
        )
        FROM ImportDetails i
        WHERE i.user.id = :userId
        AND i.dateDate BETWEEN :fromDate AND :toDate
        AND (:customerId IS NULL OR :customerId = 0 OR i.importer.customer_id = :customerId)
        GROUP BY i.scrapType.id, i.scrapType.scrapName
        ORDER BY SUM(i.weight) DESC
    """)
    List<ImportScrapTypeSummary> getDashboardScrapTypeSummary(
            @Param("userId") Long userId,
            @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate,
            @Param("customerId") Long customerId
    );

    @Query("""
        SELECT new com.example.ecommerce.Model.Dashboard.ImporterDispatch(
            i.importer.customer_id,
            i.importer.customer_name,
            COUNT(i),
            SUM(i.weight),
            SUM(i.netWeightAmount)
        )
        FROM ImportDetails i
        WHERE i.user.id = :userId
        AND i.dateDate BETWEEN :fromDate AND :toDate
        AND i.importer IS NOT NULL
        AND (:customerId IS NULL OR :customerId = 0 OR i.importer.customer_id = :customerId)
        GROUP BY i.importer.customer_id, i.importer.customer_name
        ORDER BY COUNT(i) DESC
    """)
    List<ImporterDispatch> getDashboardImporterDispatch(
            @Param("userId") Long userId,
            @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate,
            @Param("customerId") Long customerId
    );

    @Query("""
        SELECT new com.example.ecommerce.Model.Dashboard.ImportMonthlyDispatch(
            CONCAT(
                CAST(YEAR(i.dateDate) AS string),
                '-',
                CASE WHEN MONTH(i.dateDate) < 10
                     THEN CONCAT('0', CAST(MONTH(i.dateDate) AS string))
                     ELSE CAST(MONTH(i.dateDate) AS string)
                END
            ),
            COUNT(i),
            SUM(i.weight),
            SUM(i.netWeightAmount)
        )
        FROM ImportDetails i
        WHERE i.user.id = :userId
        AND i.dateDate BETWEEN :fromDate AND :toDate
        AND (:customerId IS NULL OR :customerId = 0 OR i.importer.customer_id = :customerId)
        GROUP BY YEAR(i.dateDate), MONTH(i.dateDate)
        ORDER BY YEAR(i.dateDate), MONTH(i.dateDate)
    """)
    List<ImportMonthlyDispatch> getDashboardMonthlyDispatch(
            @Param("userId") Long userId,
            @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate,
            @Param("customerId") Long customerId
    );
}