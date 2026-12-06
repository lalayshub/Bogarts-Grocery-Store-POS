package Logic;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

/**
 *
 * @author Client
 */
public class ReceiptData {

    public String cashierId;
    public String transNo;
    public LocalDate date;
    public LocalTime time;
    public double subtotal;
    public double discount;
    public double totalAmountDue;
    public double rendered;
    public double change;
    public double vatAble;
    public double vatAmount;
    public ArrayList<CartItem> items;

    public ReceiptData(String cashierId, String transNo, LocalDate date, LocalTime time, double subtotal, double discount, double totalAmountDue, double rendered, double change, double vatAble, double vatAmount, ArrayList<CartItem> items) {
        this.cashierId = cashierId;
        this.transNo = transNo;
        this.date = date;
        this.time = time;
        this.subtotal = subtotal;
        this.discount = discount;
        this.totalAmountDue = totalAmountDue;
        this.rendered = rendered;
        this.change = change;
        this.vatAble = vatAble;
        this.vatAmount = vatAmount;
        this.items = new ArrayList<>(items);//
    }

}
