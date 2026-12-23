
package com.friendlyneighborhood.controllers;

import com.friendlyneighborhood.dtos.requests.UploadNEPABillRequest;
import com.friendlyneighborhood.dtos.responses.NEPABillResponse;
import com.friendlyneighborhood.services.NEPABillService;

import java.util.ArrayList;

public class NEPABillController {

    private NEPABillService nepaBillService;

    public NEPABillController(NEPABillService nepaBillService) {
        this.nepaBillService = nepaBillService;
    }

    public NEPABillResponse uploadBill(UploadNEPABillRequest request) {
        return nepaBillService.uploadBill(request);
    }

    public NEPABillResponse getBillById(int billId) {
        return nepaBillService.getBillById(billId);
    }

    public NEPABillResponse getBillByBillingMonth(String billingMonth) {
        return nepaBillService.getBillByBillingMonth(billingMonth);
    }

    public ArrayList<NEPABillResponse> getAllBills() {
        return nepaBillService.getAllBills();
    }

}
