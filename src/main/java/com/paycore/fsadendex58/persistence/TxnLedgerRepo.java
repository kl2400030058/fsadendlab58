package com.paycore.fsadendex58.persistence;

import com.paycore.fsadendex58.domain.TxnRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TxnLedgerRepo extends JpaRepository<TxnRecord, Long> {
}
