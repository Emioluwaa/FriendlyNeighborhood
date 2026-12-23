
package com.friendlyneighborhood.controllers;

import com.friendlyneighborhood.dtos.requests.SubmitPaymentRequest;
import com.friendlyneighborhood.dtos.responses.PaymentResponse;
import com.friendlyneighborhood.services.PaymentService;

import java.util.ArrayList;

public class PaymentController {

    private PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public PaymentResponse submitPayment(SubmitPaymentRequest request) {
        return paymentService.submitPayment(request);
    }

    public PaymentResponse getPaymentById(int paymentId) {
        return paymentService.getPaymentById(paymentId);
    }

    public ArrayList<PaymentResponse> getAllPayments() {
        return paymentService.getAllPayments();
    }

    public ArrayList<PaymentResponse> getPaymentsByOccupant(int occupantId) {
        return paymentService.getPaymentsByOccupant(occupantId);
    }

    public ArrayList<PaymentResponse> getPaymentsByBill(int billId) {
        return paymentService.getPaymentsByBill(billId);
    }

}
