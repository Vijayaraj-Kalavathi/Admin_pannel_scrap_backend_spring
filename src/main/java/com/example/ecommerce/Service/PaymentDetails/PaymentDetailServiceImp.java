package com.example.ecommerce.Service.PaymentDetails;

import com.example.ecommerce.Model.PaymentDetails.PaymentDetailRequest;
import com.example.ecommerce.Model.PaymentDetails.PaymentDetails;
import com.example.ecommerce.Model.ScrapItem;

import com.example.ecommerce.Model.User;
import com.example.ecommerce.Repository.PaymentRepository;
import com.example.ecommerce.Repository.ScrapItemRepository;


import com.example.ecommerce.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentDetailServiceImp implements PaymentDetailService {

    private final PaymentRepository paymentRepository;
    private final ScrapItemRepository scrapItemRepository;
    private final UserRepository userRepository;

    public PaymentDetailServiceImp(
            PaymentRepository paymentRepository,
            ScrapItemRepository scrapItemRepository,
            UserRepository userRepository) {
        this.paymentRepository = paymentRepository;
        this.scrapItemRepository = scrapItemRepository;
        this.userRepository = userRepository;
    }

    @Override
    public PaymentDetails createPayment(PaymentDetailRequest request) {

        ScrapItem scrapItem = scrapItemRepository
                .findById(request.getScrapItemId())
                .orElseThrow(() ->
                        new RuntimeException("Scrap item not found"));

        User user = userRepository
                .findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        PaymentDetails payment = new PaymentDetails();

        payment.setReceivedDate(request.getReceivedDate());
        payment.setScrapItem(scrapItem);
        payment.setUser(user);
        payment.setAmount(request.getAmount());

        return paymentRepository.save(payment);
    }

    @Override
    public List<PaymentDetails> getPaymentsByUserId(Long userId) {
        return paymentRepository.findByUser_IdOrderByIdDesc(userId);
    }

    @Override
    public PaymentDetails updatePayment(Long id, PaymentDetailRequest request) {

        PaymentDetails payment = paymentRepository
                .findByIdAndUser_Id(id, request.getUserId())
                .orElseThrow(() ->
                        new RuntimeException("Payment not found"));

        ScrapItem scrapItem = scrapItemRepository
                .findById(request.getScrapItemId())
                .orElseThrow(() ->
                        new RuntimeException("Scrap item not found"));

        payment.setReceivedDate(request.getReceivedDate());
        payment.setScrapItem(scrapItem);
        payment.setAmount(request.getAmount());

        return paymentRepository.save(payment);
    }

    @Override
    public void deletePayment(Long id, Long userId) {

        PaymentDetails payment = paymentRepository
                .findByIdAndUser_Id(id, userId)
                .orElseThrow(() ->
                        new RuntimeException("Payment not found"));

        paymentRepository.delete(payment);
    }
}