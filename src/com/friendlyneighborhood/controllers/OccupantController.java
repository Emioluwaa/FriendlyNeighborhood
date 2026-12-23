
package com.friendlyneighborhood.controllers;

import com.friendlyneighborhood.dtos.requests.CreateOccupantRequest;
import com.friendlyneighborhood.dtos.responses.OccupantResponse;
import com.friendlyneighborhood.dtos.responses.NEPABillResponse;
import com.friendlyneighborhood.dtos.responses.PaymentResponse;
import com.friendlyneighborhood.services.OccupantService;
import com.friendlyneighborhood.services.NEPABillService;
import com.friendlyneighborhood.services.PaymentService;

import java.util.ArrayList;
import java.util.Scanner;

public class OccupantController {

    private final OccupantService occupantService;
    private final NEPABillService nepaBillService;
    private final PaymentService paymentService;
    private final Scanner input;

    public OccupantController(OccupantService occupantService,
                              NEPABillService nepaBillService,
                              PaymentService paymentService,
                              Scanner input) {

        this.occupantService = occupantService;
        this.nepaBillService = nepaBillService;
        this.paymentService = paymentService;
        this.input = input;
    }

    public void registerOccupant() {

        System.out.println("\n========== OCCUPANT REGISTRATION ==========");

        System.out.print("Enter occupant ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Enter full name: ");
        String name = input.nextLine();

        System.out.print("Create username: ");
        String username = input.nextLine();

        System.out.print("Create password: ");
        String password = input.nextLine();

        CreateOccupantRequest request =
                new CreateOccupantRequest(id, name, username, password);

        try {

            OccupantResponse occupant =
                    occupantService.createOccupant(request);

            System.out.println("\nRegistration successful!");
            System.out.println("Welcome, " + occupant.getName());
            System.out.println("Your occupant ID is: " + occupant.getId());

        } catch (RuntimeException e) {

            System.out.println("\nRegistration failed: " + e.getMessage());
        }
    }

    public void login() {

        System.out.println("\n========== OCCUPANT LOGIN ==========");

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        try {

            OccupantResponse occupant =
                    occupantService.login(username, password);

            System.out.println("\nLogin successful!");
            showDashboard(occupant);

        } catch (RuntimeException e) {

            System.out.println("\nLogin failed: " + e.getMessage());
        }
    }

    public void showDashboard(OccupantResponse occupant) {

        while (true) {

            System.out.println("\n====================================");
            System.out.println("          OCCUPANT DASHBOARD");
            System.out.println("====================================");
            System.out.println("Welcome, " + occupant.getName());
            System.out.println("Occupant ID: " + occupant.getId());

            System.out.println("\n1. View Monthly NEPA Bills");
            System.out.println("2. View Payment History");
            System.out.println("3. Logout");
            System.out.print("Choose an option: ");

            int choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {

                viewMonthlyBills();

            } else if (choice == 2) {

                viewPaymentHistory(occupant.getId());

            } else if (choice == 3) {

                System.out.println("\nYou have logged out successfully.");
                break;

            } else {

                System.out.println("\nInvalid option. Try again.");
            }
        }
    }

    public void viewMonthlyBills() {

        ArrayList<NEPABillResponse> bills =
                nepaBillService.getAllBills();

        if (bills.isEmpty()) {
            System.out.println("\nNo NEPA bills have been uploaded yet.");
            return;
        }

        System.out.println("\n========== MONTHLY NEPA BILLS ==========");

        for (NEPABillResponse bill : bills) {

            System.out.println("\nBill ID: " + bill.getBillId());
            System.out.println("Billing Month: " + bill.getBillingMonth());
            System.out.println("Total Bill: ₦" + bill.getTotalAmount());
            System.out.println("Your Share: ₦" +
                    bill.getAmountPerOccupant());
            System.out.println("Due Date: " + bill.getDueDate());
        }
    }

    public void viewPaymentHistory(int occupantId) {

        ArrayList<PaymentResponse> payments =
                paymentService.getPaymentsByOccupant(occupantId);

        if (payments.isEmpty()) {
            System.out.println("\nYou have not made any payments yet.");
            return;
        }

        System.out.println("\n========== YOUR PAYMENT HISTORY ==========");

        for (PaymentResponse payment : payments) {

            System.out.println("\nPayment ID: " + payment.getPaymentId());
            System.out.println("Bill ID: " + payment.getBillId());
            System.out.println("Amount Paid: ₦" + payment.getAmount());
            System.out.println("Payment Date: " + payment.getPaymentDate());
            System.out.println("Status: " + payment.getStatus());
        }
    }

    public OccupantResponse getOccupantById(int id) {
        return occupantService.getOccupantById(id);
    }

    public ArrayList<OccupantResponse> getAllOccupants() {
        return occupantService.getAllOccupants();
    }

    public ArrayList<OccupantResponse> getActiveOccupants() {
        return occupantService.getActiveOccupants();
    }

    public void deactivateOccupant(int id) {
        occupantService.deactivateOccupant(id);
    }

}
