package com.example.ecommerce.Service.PaymentDetails;

import com.example.ecommerce.Model.PaymentDetails.PaymentDetailRequest;
import com.example.ecommerce.Model.PaymentDetails.PaymentDetails;

import java.util.List;

public interface PaymentDetailService {

    PaymentDetails createPayment(PaymentDetailRequest request);


    List<PaymentDetails> getPaymentsByUserId(Long userId);

    PaymentDetails updatePayment(Long id, PaymentDetailRequest request);

    void deletePayment(Long id, Long userId);
}