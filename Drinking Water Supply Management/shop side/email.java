import java.sql.*;
import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;

public class EmailModule {

    Connection con;

    public EmailModule() {
        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/water", "root", "root");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void sendMail(int customerId) {

        try {
            PreparedStatement pst = con.prepareStatement("SELECT * FROM bill WHERE customer_id=?");
            pst.setInt(1, customerId);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                String messageText =
                        "WATER SUPPLY BILL\n\n" +
                        "Customer ID: " + rs.getInt(1) + "\n" +
                        "Name: " + rs.getString(2) + "\n" +
                        "Cans: " + rs.getInt(3) + "\n" +
                        "Total: " + rs.getDouble(4);

                final String sender = "yourmail@gmail.com";
                final String password = "app_password";

                String receiver = "receiver@gmail.com";

                Properties p = new Properties();
                p.put("mail.smtp.host", "smtp.gmail.com");
                p.put("mail.smtp.port", "587");
                p.put("mail.smtp.auth", "true");
                p.put("mail.smtp.starttls.enable", "true");

                Session session = Session.getInstance(p, new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(sender, password);
                    }
                });

                Message msg = new MimeMessage(session);
                msg.setFrom(new InternetAddress(sender));
                msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(receiver));
                msg.setSubject("Water Bill");
                msg.setText(messageText);

                Transport.send(msg);

                System.out.println("Email Sent Successfully!");

            } else {
                System.out.println("No bill found!");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {
        new EmailModule().sendMail(1);
    }
}