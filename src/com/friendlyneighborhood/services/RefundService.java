
package com.friendlyneighborhood.services;

import com.friendlyneighborhood.data.models.Occupant;
import com.friendlyneighborhood.data.models.Payment;
import com.friendlyneighborhood.data.models.Refund;
import com.friendlyneighborhood.data.repositories.OccupantRepository;
import com.friendlyneighborhood.data.repositories.PaymentRepository;
import com.friendlyneighborhood.data.repositories.RefundRepository;
import com.friendlyneighborhood.dtos.requests.CreateRefundRequest;
import com.friendlyneighborhood.dtos.responses.RefundResponse;
import com.friendlyneighborhood.enums.PaymentStatus;
import com.friendlyneighborhood.enums.RefundStatus;
import com.friendlyneighborhood.exceptions.OccupantNotFoundException;
import com.friendlyneighborhood.exceptions.PaymentNotFoundException;
import com.friendlyneighborhood.exceptions.InvalidRefundAmountException;
import com.friendlyneighborhood.exceptions.RefundNotFoundException;

import java.time.LocalDate;
import java.util.ArrayList;

public class RefundService {

    private final RefundRepository refundRepository;
    private final OccupantRepository occupantRepository;
    private final PaymentRepository paymentRepository;

    public RefundService(RefundRepository refundRepository,
                         OccupantRepository occupantRepository,
                         PaymentRepository paymentRepository) {

        this.refundRepository = refundRepository;
        this.occupantRepository = occupantRepository;
        this.paymentRepository = paymentRepository;
    }

    public RefundResponse createRefund(CreateRefundRequest request) {

        Occupant occupant = occupantRepository.findById(request.getOccupantId());

        if (occupant == null) {
            throw new OccupantNotFoundException("Occupant not found.");
        }

        Payment payment = paymentRepository.findById(request.getPaymentId());

        if (payment == null) {
            throw new PaymentNotFoundException("Payment not found.");
        }

        if (payment.getOccupant().getId() != occupant.getId()) {
            throw new IllegalArgumentException(
                    "This payment does not belong to this occupant."
            );
        }

        if (payment.getStatus() != PaymentStatus.CONFIRMED) {
            throw new IllegalStateException(
                    "Only confirmed payments can be refunded."
            );
        }

        if (request.getAmount() <= 0 ||
                request.getAmount() > payment.getAmount()) {
            throw new InvalidRefundAmountException(
                    "Invalid refund amount."
            );
        }

        Refund refund = new Refund(
                request.getRefundId(),
                occupant,
                payment,
                request.getAmount(),
                request.getReason(),
                LocalDate.now()
        );

        if (!refundRepository.addRefund(refund)) {
            throw new IllegalArgumentException("Refund ID already exists.");
        }

        return convertToResponse(refund);
    }

    public RefundResponse getRefundById(int refundId) {

        Refund refund = refundRepository.findById(refundId);

        if (refund == null) {
            throw new RefundNotFoundException("Refund not found.");
        }

        return convertToResponse(refund);
    }

    public RefundResponse approveRefund(int refundId) {

        Refund refund = refundRepository.findById(refundId);

        if (refund == null) {
            throw new RefundNotFoundException("Refund not found.");
        }

        if (refund.getStatus() != RefundStatus.PENDING) {
            throw new IllegalStateException(
                    "Only pending refunds can be approved."
            );
        }

        refundRepository.updateRefundStatus(
                refundId,
                RefundStatus.APPROVED
        );

        return convertToResponse(refund);
    }

    public RefundResponse rejectRefund(int refundId) {

        Refund refund = refundRepository.findById(refundId);

        if (refund == null) {
            throw new RefundNotFoundException("Refund not found.");
        }

        if (refund.getStatus() != RefundStatus.PENDING) {
            throw new IllegalStateException(
                    "Only pending refunds can be rejected."
            );
        }

        refundRepository.updateRefundStatus(
                refundId,
                RefundStatus.REJECTED
        );

        return convertToResponse(refund);
    }

    public ArrayList<RefundResponse> getAllRefunds() {

        ArrayList<RefundResponse> responses = new ArrayList<>();

        for (Refund refund : refundRepository.getAllRefunds()) {
            responses.add(convertToResponse(refund));
        }

        return responses;
    }

    public ArrayList<RefundResponse> getRefundsByOccupant(int occupantId) {

        Occupant occupant = occupantRepository.findById(occupantId);

        if (occupant == null) {
            throw new OccupantNotFoundException("Occupant not found.");
        }

        ArrayList<RefundResponse> responses = new ArrayList<>();

        for (Refund refund : refundRepository.findByOccupant(occupant)) {
            responses.add(convertToResponse(refund));
        }

        return responses;
    }

    public ArrayList<RefundResponse> getRefundsByStatus(RefundStatus status) {

        ArrayList<RefundResponse> responses = new ArrayList<>();

        for (Refund refund : refundRepository.findByStatus(status)) {
            responses.add(convertToResponse(refund));
        }

        return responses;
    }

    private RefundResponse convertToResponse(Refund refund) {

        return new RefundResponse(
                refund.getRefundId(),
                refund.getOccupant().getId(),
                refund.getOccupant().getName(),
                refund.getPayment().getPaymentId(),
                refund.getAmount(),
                refund.getReason(),
                refund.getRefundDate(),
                refund.getStatus()
        );
    }

}
