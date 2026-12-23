
package com.friendlyneighborhood.dtos.requests;

public class CreateRefundRequest {

    private final int refundId;
    private final int occupantId;
    private final int paymentId;
    private final double amount;
    private final String reason;

    public CreateRefundRequest(int refundId, int occupantId,
                               int paymentId, double amount, String reason) {
        this.refundId = refundId;
        this.occupantId = occupantId;
        this.paymentId = paymentId;
        this.amount = amount;
        this.reason = reason;
    }

    public int getRefundId() {
        return refundId;
    }

    public int getOccupantId() {
        return occupantId;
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

}
