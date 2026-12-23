
package com.friendlyneighborhood.controllers;

import com.friendlyneighborhood.dtos.responses.OccupantResponse;
import com.friendlyneighborhood.dtos.responses.NEPABillResponse;
import com.friendlyneighborhood.dtos.responses.PaymentResponse;
import com.friendlyneighborhood.dtos.responses.RefundResponse;
import com.friendlyneighborhood.services.AdministratorService;

import java.util.ArrayList;
import java.util.Scanner;

public class AdministratorController {

    private final AdministratorService administratorService;
    private final Scanner input;

    public AdministratorController(AdministratorService administratorService,
                                   Scanner input) {
        this.administratorService = administratorService;
        this.input = input;
    }

    public void showDashboard() {

        while (true) {

            System.out.println("\n====================================");
            System.out.println("       ADMINISTRATOR DASHBOARD");
            System.out.println("====================================");
            System.out.println("1. View All Occupants");
            System.out.println("2. View Active Occupants");
            System.out.println("3. View NEPA Bills");
            System.out.println("4. View Pending Payments");
            System.out.println("5. Logout");
            System.out.print("Choose an option: ");

            int choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                viewAllOccupants();

            } else if (choice == 2) {
                viewActiveOccupants();

            } else if (choice == 3) {
                viewAllBills();

            } else if (choice == 4) {
                viewPendingPayments();

            } else if (choice == 5) {
                System.out.println("Administrator logged out.");
                break;

            } else {
                System.out.println("Invalid option. Try again.");
            }
        }
    }

    public void viewAllOccupants() {

        ArrayList<OccupantResponse> occupants =
                administratorService.getAllOccupants();

        for (OccupantResponse occupant : occupants) {

            System.out.println("\nOccupant ID: " + occupant.getId());
            System.out.println("Name: " + occupant.getName());
            System.out.println("Username: " + occupant.getUsername());
            System.out.println("Active: " + occupant.isActive());
        }
    }

    public void viewActiveOccupants() {

        ArrayList<OccupantResponse> occupants =
                administratorService.getActiveOccupants();

        for (OccupantResponse occupant : occupants) {

            System.out.println("\nOccupant ID: " + occupant.getId());
            System.out.println("Name: " + occupant.getName());
            System.out.println("Username: " + occupant.getUsername());
        }
    }

    public void viewAllBills() {

        ArrayList<NEPABillResponse> bills =
                administratorService.getAllBills();

        for (NEPABillResponse bill : bills) {

            System.out.println("\nBill ID: " + bill.getBillId());
            System.out.println("Billing Month: " + bill.getBillingMonth());
            System.out.println("Total Amount: " + bill.getTotalAmount());
            System.out.println("Amount Per Occupant: " +
                    bill.getAmountPerOccupant());
            System.out.println("Due Date: " + bill.getDueDate());
        }
    }

    public void viewPendingPayments() {

        ArrayList<PaymentResponse> payments =
                administratorService.getPendingPayments();

        for (PaymentResponse payment : payments) {

            System.out.println("\nPayment ID: " + payment.getPaymentId());
            System.out.println("Occupant: " + payment.getOccupantName());
            System.out.println("Amount: " + payment.getAmount());
            System.out.println("Status: " + payment.getStatus());
        }
    }

    public ArrayList<OccupantResponse> getAllOccupants() {
        return administratorService.getAllOccupants();
    }

    public ArrayList<OccupantResponse> getActiveOccupants() {
        return administratorService.getActiveOccupants();
    }

    public ArrayList<NEPABillResponse> getAllBills() {
        return administratorService.getAllBills();
    }

    public ArrayList<PaymentResponse> getAllPayments() {
        return administratorService.getAllPayments();
    }

    public ArrayList<PaymentResponse> getPendingPayments() {
        return administratorService.getPendingPayments();
    }

    public ArrayList<PaymentResponse> getConfirmedPayments() {
        return administratorService.getConfirmedPayments();
    }

    public ArrayList<PaymentResponse> getRejectedPayments() {
        return administratorService.getRejectedPayments();
    }

    public PaymentResponse confirmPayment(int paymentId) {
        return administratorService.confirmPayment(paymentId);
    }

    public PaymentResponse rejectPayment(int paymentId) {
        return administratorService.rejectPayment(paymentId);
    }

    public ArrayList<RefundResponse> getAllRefunds() {
        return administratorService.getAllRefunds();
    }

    public ArrayList<RefundResponse> getPendingRefunds() {
        return administratorService.getPendingRefunds();
    }

    public ArrayList<RefundResponse> getApprovedRefunds() {
        return administratorService.getApprovedRefunds();
    }

    public ArrayList<RefundResponse> getRejectedRefunds() {
        return administratorService.getRejectedRefunds();
    }

    public RefundResponse approveRefund(int refundId) {
        return administratorService.approveRefund(refundId);
    }

    public RefundResponse rejectRefund(int refundId) {
        return administratorService.rejectRefund(refundId);
    }

    public void deactivateOccupant(int occupantId) {
        administratorService.deactivateOccupant(occupantId);
    }

}
