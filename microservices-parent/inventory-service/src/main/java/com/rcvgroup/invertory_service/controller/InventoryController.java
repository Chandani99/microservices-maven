package com.rcvgroup.invertory_service.controller;

import com.rcvgroup.invertory_service.service.InventoryService;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/{skuCose}")
    public ResponseEntity<Boolean> isInStockHandler(@PathVariable String skuCode ){
        return new ResponseEntity<>(inventoryService.isInStock(skuCode), HttpStatusCode.valueOf(200));
    }
}
