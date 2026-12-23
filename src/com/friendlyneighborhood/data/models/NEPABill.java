
package com.friendlyneighborhood.data.models;

import java.time.LocalDate;

public class NEPABill {

    private final int billId;
    private double totalAmount;
    private String billingMonth;
    private LocalDate dueDate;
    private double amountPerOccupant;

    public NEPABill(int billId, double totalAmount, String billingMonth,
                    LocalDate dueDate, double amountPerOccupant) {

        this.billId = billId;
        this.totalAmount = totalAmount;
        this.billingMonth = billingMonth;
        this.dueDate = dueDate;
        this.amountPerOccupant = amountPerOccupant;
    }

    public int getBillId() {
        return billId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getBillingMonth() {
        return billingMonth;
    }

    public void setBillingMonth(String billingMonth) {
        this.billingMonth = billingMonth;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public double getAmountPerOccupant() {
        return amountPerOccupant;
    }

}
