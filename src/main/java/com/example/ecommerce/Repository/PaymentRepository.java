package com.example.ecommerce.Repository;

import com.example.ecommerce.Model.PaymentDetails.PaymentDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository
        extends JpaRepository<PaymentDetails, Long> {

    List<PaymentDetails> findByUser_IdOrderByIdDesc(Long userId);

    Optional<PaymentDetails> findByIdAndUser_Id(Long id, Long userId);
}