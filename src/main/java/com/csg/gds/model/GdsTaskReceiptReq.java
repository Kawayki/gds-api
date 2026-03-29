package com.csg.gds.model;

import lombok.Data;

import java.util.List;

@Data
public class GdsTaskReceiptReq {
    private Integer taskId;
    private List<String> targetKeys;
}
