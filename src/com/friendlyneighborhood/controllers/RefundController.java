
package com.friendlyneighborhood.controllers;

import com.friendlyneighborhood.dtos.requests.CreateRefundRequest;
import com.friendlyneighborhood.dtos.responses.RefundResponse;
import com.friendlyneighborhood.services.RefundService;

import java.util.ArrayList;

public class RefundController {

    private RefundService refundService;

    public RefundController(RefundService refundService) {
        this.refundService = refundService;
    }

    public RefundResponse createRefund(CreateRefundRequest request) {
        return refundService.createRefund(request);
    }

    public RefundResponse getRefundById(int refundId) {
        return refundService.getRefundById(refundId);
    }

    public ArrayList<RefundResponse> getAllRefunds() {
        return refundService.getAllRefunds();
    }

    public ArrayList<RefundResponse> getRefundsByOccupant(int occupantId) {
        return refundService.getRefundsByOccupant(occupantId);
    }

}
