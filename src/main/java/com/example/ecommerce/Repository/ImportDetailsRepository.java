package com.example.ecommerce.Repository;


import com.example.ecommerce.Model.ImportDetails.ImportDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ImportDetailsRepository
        extends JpaRepository<ImportDetails, Long> {

}