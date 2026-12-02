package com.example.ecommerce.Service.ImportDetails;


import com.example.ecommerce.Model.ImportDetails.ImportDetails;
import com.example.ecommerce.Model.ImportDetails.ImportDetailsFilterRequest;
import com.example.ecommerce.Model.ImportDetails.ImportDetailsRequest;

import java.util.List;

public interface ImportDetailsService {

    ImportDetails createImport(ImportDetailsRequest request);
    List<ImportDetails> getImports(ImportDetailsFilterRequest request);

    ImportDetails updateImport(
            Long id,
            ImportDetailsRequest request
    );

    void deleteImport(Long id);
}