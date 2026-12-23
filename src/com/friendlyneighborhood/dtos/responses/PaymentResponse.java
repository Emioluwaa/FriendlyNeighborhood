
package com.friendlyneighborhood.dtos.responses;

import com.friendlyneighborhood.enums.PaymentStatus;
import java.time.LocalDate;

public class PaymentResponse {

    private int paymentId;
    private int occupantId;
    private String occupantName;
    private int billId;
    private double amount;
    private LocalDate paymentDate;
    private PaymentStatus status;

    public PaymentResponse(int paymentId, int occupantId, String occupantName,
                           int billId, double amount, LocalDate paymentDate,
                           PaymentStatus status) {
        this.paymentId = paymentId;
        this.occupantId = occupantId;
        this.occupantName = occupantName;
        this.billId = billId;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.status = status;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public int getOccupantId() {
        return occupantId;
    }

    public String getOccupantName() {
        return occupantName;
    }

    public int getBillId() {
        return billId;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public PaymentStatus getStatus() {
        return status;
    }

}
