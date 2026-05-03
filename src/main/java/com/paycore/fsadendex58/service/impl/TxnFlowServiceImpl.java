package com.paycore.fsadendex58.service.impl;

import com.paycore.fsadendex58.domain.TxnRecord;
import com.paycore.fsadendex58.persistence.TxnLedgerRepo;
import com.paycore.fsadendex58.service.TxnFlowService;
import com.paycore.fsadendex58.exception.InvalidTxnException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TxnFlowServiceImpl implements TxnFlowService {

    private final TxnLedgerRepo repo;

    public TxnFlowServiceImpl(TxnLedgerRepo repo) {
        this.repo = repo;
    }

    @Override
    public TxnRecord registerTxn(TxnRecord txn) {
        if (txn.getTxnId() == null) {
            throw new InvalidTxnException("Txn ID cannot be null");
        }
        return repo.save(txn);
    }

    @Override
    public List<TxnRecord> fetchAllTxn() {
        return repo.findAll();
    }
}
