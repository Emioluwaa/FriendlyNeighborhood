
package com.friendlyneighborhood.dtos.requests;

public class SubmitPaymentRequest {

    private int paymentId;
    private int occupantId;
    private int billId;
    private double amount;

    public SubmitPaymentRequest(int paymentId, int occupantId,
                                int billId, double amount) {
        this.paymentId = paymentId;
        this.occupantId = occupantId;
        this.billId = billId;
        this.amount = amount;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public int getOccupantId() {
        return occupantId;
    }

    public int getBillId() {
        return billId;
    }

    public double getAmount() {
        return amount;
    }

}
