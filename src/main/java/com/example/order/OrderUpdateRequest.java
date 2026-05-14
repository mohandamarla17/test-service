package com.example.order;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;
import java.time.OffsetDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderUpdateRequest {
    private String orderId;
    private String orgId;
    private String action;
    private String orderType;
    private String flowName;
    private OffsetDateTime submittedTimestamp;
    private double orderSubTotal;
    private List<FsItem> fsItems;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
class FsItem {
    private String substitutionFromSkuId;
    private String substitutionFromSkuLineId;
    private String skuId;
    private int qty;
    private String displayName;
    private String weight;
    private String size;
    private String measure;
    private String fsaEligible;
    private boolean hazmatInd;
    private String taxCode;
    private String deliveryMethod;
    private String salePrice;
    private String upc;
    private boolean feminineTaxEligible;
    private String shipNode;
    private String snapEligibleIndicator;
}
