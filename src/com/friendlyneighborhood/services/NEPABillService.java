
package com.friendlyneighborhood.services;

import com.friendlyneighborhood.data.models.NEPABill;
import com.friendlyneighborhood.data.repositories.NEPABillRepository;
import com.friendlyneighborhood.data.repositories.OccupantRepository;
import com.friendlyneighborhood.dtos.requests.UploadNEPABillRequest;
import com.friendlyneighborhood.dtos.responses.NEPABillResponse;
import com.friendlyneighborhood.exceptions.NEPABillNotFoundException;

import java.util.ArrayList;

public class NEPABillService {

    private final NEPABillRepository nepaBillRepository;
    private final OccupantRepository occupantRepository;

    public NEPABillService(NEPABillRepository nepaBillRepository,
                           OccupantRepository occupantRepository) {

        this.nepaBillRepository = nepaBillRepository;
        this.occupantRepository = occupantRepository;
    }

    public NEPABillResponse uploadBill(UploadNEPABillRequest request) {

        if (request.getTotalAmount() <= 0) {
            throw new IllegalArgumentException(
                    "Bill amount must be greater than zero."
            );
        }

        if (request.getBillingMonth() == null ||
                request.getBillingMonth().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Billing month cannot be empty."
            );
        }

        if (request.getDueDate() == null) {
            throw new IllegalArgumentException(
                    "Due date cannot be empty."
            );
        }

        int activeOccupants = occupantRepository.getActiveOccupantCount();

        if (activeOccupants == 0) {
            throw new IllegalStateException(
                    "Cannot upload bill because there are no active occupants."
            );
        }

        double amountPerOccupant =
                request.getTotalAmount() / activeOccupants;

        NEPABill bill = new NEPABill(
                request.getBillId(),
                request.getTotalAmount(),
                request.getBillingMonth(),
                request.getDueDate(),
                amountPerOccupant
        );

        if (!nepaBillRepository.addBill(bill)) {
            throw new IllegalArgumentException(
                    "Bill ID or billing month already exists."
            );
        }

        return convertToResponse(bill);
    }

    public NEPABillResponse getBillById(int billId) {

        NEPABill bill = nepaBillRepository.findById(billId);

        if (bill == null) {
            throw new NEPABillNotFoundException(
                    "NEPA bill not found."
            );
        }

        return convertToResponse(bill);
    }

    public NEPABillResponse getBillByBillingMonth(String billingMonth) {

        NEPABill bill =
                nepaBillRepository.findByBillingMonth(billingMonth);

        if (bill == null) {
            throw new NEPABillNotFoundException(
                    "NEPA bill not found for this month."
            );
        }

        return convertToResponse(bill);
    }

    public ArrayList<NEPABillResponse> getAllBills() {

        ArrayList<NEPABillResponse> responses = new ArrayList<>();

        for (NEPABill bill : nepaBillRepository.getAllBills()) {
            responses.add(convertToResponse(bill));
        }

        return responses;
    }

    private NEPABillResponse convertToResponse(NEPABill bill) {

        return new NEPABillResponse(
                bill.getBillId(),
                bill.getTotalAmount(),
                bill.getBillingMonth(),
                bill.getDueDate(),
                bill.getAmountPerOccupant()
        );
    }

}
