import java.io.FileOutputStream;
import java.sql.*;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

public class PDFModule {

    Connection con;

    public PDFModule() {
        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/water", "root", "root");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void createPDF(int customerId) {

        try {
            PreparedStatement pst = con.prepareStatement("SELECT * FROM bill WHERE customer_id=?");
            pst.setInt(1, customerId);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                Document doc = new Document();
                PdfWriter.getInstance(doc, new FileOutputStream("Bill_" + customerId + ".pdf"));

                doc.open();

                Font title = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
                Font body = new Font(Font.FontFamily.HELVETICA, 12);

                doc.add(new Paragraph("WATER SUPPLY BILL\n\n", title));

                doc.add(new Paragraph("Customer ID : " + rs.getInt(1), body));
                doc.add(new Paragraph("Name        : " + rs.getString(2), body));
                doc.add(new Paragraph("Cans        : " + rs.getInt(3), body));
                doc.add(new Paragraph("Total       : " + rs.getDouble(4), body));

                doc.add(new Paragraph("\nThank You!", body));

                doc.close();

                System.out.println("PDF Generated Successfully!");

            } else {
                System.out.println("No bill found!");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        new PDFModule().createPDF(1);
    }
}