
package com.friendlyneighborhood.data.repositories;

import com.friendlyneighborhood.data.models.Refund;
import com.friendlyneighborhood.data.models.Occupant;
import com.friendlyneighborhood.data.models.Payment;
import com.friendlyneighborhood.enums.RefundStatus;

import java.util.ArrayList;

public class RefundRepository {

    private final ArrayList<Refund> refunds = new ArrayList<>();

    public boolean addRefund(Refund refund) {

        if (findById(refund.getRefundId()) != null) {
            return false;
        }

        refunds.add(refund);
        return true;
    }

    public Refund findById(int refundId) {

        for (Refund refund : refunds) {
            if (refund.getRefundId() == refundId) {
                return refund;
            }
        }

        return null;
    }

    public ArrayList<Refund> findByOccupant(Occupant occupant) {

        ArrayList<Refund> occupantRefunds = new ArrayList<>();

        for (Refund refund : refunds) {
            if (refund.getOccupant().getId() == occupant.getId()) {
                occupantRefunds.add(refund);
            }
        }

        return occupantRefunds;
    }

    public ArrayList<Refund> findByPayment(Payment payment) {

        ArrayList<Refund> paymentRefunds = new ArrayList<>();

        for (Refund refund : refunds) {
            if (refund.getPayment().getPaymentId() == payment.getPaymentId()) {
                paymentRefunds.add(refund);
            }
        }

        return paymentRefunds;
    }

    public ArrayList<Refund> findByStatus(RefundStatus status) {

        ArrayList<Refund> statusRefunds = new ArrayList<>();

        for (Refund refund : refunds) {
            if (refund.getStatus() == status) {
                statusRefunds.add(refund);
            }
        }

        return statusRefunds;
    }

    public ArrayList<Refund> getAllRefunds() {
        return new ArrayList<>(refunds);
    }

    public boolean updateRefundStatus(int refundId, RefundStatus status) {

        Refund refund = findById(refundId);

        if (refund == null) {
            return false;
        }

        refund.setStatus(status);
        return true;
    }

}
