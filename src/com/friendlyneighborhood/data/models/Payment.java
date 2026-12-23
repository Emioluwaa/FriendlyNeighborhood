
package com.friendlyneighborhood.data.models;

import com.friendlyneighborhood.enums.PaymentStatus;
import java.time.LocalDate;

public class Payment {

    private int paymentId;
    private Occupant occupant;
    private NEPABill nepaBill;
    private double amount;
    private LocalDate paymentDate;
    private PaymentStatus status;

    public Payment(int paymentId, Occupant occupant, NEPABill nepaBill,
                   double amount, LocalDate paymentDate) {
        this.paymentId = paymentId;
        this.occupant = occupant;
        this.nepaBill = nepaBill;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.status = PaymentStatus.PENDING;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public Occupant getOccupant() {
        return occupant;
    }

    public NEPABill getNepaBill() {
        return nepaBill;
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

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }

}
