
package com.friendlyneighborhood.data.models;

import com.friendlyneighborhood.enums.RefundStatus;
import java.time.LocalDate;

public class Refund {

    private final int refundId;
    private final Occupant occupant;
    private final Payment payment;
    private double amount;
    private String reason;
    private final LocalDate refundDate;
    private RefundStatus status;

    public Refund(int refundId, Occupant occupant, Payment payment,
                  double amount, String reason, LocalDate refundDate) {
        this.refundId = refundId;
        this.occupant = occupant;
        this.payment = payment;
        this.amount = amount;
        this.reason = reason;
        this.refundDate = refundDate;
        this.status = RefundStatus.PENDING;
    }

    public int getRefundId() {
        return refundId;
    }

    public Occupant getOccupant() {
        return occupant;
    }

    public Payment getPayment() {
        return payment;
    }

    public double getAmount() {
        return amount;
    }

    public String getReason() {
        return reason;
    }

    public LocalDate getRefundDate() {
        return refundDate;
    }

    public RefundStatus getStatus() {
        return status;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setStatus(RefundStatus status) {
        this.status = status;
    }
}
