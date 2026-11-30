package com.example.ecommerce.Service.ImportDetails;


import com.example.ecommerce.Model.ImportDetails.ImportDetails;
import com.example.ecommerce.Model.ImportDetails.ImportDetailsRequest;

public interface ImportDetailsService {

    ImportDetails createImport(ImportDetailsRequest request);

}