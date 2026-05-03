package com.paycore.fsadendex58.domain;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "txn_record")
public class TxnRecord {

    @Id
    @Column(nullable = false)
    private Long txnId;

    private String txnName;
    private LocalDate txnDate;
    private String txnStatus;

    public TxnRecord() {}

    public TxnRecord(Long txnId, String txnName, LocalDate txnDate, String txnStatus) {
        this.txnId = txnId;
        this.txnName = txnName;
        this.txnDate = txnDate;
        this.txnStatus = txnStatus;
    }

    public Long getTxnId() { return txnId; }
    public void setTxnId(Long txnId) { this.txnId = txnId; }

    public String getTxnName() { return txnName; }
    public void setTxnName(String txnName) { this.txnName = txnName; }

    public LocalDate getTxnDate() { return txnDate; }
    public void setTxnDate(LocalDate txnDate) { this.txnDate = txnDate; }

    public String getTxnStatus() { return txnStatus; }
    public void setTxnStatus(String txnStatus) { this.txnStatus = txnStatus; }
}
