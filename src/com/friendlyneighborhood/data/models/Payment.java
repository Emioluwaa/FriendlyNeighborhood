package com.friendlyneighborhood.data.models;

import com.friendlyneighborhood.enums.PaymentStatus;
import java.time.LocalDate;

public class Payment {

    private int paymentId;
    private Occupant occupant;
    private NEPABill nepaBill;
    private double amount;
    private LocalDate paymentDate;
    private PaymentStatus status;

}