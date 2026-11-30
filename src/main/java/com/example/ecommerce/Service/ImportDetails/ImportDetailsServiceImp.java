package com.example.ecommerce.Service.ImportDetails;

import com.example.ecommerce.Model.Customer;
import com.example.ecommerce.Model.ImportDetails.ImportDetails;
import com.example.ecommerce.Model.ImportDetails.ImportDetailsRequest;
import com.example.ecommerce.Model.ScrapType;
import com.example.ecommerce.Model.User;
import com.example.ecommerce.Repository.CustomerRepository;
import com.example.ecommerce.Repository.ImportDetailsRepository;
import com.example.ecommerce.Repository.ScrapTypeRepository;
import com.example.ecommerce.Repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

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

    @Override
    @Transactional
    public ImportDetails createImport(ImportDetailsRequest request) {

        // Validate user
        if (request.userId() == null) {
            throw new RuntimeException("User ID is required");
        }

        // Validate date
        if (request.dateDate() == null) {
            throw new RuntimeException("Import date is required");
        }

        // Validate scrap type
        if (request.scrapTypeId() == null) {
            throw new RuntimeException("Scrap type is required");
        }

        // Validate weight
        if (request.weight() == null ||
                request.weight().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Weight must be greater than zero");
        }

        // Validate rate
        if (request.perKgRate() == null ||
                request.perKgRate().compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("Per KG rate cannot be negative");
        }

        // Fetch user
        User user = userRepository.findById(request.userId())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        // Fetch scrap type
        ScrapType scrapType = scrapTypeRepository.findById(
                        request.scrapTypeId())
                .orElseThrow(() ->
                        new RuntimeException("Scrap type not found"));

        // Create import
        ImportDetails importDetails = new ImportDetails();

        importDetails.setUser(user);
        importDetails.setDateDate(request.dateDate());
        importDetails.setScrapType(scrapType);

        // Importer is optional
        if (request.importerId() != null) {

            Customer importer = customerRepository.findById(
                            request.importerId())
                    .orElseThrow(() ->
                            new RuntimeException("Importer not found"));

            importDetails.setImporter(importer);
        }

        // Third party exporter is optional
        if (request.thirdPartyExporter() != null &&
                !request.thirdPartyExporter().isBlank()) {

            importDetails.setThirdPartyExporter(
                    request.thirdPartyExporter().trim());
        }

        importDetails.setWeight(request.weight());
        importDetails.setPerKgRate(request.perKgRate());

        // Calculate total amount
        BigDecimal totalAmount = request.weight()
                .multiply(request.perKgRate())
                .setScale(2, java.math.RoundingMode.HALF_UP);

        importDetails.setNetWeightAmount(totalAmount);

        return importRepository.save(importDetails);
    }
}