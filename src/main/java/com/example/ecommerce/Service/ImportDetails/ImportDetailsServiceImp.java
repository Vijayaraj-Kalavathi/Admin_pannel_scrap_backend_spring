package com.example.ecommerce.Service.ImportDetails;

import com.example.ecommerce.Model.*;
import com.example.ecommerce.Model.ImportDetails.ImportDetails;
import com.example.ecommerce.Model.ImportDetails.ImportDetailsFilterRequest;
import com.example.ecommerce.Model.ImportDetails.ImportDetailsRequest;
import com.example.ecommerce.Model.ImportDetails.ImportPrintDetails;
import com.example.ecommerce.Repository.CustomerRepository;
import com.example.ecommerce.Repository.ImportDetailsRepository;
import com.example.ecommerce.Repository.ScrapTypeRepository;
import com.example.ecommerce.Repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ImportDetailsServiceImp implements ImportDetailsService {

    private final ImportDetailsRepository importRepository;
    private final UserRepository userRepository;
    private final ScrapTypeRepository scrapTypeRepository;
    private final CustomerRepository customerRepository;

    public ImportDetailsServiceImp(
            ImportDetailsRepository importRepository,
            UserRepository userRepository,
            ScrapTypeRepository scrapTypeRepository,
            CustomerRepository customerRepository) {

        this.importRepository = importRepository;
        this.userRepository = userRepository;
        this.scrapTypeRepository = scrapTypeRepository;
        this.customerRepository = customerRepository;
    }

    private void calculateGST(
            ImportDetails importDetails,
            User user,
            Customer importer
    ) {

        BigDecimal gstRate = BigDecimal.valueOf(18);
        BigDecimal halfRate = BigDecimal.valueOf(9);

        BigDecimal taxableAmount = importDetails.getNetWeightAmount();

        BigDecimal cgst = BigDecimal.ZERO;
        BigDecimal sgst = BigDecimal.ZERO;
        BigDecimal igst = BigDecimal.ZERO;

        String sellerState = user.getState_code();
        String importerState = importer.getState_code();

        if (sellerState == null || importerState == null) {
            throw new IllegalArgumentException("Seller and importer state are required");
        }

        if (sellerState.equalsIgnoreCase(importerState)) {

            // Same state: CGST 9% + SGST 9%

            cgst = taxableAmount.multiply(halfRate)
                    .divide(BigDecimal.valueOf(100), 2,
                            java.math.RoundingMode.HALF_UP);

            sgst = taxableAmount.multiply(halfRate)
                    .divide(BigDecimal.valueOf(100), 2,
                            java.math.RoundingMode.HALF_UP);

        } else {

            // Different state: IGST 18%

            igst = taxableAmount.multiply(gstRate)
                    .divide(BigDecimal.valueOf(100), 2,
                            java.math.RoundingMode.HALF_UP);
        }

        importDetails.setCgstAmount(cgst);
        importDetails.setSgstAmount(sgst);
        importDetails.setIgstAmount(igst);
    }

    @Override
    @Transactional
    public ImportDetails createImport(ImportDetailsRequest request) {

        if (request.userId() == null) {
            throw new IllegalArgumentException("User ID is required");
        }

        if (request.dateDate() == null) {
            throw new IllegalArgumentException("Import date is required");
        }

        if (request.scrapTypeId() == null) {
            throw new IllegalArgumentException("Scrap type is required");
        }

        if (request.weight() == null ||
                request.weight().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Weight must be greater than zero");
        }

        if (request.perKgRate() == null ||
                request.perKgRate().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Per KG rate cannot be negative");
        }

        if (request.netWeightAmount() == null ||
                request.netWeightAmount().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Net weight amount is required");
        }

        User user = userRepository.findById(request.userId())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        ScrapType scrapType = scrapTypeRepository.findById(request.scrapTypeId())
                .orElseThrow(() -> new IllegalArgumentException("Scrap type not found"));

        ImportDetails importDetails = new ImportDetails();

        importDetails.setUser(user);
        importDetails.setDateDate(request.dateDate());
        importDetails.setScrapType(scrapType);

        // Optional importer
        if (request.importerId() != null) {

            Customer importer = customerRepository.findById(request.importerId())
                    .orElseThrow(() ->
                            new IllegalArgumentException("Importer not found"));

            importDetails.setImporter(importer);
        }

        // Optional third-party exporter
        if (request.thirdPartyExporter() != null &&
                !request.thirdPartyExporter().isBlank()) {

            importDetails.setThirdPartyExporter(
                    request.thirdPartyExporter().trim());
        }

        importDetails.setVehicle_no(request.vehicle_no());
        importDetails.setWeight(request.weight());
        importDetails.setPerKgRate(request.perKgRate());

        // Get amount directly from frontend
        importDetails.setNetWeightAmount(request.netWeightAmount());
        // Automatic GST calculation
        if (importDetails.getImporter() != null) {

            calculateGST(
                    importDetails,
                    user,
                    importDetails.getImporter()
            );

        } else {

            importDetails.setCgstAmount(BigDecimal.ZERO);
            importDetails.setSgstAmount(BigDecimal.ZERO);
            importDetails.setIgstAmount(BigDecimal.ZERO);
        }

        return importRepository.save(importDetails);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ImportDetails> getImportsByFilters(
            ImportDetailsFilterRequest request) {

        if (request.userId() == null) {
            throw new IllegalArgumentException("User ID is required");
        }

        if (request.date() == null) {
            throw new IllegalArgumentException("Date is required");
        }

        return importRepository.findImportsByOptionalFilters(
                request.userId(),
                request.date(),
                request.scraptype_id(),
                request.customers_id()
        );
    }

    @Override
    @Transactional
    public ImportDetails updateImport(
            Long id,
            ImportDetailsRequest request) {

        // Check whether import record exists
        ImportDetails importDetails = importRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Import details not found"));

        // Validate request
        if (request.userId() == null) {
            throw new IllegalArgumentException("User ID is required");
        }

        if (request.dateDate() == null) {
            throw new IllegalArgumentException("Import date is required");
        }

        if (request.scrapTypeId() == null) {
            throw new IllegalArgumentException("Scrap type is required");
        }

        if (request.weight() == null ||
                request.weight().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Weight must be greater than zero");
        }

        if (request.perKgRate() == null ||
                request.perKgRate().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Per KG rate cannot be negative");
        }

        if (request.netWeightAmount() == null ||
                request.netWeightAmount().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Net weight amount is required");
        }

        // Get user
        User user = userRepository.findById(request.userId())
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        // Get scrap type
        ScrapType scrapType = scrapTypeRepository.findById(
                request.scrapTypeId()
        ).orElseThrow(() ->
                new IllegalArgumentException("Scrap type not found"));

        // Update existing fields
        importDetails.setUser(user);
        importDetails.setDateDate(request.dateDate());
        importDetails.setScrapType(scrapType);

        // Optional importer
        if (request.importerId() != null) {

            Customer importer = customerRepository.findById(
                    request.importerId()
            ).orElseThrow(() ->
                    new IllegalArgumentException("Importer not found"));

            importDetails.setImporter(importer);

        } else {
            importDetails.setImporter(null);
        }

        // Optional third-party exporter
        importDetails.setThirdPartyExporter(
                request.thirdPartyExporter() != null &&
                        !request.thirdPartyExporter().isBlank()
                        ? request.thirdPartyExporter().trim()
                        : null
        );

        importDetails.setVehicle_no(request.vehicle_no());
        importDetails.setWeight(request.weight());
        importDetails.setPerKgRate(request.perKgRate());
        importDetails.setNetWeightAmount(request.netWeightAmount());

        // Automatic GST recalculation
        if (importDetails.getImporter() != null) {

            calculateGST(
                    importDetails,
                    user,
                    importDetails.getImporter()
            );

        } else {

            importDetails.setCgstAmount(BigDecimal.ZERO);
            importDetails.setSgstAmount(BigDecimal.ZERO);
            importDetails.setIgstAmount(BigDecimal.ZERO);
        }

        return importRepository.save(importDetails);
    }


    @Override
    @Transactional
    public void deleteImport(Long id) {

        ImportDetails importDetails = importRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Import details not found"));

        importRepository.delete(importDetails);
    }

    @Override
    public Map<String, List<ImportDetails>> getImportPrintDetails(
            ImportPrintDetails request) {

        // Mandatory validation
        if (request.getUsers_id() == null) {
            throw new IllegalArgumentException("User ID is mandatory");
        }

        if (request.getDate() == null) {
            throw new IllegalArgumentException("Date is mandatory");
        }

        // Fetch records
        List<ImportDetails> importList =
                importRepository.findImportPrintDetails(
                        request.getUsers_id(),
                        request.getDate(),
                        request.getScraptype_id(),
                        request.getCustomers_id()
                );

        // Group records based on ScrapType
        return importList.stream()
                .collect(Collectors.groupingBy(
                        item -> item.getScrapType().getScrapName(),
                        LinkedHashMap::new,
                        Collectors.toList()
                ));
    }
}