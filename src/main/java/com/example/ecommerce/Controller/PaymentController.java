package com.example.ecommerce.Controller;


import com.example.ecommerce.Model.PaymentDetails.PaymentDetailRequest;
import com.example.ecommerce.Model.PaymentDetails.PaymentDetails;


import com.example.ecommerce.Service.PaymentDetails.PaymentDetailService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    private final PaymentDetailService paymentDetailsService;

    public PaymentController(
            PaymentDetailService paymentDetailsService) {
        this.paymentDetailsService = paymentDetailsService;
    }

    @PostMapping("/create")
    public ResponseEntity<?> createPayment(
            @RequestBody PaymentDetailRequest request) {

        try {
            PaymentDetails payment =
                    paymentDetailsService.createPayment(request);

            return ResponseEntity.status(HttpStatus.CREATED).body(
                    java.util.Map.of(
                            "message", "Payment received successfully",
                            "paymentId", payment.getId()
                    )
            );

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(
                    java.util.Map.of("message", e.getMessage())
            );
        }
    }

    @GetMapping("/list")
    public ResponseEntity<?> getPayments(
            @RequestParam Long userId) {

        return ResponseEntity.ok(
                paymentDetailsService.getPaymentsByUserId(userId)
        );
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updatePayment(
            @PathVariable Long id,
            @RequestBody PaymentDetailRequest request) {

        try {
            PaymentDetails payment =
                    paymentDetailsService.updatePayment(id, request);

            return ResponseEntity.ok(
                    java.util.Map.of(
                            "message", "Payment updated successfully",
                            "paymentId", payment.getId()
                    )
            );

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(
                    java.util.Map.of("message", e.getMessage())
            );
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePayment(
            @PathVariable Long id,
            @RequestParam Long userId) {

        try {
            paymentDetailsService.deletePayment(id, userId);

            return ResponseEntity.ok(
                    java.util.Map.of(
                            "message", "Payment deleted successfully"
                    )
            );

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(
                    java.util.Map.of("message", e.getMessage())
            );
        }
    }
}