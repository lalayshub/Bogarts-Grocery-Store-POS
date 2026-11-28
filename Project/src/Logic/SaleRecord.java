package Logic;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SaleRecord{//returbar

    public String transactionNo;
    public String cashier;
    public LocalDate date;
    public BigDecimal total;
    public String receipt;

    public SaleRecord(String transactionNo, String cashier, LocalDate date, BigDecimal total, String receipt) {
        this.transactionNo = transactionNo;
        this.cashier = cashier;
        this.date = date;
        this.total = total;
        this.receipt = receipt;
    }
    public String formatRow(){
        return transactionNo + " | " + date + " | " + cashier + " | " + total;
    }
    
    
     
}
