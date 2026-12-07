package com.example.ecommerce.Controller;


import com.example.ecommerce.Model.ImportDetails.ImportDetails;
import com.example.ecommerce.Model.ImportDetails.ImportDetailsFilterRequest;
import com.example.ecommerce.Model.ImportDetails.ImportDetailsRequest;
import com.example.ecommerce.Model.ImportDetails.ImportPrintDetails;
import com.example.ecommerce.Service.ImportDetails.ImportDetailsService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/import")
//@CrossOrigin(origins = "http://localhost:3000")
public class ImportDetailsController {

    private final ImportDetailsService importDetailsService;

    public ImportDetailsController(
            ImportDetailsService importDetailsService) {

        this.importDetailsService = importDetailsService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> createImport(
            @RequestBody ImportDetailsRequest request) {

        ImportDetails savedImport =
                importDetailsService.createImport(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                Map.of(
                        "message", "Import details created successfully",
                        "id", savedImport.getId()
                )
        );
    }

    @PostMapping("/list")
    public ResponseEntity<?> getImportsByFilters(
            @RequestBody ImportDetailsFilterRequest request) {

        return ResponseEntity.ok(
                importDetailsService.getImportsByFilters(request)
        );
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateImport(
            @PathVariable Long id,
            @RequestBody ImportDetailsRequest request) {

        ImportDetails updatedImport =
                importDetailsService.updateImport(id, request);

        return ResponseEntity.ok(
                Map.of(
                        "message", "Import details updated successfully",
                        "id", updatedImport.getId()
                )
        );
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteImport(
            @PathVariable Long id) {

        importDetailsService.deleteImport(id);

        return ResponseEntity.ok(
                Map.of(
                        "message", "Import details deleted successfully",
                        "id", id
                )
        );
    }

    @PostMapping("/print")
    public ResponseEntity<?> getImportPrintDetails(
            @RequestBody ImportPrintDetails request) {

        try {
            Map<String, List<ImportDetails>> response =
                    importDetailsService.getImportPrintDetails(request);

            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}