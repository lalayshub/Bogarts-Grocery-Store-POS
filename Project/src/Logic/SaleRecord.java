package Logic;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class SaleRecord {//returbar
    //di pa sure do variable names sa ay jian
    public String transactionNo;
    public String cashierId;
    public LocalDate date;
    public BigDecimal totalAmountDue;
    public String receipt;

    public SaleRecord(String transactionNo, String cashierId, LocalDate date, BigDecimal totalAmountDue, String receipt) {
        this.transactionNo = transactionNo;
        this.cashierId = cashierId;
        this.date = date;
        this.totalAmountDue = totalAmountDue;
        this.receipt = receipt;
    }

    public String getTransactionNo() {
        return transactionNo;
    }

    public void setTransactionNo(String transactionNo) {
        this.transactionNo = transactionNo;
    }

    public String getCashierId() {
        return cashierId;
    }

    public void setCashier(String cashierId) {
        this.cashierId = cashierId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public BigDecimal getTotalAmountDue() {
        return totalAmountDue;
    }

    public void setTotalAmountDue(BigDecimal totalAmountDue) {
        this.totalAmountDue = totalAmountDue;
    }

    public String getReceipt() {
        return receipt;
    }

    public void setReceipt(String receipt) {
        this.receipt = receipt;
    }
//kat format para sa salesPreview
    public String formatRow() {
        return transactionNo + " | " + date.format(DateTimeFormatter.ofPattern("MM/dd/yyyy")) + " | " + cashierId + " | " + totalAmountDue;
    }

}
