package Logic;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class SaleRecord{//returbar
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

//kat format para sa salesPreview
    public String formatRow() {
        return transactionNo + " | " + date.format(DateTimeFormatter.ofPattern("MM/dd/yyyy")) + " | " + cashierId + " | " + totalAmountDue;
    }

}
