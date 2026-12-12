package com.example.ecommerce.Service.ScrapItem;

import com.example.ecommerce.Model.*;
import com.example.ecommerce.Model.Dashboard.CustomerDispatch;
import com.example.ecommerce.Model.Dashboard.DashboardImportDetails;
import com.example.ecommerce.Model.Dashboard.ImportDashboardSummary;
import com.example.ecommerce.Model.Dashboard.ImporterDispatch;
import com.example.ecommerce.Model.Dashboard.ImportMonthlyDispatch;
import com.example.ecommerce.Model.Dashboard.ImportScrapTypeSummary;
import com.example.ecommerce.Model.Dashboard.MonthlyDispatch;
import com.example.ecommerce.Model.Dashboard.ScrapDashboardResponse;
import com.example.ecommerce.Model.Dashboard.ScrapTypeSummary;
import com.example.ecommerce.Model.ImportDetails.ImportDetails;
import com.example.ecommerce.Model.ScrapModel.ScrapItemAll;
import com.example.ecommerce.Repository.CustomerRepository;
import com.example.ecommerce.Repository.ImportDetailsRepository;
import com.example.ecommerce.Repository.ScrapItemRepository;
import com.example.ecommerce.Repository.ScrapTypeRepository;
import com.example.ecommerce.Repository.UserRepository;
import com.example.ecommerce.Service.ScrapItem.ScrapItemService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ScrapItemServiceImp implements ScrapItemService {

    private final ScrapItemRepository scrapitemrepository;
    private final ScrapTypeRepository scraptyperepository;
    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;
    private final ImportDetailsRepository importDetailsRepository;

    public ScrapItemServiceImp(ScrapItemRepository scrapitemrepository, ScrapTypeRepository scraptyperepository, CustomerRepository customerRepository, UserRepository userRepository, ImportDetailsRepository importDetailsRepository) {
        this.customerRepository = customerRepository;
        this.scrapitemrepository = scrapitemrepository;
        this.scraptyperepository = scraptyperepository;
        this.userRepository = userRepository;
        this.importDetailsRepository = importDetailsRepository;
    }

    public ScrapItem createScrapItem(ScrapItem scrapitem){
        return scrapitemrepository.save(scrapitem);
    }

    @Override
    public List<ScrapItem> getAllScrapItem() {
        return scrapitemrepository.findAllByOrderByIdDesc();
    }

    @Override
    public List<ScrapItem> getScrapItemsByUserId(Long userId) {
        return scrapitemrepository.findByUser_IdOrderByIdDesc(userId);
    }

    @Override
    public ScrapItem getScrapItemById(Long id){
        return scrapitemrepository.findById(id).orElseThrow(()-> new IllegalArgumentException("ScrapItem not found"));
    }

    @Override
    public List<ScrapItem> getScrapTypeFilter(ScrapItemFilter request) {

        return scrapitemrepository.findScrapItemsByFilters(
                request.getUsers_id(),
                request.getDate(),
                request.getScraptype_id(),
                request.getCustomers_id()
        );
    }

//    @Override
//    public ScrapItem updateScrapItemById(Long id, ScrapItem scrapitem){
//        ScrapItem existscrapItem = scrapitemrepository.findById(id).orElseThrow(()-> new IllegalArgumentException("ScrapItem not found"));
//        existscrapItem.setDate(scrapitem.getDate());
//        existscrapItem.setScrapType(scrapitem.getScrapType());
//        existscrapItem.setQuantity(scrapitem.getQuantity());
//        existscrapItem.setExporterCompanyName(scrapitem.getExporterCompanyName());
//        return  scrapitemrepository.save(existscrapItem);
//    }

    @Override
    public ScrapItem updateScrapItemById(Long id, ScrapItem scrapitem) {

        // Step 1: Find the existing ScrapItem
        ScrapItem existingScrapItem = scrapitemrepository
                .findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("ScrapItem not found with id: " + id));

        // Step 2: Get the ScrapType ID from the request payload
        Long scrapTypeId = scrapitem.getScrapType().getId();

        // Step 3: Find the ScrapType from its own table
        ScrapType existingScrapType = scraptyperepository
                .findById(scrapTypeId)
                .orElseThrow(() ->
                        new IllegalArgumentException("ScrapType not found with id: " + scrapTypeId));

        // Step 4: Update ScrapItem fields
        existingScrapItem.setDate(scrapitem.getDate());

        // Assign the actual ScrapType entity
        existingScrapItem.setScrapType(existingScrapType);

        existingScrapItem.setQuantity(scrapitem.getQuantity());

        // Step 2: Get the Customer ID from the request payload
        Long CustomerId = scrapitem.getCustomer().getCustomer_ID();

        // Step 3: Find the Customer from its own table
        Customer existingCustomer = customerRepository
                .findById(CustomerId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Customer not found with id: " + CustomerId));

        // Assign the actual Customer entity
        existingScrapItem.setCustomer(existingCustomer);

        // Step 2: Get the User ID from the request payload
        Long UserId = scrapitem.getUser().getId();

        // Step 3: Find the User from its own table
        User existingUser = userRepository
                .findById(UserId)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found with id: " + UserId));

        // Assign the actual User entity
        existingScrapItem.setUser(existingUser);

        // Step 5: Save the updated ScrapItem
        return scrapitemrepository.save(existingScrapItem);
    }

    @Override
    public ScrapItem deleteScrapItemById(Long id){
        ScrapItem scrapType = scrapitemrepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ScrapItem not found"));

        scrapitemrepository.deleteById(id);

        return scrapType;
    }

    @Override
    public List<ScrapItem> getScrapItemsUserIdAndDate(ScrapItemAll request) {
        return scrapitemrepository.findByUser_IdAndDateOrderByIdDesc(
                request.getUser_id(),
                request.getDate()
        );
    }

    @Override
    public Map<String, List<ScrapItem>> getScrapItemsGroupByName(
            ScrapItemFilter request) {

        List<ScrapItem> items =
                scrapitemrepository.findScrapItemsByFilters(
                        request.getUsers_id(),
                        request.getDate(),
                        request.getScraptype_id(),
                        request.getCustomers_id()
                );

        return items.stream()
                .collect(Collectors.groupingBy(
                        item -> item.getScrapType().getScrapName(),
                        LinkedHashMap::new,
                        Collectors.toList()
                ));
    }

    @Override
    public ScrapDashboardResponse getDashboard(
            ScrapDashboardFilterRequest request) {

        // Validation
        if (request.getUser_id() == null) {
            throw new IllegalArgumentException("User ID is required");
        }

        if (request.getFromDate() == null || request.getToDate() == null) {
            throw new IllegalArgumentException(
                    "From date and To date are required"
            );
        }

        if (request.getFromDate().isAfter(request.getToDate())) {
            throw new IllegalArgumentException(
                    "From date cannot be after To date"
            );
        }

        // Get filter values
        Long userId = request.getUser_id();
        LocalDate fromDate = request.getFromDate();
        LocalDate toDate = request.getToDate();
        Long customerId = request.getCustomer_id();

        // Total quantity
        Double totalQuantity = scrapitemrepository.getTotalQuantity(
                userId, fromDate, toDate, customerId
        );

        // Scrap type summary
        List<ScrapTypeSummary> scrapCategories =
                scrapitemrepository.getScrapTypeSummary(
                        userId, fromDate, toDate, customerId
                );

        // Active exporters
        Long activeExporters = scrapitemrepository.getActiveExporterCount(
                userId, fromDate, toDate, customerId
        );

        // Customer-wise dispatch
        List<CustomerDispatch> customerDispatch =
                scrapitemrepository.getCustomerDispatch(
                        userId, fromDate, toDate, customerId
                );

        // Monthly dispatch
        List<MonthlyDispatch> monthlyDispatch =
                scrapitemrepository.getMonthlyDispatch(
                        userId, fromDate, toDate, customerId
                );

        List<DashboardImportDetails> importDetails =
                importDetailsRepository.findImportsForDashboard(
                                userId, fromDate, toDate, customerId
                        ).stream()
                        .map(this::toDashboardImportDetails)
                        .toList();

        BigDecimal importTotalWeight =
                importDetailsRepository.getDashboardTotalWeight(
                        userId, fromDate, toDate, customerId
                );
        BigDecimal importTotalNetWeightAmount =
                importDetailsRepository.getDashboardTotalNetWeightAmount(
                        userId, fromDate, toDate, customerId
                );
        Long activeImporters =
                importDetailsRepository.getDashboardActiveImporterCount(
                        userId, fromDate, toDate, customerId
                );
        List<ImportScrapTypeSummary> importScrapCategories =
                importDetailsRepository.getDashboardScrapTypeSummary(
                        userId, fromDate, toDate, customerId
                );
        List<ImporterDispatch> importerDispatch =
                importDetailsRepository.getDashboardImporterDispatch(
                        userId, fromDate, toDate, customerId
                );
        List<ImportMonthlyDispatch> importMonthlyDispatch =
                importDetailsRepository.getDashboardMonthlyDispatch(
                        userId, fromDate, toDate, customerId
                );
        ImportDashboardSummary importDashboard = new ImportDashboardSummary(
                importTotalWeight == null ? BigDecimal.ZERO : importTotalWeight,
                importTotalNetWeightAmount == null
                        ? BigDecimal.ZERO
                        : importTotalNetWeightAmount,
                activeImporters,
                importScrapCategories,
                importerDispatch,
                importMonthlyDispatch
        );

        return new ScrapDashboardResponse(
                totalQuantity,
                scrapCategories,
                activeExporters,
                customerDispatch,
                monthlyDispatch,
                importDashboard,
                importDetails
        );
    }

    private DashboardImportDetails toDashboardImportDetails(
            ImportDetails importDetails) {
        return new DashboardImportDetails(
                importDetails.getId(),
                importDetails.getDateDate(),
                importDetails.getScrapType().getScrapName(),
                importDetails.getImporter() == null
                        ? null
                        : importDetails.getImporter().getCustomer_ID(),
                importDetails.getImporter() == null
                        ? null
                        : importDetails.getImporter().getCustomer_Name(),
                importDetails.getThirdPartyExporter(),
                importDetails.getVehicle_no(),
                importDetails.getWeight(),
                importDetails.getPerKgRate(),
                importDetails.getNetWeightAmount(),
                importDetails.getCgstAmount(),
                importDetails.getSgstAmount(),
                importDetails.getIgstAmount()
        );
    }
}
