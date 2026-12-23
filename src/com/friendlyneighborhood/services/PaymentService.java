
package com.friendlyneighborhood.services;

import com.friendlyneighborhood.data.models.Occupant;
import com.friendlyneighborhood.data.models.NEPABill;
import com.friendlyneighborhood.data.models.Payment;
import com.friendlyneighborhood.data.repositories.OccupantRepository;
import com.friendlyneighborhood.data.repositories.NEPABillRepository;
import com.friendlyneighborhood.data.repositories.PaymentRepository;
import com.friendlyneighborhood.dtos.requests.SubmitPaymentRequest;
import com.friendlyneighborhood.dtos.responses.PaymentResponse;
import com.friendlyneighborhood.enums.PaymentStatus;
import com.friendlyneighborhood.exceptions.OccupantNotFoundException;
import com.friendlyneighborhood.exceptions.NEPABillNotFoundException;
import com.friendlyneighborhood.exceptions.PaymentNotFoundException;
import com.friendlyneighborhood.exceptions.InvalidPaymentAmountException;

import java.time.LocalDate;
import java.util.ArrayList;

public class PaymentService {

    private PaymentRepository paymentRepository;
    private OccupantRepository occupantRepository;
    private NEPABillRepository nepaBillRepository;

    public PaymentService(PaymentRepository paymentRepository,
                          OccupantRepository occupantRepository,
                          NEPABillRepository nepaBillRepository) {

        this.paymentRepository = paymentRepository;
        this.occupantRepository = occupantRepository;
        this.nepaBillRepository = nepaBillRepository;
    }

    public PaymentResponse submitPayment(SubmitPaymentRequest request) {

        Occupant occupant = occupantRepository.findById(request.getOccupantId());

        if (occupant == null || !occupant.isActive()) {
            throw new OccupantNotFoundException("Active occupant not found.");
        }

        NEPABill bill = nepaBillRepository.findById(request.getBillId());

        if (bill == null) {
            throw new NEPABillNotFoundException("NEPA bill not found.");
        }

        if (request.getAmount() <= 0) {
            throw new InvalidPaymentAmountException(
                    "Payment amount must be greater than zero."
            );
        }

        Payment payment = new Payment(
                request.getPaymentId(),
                occupant,
                bill,
                request.getAmount(),
                LocalDate.now()
        );

        if (!paymentRepository.addPayment(payment)) {
            throw new IllegalArgumentException("Payment ID already exists.");
        }

        return convertToResponse(payment);
    }

    public PaymentResponse getPaymentById(int paymentId) {

        Payment payment = paymentRepository.findById(paymentId);

        if (payment == null) {
            throw new PaymentNotFoundException("Payment not found.");
        }

        return convertToResponse(payment);
    }

    public PaymentResponse confirmPayment(int paymentId) {

        Payment payment = paymentRepository.findById(paymentId);

        if (payment == null) {
            throw new PaymentNotFoundException("Payment not found.");
        }

        if (payment.getStatus() != PaymentStatus.PENDING) {
            throw new IllegalStateException(
                    "Only pending payments can be confirmed."
            );
        }

        paymentRepository.updatePaymentStatus(
                paymentId,
                PaymentStatus.CONFIRMED
        );

        return convertToResponse(payment);
    }

    public PaymentResponse rejectPayment(int paymentId) {

        Payment payment = paymentRepository.findById(paymentId);

        if (payment == null) {
            throw new PaymentNotFoundException("Payment not found.");
        }

        if (payment.getStatus() != PaymentStatus.PENDING) {
            throw new IllegalStateException(
                    "Only pending payments can be rejected."
            );
        }

        paymentRepository.updatePaymentStatus(
                paymentId,
                PaymentStatus.REJECTED
        );

        return convertToResponse(payment);
    }

    public ArrayList<PaymentResponse> getAllPayments() {

        ArrayList<PaymentResponse> responses = new ArrayList<>();

        for (Payment payment : paymentRepository.getAllPayments()) {
            responses.add(convertToResponse(payment));
        }

        return responses;
    }

    public ArrayList<PaymentResponse> getPaymentsByOccupant(int occupantId) {

        Occupant occupant = occupantRepository.findById(occupantId);

        if (occupant == null) {
            throw new OccupantNotFoundException("Occupant not found.");
        }

        ArrayList<PaymentResponse> responses = new ArrayList<>();

        for (Payment payment : paymentRepository.findByOccupant(occupant)) {
            responses.add(convertToResponse(payment));
        }

        return responses;
    }

    public ArrayList<PaymentResponse> getPaymentsByBill(int billId) {

        NEPABill bill = nepaBillRepository.findById(billId);

        if (bill == null) {
            throw new NEPABillNotFoundException("NEPA bill not found.");
        }

        ArrayList<PaymentResponse> responses = new ArrayList<>();

        for (Payment payment : paymentRepository.findByBill(bill)) {
            responses.add(convertToResponse(payment));
        }

        return responses;
    }

    public ArrayList<PaymentResponse> getPaymentsByStatus(PaymentStatus status) {

        ArrayList<PaymentResponse> responses = new ArrayList<>();

        for (Payment payment : paymentRepository.findByStatus(status)) {
            responses.add(convertToResponse(payment));
        }

        return responses;
    }

    private PaymentResponse convertToResponse(Payment payment) {

        return new PaymentResponse(
                payment.getPaymentId(),
                payment.getOccupant().getId(),
                payment.getOccupant().getName(),
                payment.getNepaBill().getBillId(),
                payment.getAmount(),
                payment.getPaymentDate(),
                payment.getStatus()
        );
    }

}
