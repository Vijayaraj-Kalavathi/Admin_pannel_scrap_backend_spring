package com.example.ecommerce.Service.ImportDetails;


import com.example.ecommerce.Model.ImportDetails.ImportDetails;
import com.example.ecommerce.Model.ImportDetails.ImportDetailsFilterRequest;
import com.example.ecommerce.Model.ImportDetails.ImportDetailsRequest;
import com.example.ecommerce.Model.ImportDetails.ImportPrintDetails;

import java.util.List;
import java.util.Map;

public interface ImportDetailsService {

    ImportDetails createImport(ImportDetailsRequest request);

    ImportDetails updateImport(
            Long id,
            ImportDetailsRequest request
    );

    void deleteImport(Long id);

    Map<String, List<ImportDetails>> getImportPrintDetails(
            ImportPrintDetails request
    );

    List<ImportDetails> getImportsByFilters(
            ImportDetailsFilterRequest request
    );
}