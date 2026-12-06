package com.example.ecommerce.Service.PaymentDetails;

import com.example.ecommerce.Model.PaymentDetails.PaymentDetailRequest;
import com.example.ecommerce.Model.PaymentDetails.PaymentDetails;
import com.example.ecommerce.Model.Customer;
import com.example.ecommerce.Model.User;

import com.example.ecommerce.Repository.PaymentRepository;
import com.example.ecommerce.Repository.CustomerRepository;
import com.example.ecommerce.Repository.UserRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class PaymentDetailServiceImp implements PaymentDetailService {

    private final PaymentRepository paymentRepository;
    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;

    public PaymentDetailServiceImp(
            PaymentRepository paymentRepository,
            CustomerRepository customerRepository,
            UserRepository userRepository) {

        this.paymentRepository = paymentRepository;
        this.customerRepository = customerRepository;
        this.userRepository = userRepository;
    }

    @Override
    public PaymentDetails createPayment(PaymentDetailRequest request) {

        validateRequest(request);

        Customer customer = customerRepository
                .findById(request.getCustomerId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Customer not found"));

        User user = userRepository
                .findById(request.getUserId())
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found"));

        PaymentDetails payment = new PaymentDetails();

        payment.setReceivedDate(request.getReceivedDate());
        payment.setCustomer(customer);
        payment.setUser(user);
        payment.setAmount(request.getAmount());
        payment.setPaymentMode(request.getPaymentMode());
        return paymentRepository.save(payment);
    }

    @Override
    public List<PaymentDetails> getPaymentsByUserId(Long userId) {

        return paymentRepository.findByUser_IdOrderByIdDesc(userId);
    }

    @Override
    public PaymentDetails updatePayment(
            Long id,
            PaymentDetailRequest request) {

        validateRequest(request);

        PaymentDetails payment = paymentRepository
                .findByIdAndUser_Id(id, request.getUserId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Payment not found"));

        Customer customer = customerRepository
                .findById(request.getCustomerId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Customer not found"));

        payment.setReceivedDate(request.getReceivedDate());
        payment.setCustomer(customer);
        payment.setAmount(request.getAmount());
        payment.setPaymentMode(request.getPaymentMode());

        return paymentRepository.save(payment);
    }

    @Override
    public void deletePayment(Long id, Long userId) {

        PaymentDetails payment = paymentRepository
                .findByIdAndUser_Id(id, userId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Payment not found"));

        paymentRepository.delete(payment);
    }

    private void validateRequest(PaymentDetailRequest request) {

        if (request.getUserId() == null) {
            throw new IllegalArgumentException("User ID is required");
        }

        if (request.getCustomerId() == null) {
            throw new IllegalArgumentException("Customer ID is required");
        }

        if (request.getReceivedDate() == null) {
            throw new IllegalArgumentException("Received date is required");
        }

        if (request.getAmount() == null ||
                request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
    }
}