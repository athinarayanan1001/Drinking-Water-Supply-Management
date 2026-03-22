import java.sql.*;
import java.util.Scanner;

public class BillingModule {

    Connection con;
    PreparedStatement pst;
    ResultSet rs;

    int customerId;
    String name;
    int cans;
    double pricePerCan = 30.0;
    double total;

    public BillingModule() {
        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/water", "root", "root");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void generateBill() {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Customer ID: ");
            customerId = sc.nextInt();

            pst = con.prepareStatement("SELECT name FROM customer WHERE id=?");
            pst.setInt(1, customerId);
            rs = pst.executeQuery();

            if (rs.next()) {
                name = rs.getString("name");

                System.out.print("Enter number of cans: ");
                cans = sc.nextInt();

                total = cans * pricePerCan;

                System.out.println("\n------ BILL DETAILS ------");
                System.out.println("Customer ID : " + customerId);
                System.out.println("Name        : " + name);
                System.out.println("Cans        : " + cans);
                System.out.println("Price/Can   : " + pricePerCan);
                System.out.println("Total       : " + total);

                // Save bill
                pst = con.prepareStatement("INSERT INTO bill VALUES(?,?,?,?)");
                pst.setInt(1, customerId);
                pst.setString(2, name);
                pst.setInt(3, cans);
                pst.setDouble(4, total);
                pst.executeUpdate();

                System.out.println("Bill Saved Successfully!");

            } else {
                System.out.println("Customer not found!");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        BillingModule b = new BillingModule();
        b.generateBill();
    }
}