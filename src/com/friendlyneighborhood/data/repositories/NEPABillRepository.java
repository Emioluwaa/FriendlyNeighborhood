
package com.friendlyneighborhood.data.repositories;

import com.friendlyneighborhood.data.models.NEPABill;
import java.util.ArrayList;

public class NEPABillRepository {

    private final ArrayList<NEPABill> bills = new ArrayList<>();

    public boolean addBill(NEPABill bill) {

        if (findById(bill.getBillId()) != null) {
            return false;
        }

        if (findByBillingMonth(bill.getBillingMonth()) != null) {
            return false;
        }

        bills.add(bill);
        return true;
    }

    public NEPABill findById(int billId) {

        for (NEPABill bill : bills) {
            if (bill.getBillId() == billId) {
                return bill;
            }
        }

        return null;
    }

    public NEPABill findByBillingMonth(String billingMonth) {

        for (NEPABill bill : bills) {
            if (bill.getBillingMonth().equalsIgnoreCase(billingMonth)) {
                return bill;
            }
        }

        return null;
    }

    public ArrayList<NEPABill> getAllBills() {
        return new ArrayList<>(bills);
    }

}
