package Logic;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileHandler {

    public void initialAmount(double amount) {
        try {
            FileWriter writer = new FileWriter("data/initial amount.txt");
            writer.write(String.valueOf(amount));
            writer.close();

        } catch (IOException e) {
            System.out.println("Error.");
        }
    }

    public double loadInitialAmount() {
        try {
            File file = new File("data/initial amount.txt");

            if (!file.exists()) {
                return 0.0;
            }
            Scanner sc = new Scanner(file);
            double amount = sc.nextDouble();
            sc.close();
            return amount;
        } catch (IOException e) {
            System.out.println("Error loading initial amount.");
            return 0.0;
        }

    }
    public void updateInitialAmount(double amount){
        initialAmount(loadInitialAmount() + amount);
    }

    public void createCredentials() {
        try {
            FileWriter writer = new FileWriter("data/log in credentials.txt");
            writer.write("Cashier, 12765349\n");
            writer.write("Admin, 14367890");
            writer.close();
        } catch (IOException e) {
            System.out.println("Error creating credentials.");
        }
    }

    public boolean checkCredentials(String logIn, String password) {
        try {
            File file = new File("data/log in credentials.txt");
            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] credentials = line.split(", ");

                if (credentials.length == 2 && logIn.equals(credentials[0]) && password.equals(credentials[1])) {
                    sc.close();
                    return true;
                }
            }
            sc.close();
        } catch (IOException e) {
            System.out.println("Error!");
        }
        return false;
    }

    public static String generateTransactionNumber() {
        File file = new File("data/transaction_number.txt");
        int counter = 0;//daya ro ga-serve nga "transaction number"

        try {
            file.getParentFile().mkdirs();

            if (file.exists()) {
                Scanner sc = new Scanner(file);//opens the file
                counter = sc.nextInt();//daya dayon do ga-read if may sueod(number) do file
                sc.close();
            }
            counter++;
            FileWriter writer = new FileWriter(file);
            writer.write(String.valueOf(counter));
            writer.close();
            return String.format("%07d", counter);//

        } catch (IOException e) {
            return null;
        }

    }

    public boolean saveSale(SaleRecord record) {

        try {
            File folder = new File("data");
            folder.mkdirs();

            FileWriter receiptWriter = new FileWriter("data/" + record.transactionNo + ".txt");//separate receipt text file named after the transno   

            receiptWriter.write(record.receipt);//writes the receipt inside it
            receiptWriter.close();

            FileWriter writer = new FileWriter("data/sales_history.txt", true);

            writer.write(record.formatRow() + "\n");//adds the formatted trans record
            writer.close();
            return true;//both are saved successfully

        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}
