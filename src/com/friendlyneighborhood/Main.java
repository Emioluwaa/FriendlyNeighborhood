
package com.friendlyneighborhood;

import com.friendlyneighborhood.controllers.*;
import com.friendlyneighborhood.data.models.NEPABill;
import com.friendlyneighborhood.data.repositories.*;
import com.friendlyneighborhood.services.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        OccupantRepository occupantRepository = new OccupantRepository();
        NEPABillRepository nepaBillRepository = new NEPABillRepository();
        PaymentRepository paymentRepository = new PaymentRepository();
        RefundRepository refundRepository = new RefundRepository();

        OccupantService occupantService =
                new OccupantService(occupantRepository);

        NEPABillService nepaBillService =
                new NEPABillService(nepaBillRepository, occupantRepository);

        PaymentService paymentService =
                new PaymentService(
                        paymentRepository,
                        occupantRepository,
                        nepaBillRepository
                );

        RefundService refundService =
                new RefundService(
                        refundRepository,
                        occupantRepository,
                        paymentRepository
                );

        AdministratorService administratorService =
                new AdministratorService(
                        occupantService,
                        nepaBillService,
                        paymentService,
                        refundService
                );

        OccupantController occupantController =
                new OccupantController(occupantService, nepaBillService, paymentService, input);

        NEPABillController nepaBillController =
                new NEPABillController(nepaBillService);

        PaymentController paymentController =
                new PaymentController(paymentService);

        RefundController refundController =
                new RefundController(refundService);

        AdministratorController administratorController =
                new AdministratorController(administratorService, input);

        System.out.println("====================================");
        System.out.println("       FRIENDLY NEIGHBORHOOD");
        System.out.println("   NEPA BILL SHARING SYSTEM");
        System.out.println("====================================");

        while (true) {

            System.out.println("\nMAIN MENU");
            System.out.println("1. Administrator");
            System.out.println("2. Occupant");
            System.out.println("3. Register as a new Occupant");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {

                System.out.print("Enter username: ");
                String username = input.nextLine();

                System.out.print("Enter password: ");
                String password = input.nextLine();

                if (username.equals("admin") &&
                        password.equals("admin123")) {

                    System.out.println("\nAdministrator login successful.");

                    administratorController.showDashboard();

                } else {
                    System.out.println("\nInvalid username or password.");
                }

            } else if (choice == 2) {

                System.out.println("Occupant login will be implemented next.");

            } else if (choice == 3) {

                occupantController.registerOccupant();

            } else if (choice == 4) {

                System.out.println("Thank you for using Friendly Neighborhood.");
                break;

            } else {

                System.out.println("Invalid option. Try again.");
            }
        }
    }
}
