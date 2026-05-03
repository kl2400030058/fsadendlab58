package com.paycore.fsadendex58.web;

import com.paycore.fsadendex58.domain.TxnRecord;
import com.paycore.fsadendex58.service.TxnFlowService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/txn-api")
public class TxnGatewayController {

    private final TxnFlowService service;

    public TxnGatewayController(TxnFlowService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public TxnRecord addTxn(@RequestBody TxnRecord txn) {
        return service.registerTxn(txn);
    }

    @GetMapping("/all")
    public List<TxnRecord> getAllTxn() {
        return service.fetchAllTxn();
    }
}
