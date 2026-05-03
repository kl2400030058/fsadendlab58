package com.paycore.fsadendex58.service;

import com.paycore.fsadendex58.domain.TxnRecord;
import java.util.List;

public interface TxnFlowService {
    TxnRecord registerTxn(TxnRecord txn);
    List<TxnRecord> fetchAllTxn();
}
