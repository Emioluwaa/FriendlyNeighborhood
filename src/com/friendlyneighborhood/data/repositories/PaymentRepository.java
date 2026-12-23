
package com.friendlyneighborhood.data.repositories;

import com.friendlyneighborhood.data.models.Occupant;
import com.friendlyneighborhood.data.models.NEPABill;
import com.friendlyneighborhood.data.models.Payment;
import com.friendlyneighborhood.enums.PaymentStatus;

import java.util.ArrayList;

public class PaymentRepository {

    private final ArrayList<Payment> payments = new ArrayList<>();

    public boolean addPayment(Payment payment) {

        if (findById(payment.getPaymentId()) != null) {
            return false;
        }

        payments.add(payment);
        return true;
    }

    public Payment findById(int paymentId) {

        for (Payment payment : payments) {
            if (payment.getPaymentId() == paymentId) {
                return payment;
            }
        }

        return null;
    }

    public ArrayList<Payment> findByOccupant(Occupant occupant) {

        ArrayList<Payment> occupantPayments = new ArrayList<>();

        for (Payment payment : payments) {
            if (payment.getOccupant().getId() == occupant.getId()) {
                occupantPayments.add(payment);
            }
        }

        return occupantPayments;
    }

    public ArrayList<Payment> findByBill(NEPABill nepaBill) {

        ArrayList<Payment> billPayments = new ArrayList<>();

        for (Payment payment : payments) {
            if (payment.getNepaBill().getBillId() == nepaBill.getBillId()) {
                billPayments.add(payment);
            }
        }

        return billPayments;
    }

    public ArrayList<Payment> findByStatus(PaymentStatus status) {

        ArrayList<Payment> statusPayments = new ArrayList<>();

        for (Payment payment : payments) {
            if (payment.getStatus() == status) {
                statusPayments.add(payment);
            }
        }

        return statusPayments;
    }

    public ArrayList<Payment> getAllPayments() {
        return new ArrayList<>(payments);
    }

    public void updatePaymentStatus(int paymentId, PaymentStatus status) {

        Payment payment = findById(paymentId);

        if (payment == null) {
            return;
        }

        payment.setStatus(status);
    }

}
