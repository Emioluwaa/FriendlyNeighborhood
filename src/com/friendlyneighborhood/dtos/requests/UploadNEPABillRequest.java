
package com.friendlyneighborhood.dtos.requests;

import java.time.LocalDate;

public class UploadNEPABillRequest {

    private int billId;
    private double totalAmount;
    private String billingMonth;
    private LocalDate dueDate;

    public UploadNEPABillRequest(int billId, double totalAmount,
                                 String billingMonth, LocalDate dueDate) {
        this.billId = billId;
        this.totalAmount = totalAmount;
        this.billingMonth = billingMonth;
        this.dueDate = dueDate;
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

}
