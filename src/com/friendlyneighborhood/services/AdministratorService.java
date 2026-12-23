
package com.friendlyneighborhood.services;

import com.friendlyneighborhood.dtos.responses.OccupantResponse;
import com.friendlyneighborhood.dtos.responses.NEPABillResponse;
import com.friendlyneighborhood.dtos.responses.PaymentResponse;
import com.friendlyneighborhood.dtos.responses.RefundResponse;
import com.friendlyneighborhood.enums.PaymentStatus;
import com.friendlyneighborhood.enums.RefundStatus;

import java.util.ArrayList;

public class AdministratorService {

    private OccupantService occupantService;
    private NEPABillService nepaBillService;
    private PaymentService paymentService;
    private RefundService refundService;

    public AdministratorService(OccupantService occupantService,
                                NEPABillService nepaBillService,
                                PaymentService paymentService,
                                RefundService refundService) {

        this.occupantService = occupantService;
        this.nepaBillService = nepaBillService;
        this.paymentService = paymentService;
        this.refundService = refundService;
    }

    public ArrayList<OccupantResponse> getAllOccupants() {
        return occupantService.getAllOccupants();
    }

    public ArrayList<OccupantResponse> getActiveOccupants() {
        return occupantService.getActiveOccupants();
    }

    public ArrayList<NEPABillResponse> getAllBills() {
        return nepaBillService.getAllBills();
    }

    public ArrayList<PaymentResponse> getAllPayments() {
        return paymentService.getAllPayments();
    }

    public ArrayList<PaymentResponse> getPendingPayments() {
        return paymentService.getPaymentsByStatus(PaymentStatus.PENDING);
    }

    public ArrayList<PaymentResponse> getConfirmedPayments() {
        return paymentService.getPaymentsByStatus(PaymentStatus.CONFIRMED);
    }

    public ArrayList<PaymentResponse> getRejectedPayments() {
        return paymentService.getPaymentsByStatus(PaymentStatus.REJECTED);
    }

    public PaymentResponse confirmPayment(int paymentId) {
        return paymentService.confirmPayment(paymentId);
    }

    public PaymentResponse rejectPayment(int paymentId) {
        return paymentService.rejectPayment(paymentId);
    }

    public ArrayList<RefundResponse> getAllRefunds() {
        return refundService.getAllRefunds();
    }

    public ArrayList<RefundResponse> getPendingRefunds() {
        return refundService.getRefundsByStatus(RefundStatus.PENDING);
    }

    public ArrayList<RefundResponse> getApprovedRefunds() {
        return refundService.getRefundsByStatus(RefundStatus.APPROVED);
    }

    public ArrayList<RefundResponse> getRejectedRefunds() {
        return refundService.getRefundsByStatus(RefundStatus.REJECTED);
    }

    public RefundResponse approveRefund(int refundId) {
        return refundService.approveRefund(refundId);
    }

    public RefundResponse rejectRefund(int refundId) {
        return refundService.rejectRefund(refundId);
    }

    public void deactivateOccupant(int occupantId) {
        occupantService.deactivateOccupant(occupantId);
    }

}
