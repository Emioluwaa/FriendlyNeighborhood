
package com.friendlyneighborhood.dtos.responses;

import com.friendlyneighborhood.enums.RefundStatus;
import java.time.LocalDate;

public class RefundResponse {

    private int refundId;
    private int occupantId;
    private String occupantName;
    private int paymentId;
    private double amount;
    private String reason;
    private LocalDate refundDate;
    private RefundStatus status;

    public RefundResponse(int refundId, int occupantId, String occupantName,
                          int paymentId, double amount, String reason,
                          LocalDate refundDate, RefundStatus status) {
        this.refundId = refundId;
        this.occupantId = occupantId;
        this.occupantName = occupantName;
        this.paymentId = paymentId;
        this.amount = amount;
        this.reason = reason;
        this.refundDate = refundDate;
        this.status = status;
    }

    public int getRefundId() {
        return refundId;
    }

    public int getOccupantId() {
        return occupantId;
    }

    public String getOccupantName() {
        return occupantName;
    }

    public int getPaymentId() {
        return paymentId;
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

}
