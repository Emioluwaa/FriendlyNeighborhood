
package com.friendlyneighborhood.dtos.responses;

import java.time.LocalDate;

public class NEPABillResponse {

    private int billId;
    private double totalAmount;
    private String billingMonth;
    private LocalDate dueDate;
    private double amountPerOccupant;

    public NEPABillResponse(int billId, double totalAmount,
                            String billingMonth, LocalDate dueDate,
                            double amountPerOccupant) {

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

    public String getBillingMonth() {
        return billingMonth;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public double getAmountPerOccupant() {
        return amountPerOccupant;
    }

}
