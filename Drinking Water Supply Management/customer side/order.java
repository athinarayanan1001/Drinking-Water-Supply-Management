//order label 

JLabel ordlab = new JLabel(); 
ordlab.setOpaque(true); 
ordlab.setBackground(new Color(0,40,0,200)); 
JButton moduser=new JButton("Modify-User"); 
JButton ordcre=new JButton("New Order"); 
JButton ordsta=new JButton("Order Status"); 
JButton ordback=new JButton("Exit"); 
moduser.setFont(new Font("Arial", Font.BOLD, 20)); 
ordcre.setFont(new Font("Arial", Font.BOLD, 20)); 
ordsta.setFont(new Font("Arial", Font.BOLD, 20)); 
ordback.setFont(new Font("Arial", Font.BOLD, 20)); 
moduser.setBounds(90,190,200,35); 
ordcre.setBounds(90,250,200,35); 
ordsta.setBounds(90,310,200,35); 
ordback.setBounds(90,370,200,35); 
ordlab.add(moduser); 
ordlab.add(ordcre); 
ordlab.add(ordsta);  
ordlab.add(ordback);  
ordlab.setBounds(1, 1, 400, 650); 
ordlab.setVisible(false); 
bgimage.add(ordlab); 


//Order Creation..... 


JLabel ordnew = new JLabel();       
ordnew.setOpaque(true); 
ordnew.setBackground(new Color(0,40,0,200)); 
JLabel ordnewl=new JLabel("Place Your Order"); 
JLabel orddt=new JLabel("Order Date :"); 
JLabel eqtyl=new JLabel("Enter Quantity:"); 
JLabel cqtyl=new JLabel("Confirm Quantity:"); 
JTextField dtxt=new JTextField(); 
JTextField eqtxt=new JTextField(); 
JTextField cqtxt=new JTextField(); 
JButton ordsubmit=new JButton("Submit"); 
JButton back2=new JButton("Back"); 
ordnewl.setFont(new Font("Arial", Font.BOLD, 22)); 
orddt.setFont(new Font("Arial", Font.BOLD, 18)); 
eqtyl.setFont(new Font("Arial", Font.BOLD, 18)); 
cqtyl.setFont(new Font("Arial", Font.BOLD, 18)); 
27 
 
28 
 
 dtxt.setFont(new Font("Arial", Font.BOLD, 16)); 
        eqtxt.setFont(new Font("Arial", Font.BOLD, 16)); 
 cqtxt.setFont(new Font("Arial", Font.BOLD, 16)); 
 ordsubmit.setFont(new Font("Arial", Font.BOLD, 20)); 
back2.setFont(new Font("Arial", Font.BOLD, 20)); 
 ordsubmit.setBounds(80, 390, 100, 35); 
        back2.setBounds(200, 390, 100, 35); 
        ordnewl.setForeground(Color.WHITE); 
        orddt.setForeground(Color.WHITE); 
        eqtyl.setForeground(Color.WHITE); 
        cqtyl.setForeground(Color.WHITE); 
 ordnewl.setBounds(100,110,180,30); 
 orddt.setBounds(60,185,180,30); 
 eqtyl.setBounds(60,235,180,30); 
 cqtyl.setBounds(60,285,180,30); 
 dtxt.setBounds(230,185,100,25); 
 eqtxt.setBounds(230,235,50,25); 
 cqtxt.setBounds(230,285,50,25); 
 LocalDate dt1 = LocalDate.now(); 
 dtxt.setText(dt1.toString()); 
 dtxt.setEditable(false); 
       ordnew.add(ordnewl); 
 ordnew.add(orddt); 
 ordnew.add(eqtyl); 
ordnew.add(cqtyl); 
 ordnew.add(dtxt); 
 ordnew.add(eqtxt); 
ordnew.add(cqtxt); 
 ordnew.add(ordsubmit); 
 ordnew.add(back2); 
 ordnew.setBounds(1, 1, 400, 650); 
 ordnew.setVisible(false); 
 bgimage.add(ordnew); 
mpgbe.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){                 
                  System.exit(0); 
            } 
  }); 
  mpgb1.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
    exlab.setVisible(true);  
    bgimage.add(exlab); 
    bgimage.setBounds(1, 1, 400, 650); 
    exlab.setBounds(1, 1, 400, 650); 
    bgimage.setVisible(true);  
 
29 
 
           mpg.setVisible(false);   
 
            } 
  }); 
 mpgb2.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){  
    newlab.setVisible(true); 
    bgimage.add(newlab); 
    bgimage.setBounds(1, 1, 400, 650); 
    bgimage.setVisible(true);  
   mpg.setVisible(false);   
          txt1.setText(""); 
          txt2.setText(""); 
          txt2.setEchoChar('*'); 
          txt3.setText(""); 
          txt4.setText(""); 
          txt5.setText(""); 
          txt6.setText(""); 
          txt7.setText(""); 
          txt8.setText(""); 
            } 
  }); 
 save.addActionListener(new ActionListener() {  
            public void actionPerformed(ActionEvent e){  
                 try { 
              if (txt1.getText().trim().isEmpty() || 
txt2.getText().trim().isEmpty() || 
                 txt3.getText().trim().isEmpty() || 
txt4.getText().trim().isEmpty() || 
                 txt5.getText().trim().isEmpty() || 
txt6.getText().trim().isEmpty() || 
                 txt7.getText().trim().isEmpty() || 
txt8.getText().trim().isEmpty()) { 
    JOptionPane.showMessageDialog(null, "Please enter all the 
details"); 
                  return; 
              } 
              String uname = txt1.getText(); 
              if (!uname.matches("[a-zA-Z\\s]+")) { 
                  JOptionPane.showMessageDialog(null, "Invalid User 
Name"); 
                  return; 
              } 
              String pword = txt2.getText(); 
              String cname = txt3.getText(); 
 
30 
 
              if (!cname.matches("[a-zA-Z\\s]+")) { 
                  JOptionPane.showMessageDialog(null, "Invalid 
name"); 
                  return; 
              } 
              String cadd = txt4.getText(); 
              String ccity = txt5.getText(); 
              if (!ccity.matches("[a-zA-Z\\s]+")) { 
                  JOptionPane.showMessageDialog(null, "Invalid City 
name"); 
                  return; 
              } 
              String cpincode = txt6.getText(); 
              if (!cpincode.matches("\\d{6}")) { 
                  JOptionPane.showMessageDialog(null, "Invalid Pincode"); 
                  return; 
              } 
 
              String cmobile = txt7.getText(); 
              if (!cmobile.matches("\\d{10}")) { 
                  JOptionPane.showMessageDialog(null, "Invalid Mobile 
no"); 
                  return; 
              } 
              String cemail = txt8.getText(); 
              if (!cemail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) 
{ 
                  JOptionPane.showMessageDialog(null, "Invalid Email id"); 
                  return; 
              } 
              String DB_URL = "jdbc:mysql://localhost:3306/Athi"; 
              String USER = "root"; 
              String PASS = "Athi1001@"; 
              Connection con = DriverManager.getConnection(DB_URL, 
USER, PASS); 
              // Check if username already exists 
              String queryCheck = "SELECT COUNT(*) FROM 
customers WHERE username = ?"; 
              PreparedStatement checkStmt = 
con.prepareStatement(queryCheck); 
              checkStmt.setString(1, uname); 
              ResultSet rsCheck = checkStmt.executeQuery(); 
              if (rsCheck.next() && rsCheck.getInt(1) != 0) { 
                  JOptionPane.showMessageDialog(null, "Username already 
exists"); 
 
31 
 
                  con.close(); 
                  return; 
              } 
 
              String queryID = "SELECT MAX(id) FROM customers"; 
              Statement st = con.createStatement(); 
              ResultSet rs = st.executeQuery(queryID); 
              int id = 1; 
              if (rs.next()) { 
                  id = rs.getInt(1) + 1; 
              } 
        String queryInsert = "INSERT INTO customers VALUES 
(?, ?, ?, ?, ?, ?, ?, ?, ?)"; 
              PreparedStatement pst = 
con.prepareStatement(queryInsert); 
              pst.setInt(1, id); 
              pst.setString(2, uname); 
              pst.setString(3, pword); 
              pst.setString(4, cname); 
              pst.setString(5, cadd); 
              pst.setString(6, ccity); 
              pst.setString(7, cpincode); 
              pst.setString(8, cmobile); 
             pst.setString(9, cemail); 
              int rows = pst.executeUpdate(); 
              if (rows == 1) { 
                  JOptionPane.showMessageDialog(null, "Profile Saved 
Successfully!"); 
                  bgimage.setBounds(1, 1, 400, 650); 
                  bgimage.add(mpg); 
                  mpg.setVisible(true); 
                  bgimage.setVisible(true); 
                  newlab.setVisible(false); 
              }  
   else  
   { 
                  JOptionPane.showMessageDialog(null, "Not Inserted!"); 
              } 
   con.close(); 
         }  
  catch (Exception e1)  
  { 
              e1.printStackTrace(); 
         } 
            } 
 
32 
 
  }); 
 back.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
    bgimage.setBounds(1, 1, 400, 650); 
    bgimage.add(mpg);  
    mpg.setVisible(true); 
    bgimage.setVisible(true);                
           newlab.setVisible(false);   
 
            } 
  }); 
 back1.addActionListener(new ActionListener() { 
           
            public void actionPerformed(ActionEvent e){ 
    bgimage.setBounds(1, 1, 400, 650); 
    bgimage.add(mpg);  
    mpg.setVisible(true); 
    bgimage.setVisible(true);                
          exlab.setVisible(false);   
 
            } 
  });     
        login.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
                 try{ 
     if (unametxt.getText().trim().isEmpty() && 
pwdtxt.getText().trim().isEmpty()) { 
                  JOptionPane.showMessageDialog(null, "Enter Username 
and password"); 
                  return; 
                } 
                if (!unametxt.getText().trim().isEmpty() && 
pwdtxt.getText().trim().isEmpty()) { 
                  JOptionPane.showMessageDialog(null, "Enter password"); 
                  return; 
                } 
                if (unametxt.getText().trim().isEmpty() && 
!pwdtxt.getText().trim().isEmpty()) { 
                  JOptionPane.showMessageDialog(null, "Enter username"); 
                  return; 
                } 
     String url1 = "jdbc:mysql://localhost:3306/Athi"; 
                String uname1 = "root"; 
                String passwd2 = "Athi1001@"; 
                //String passwd = txt2.getText(); 
 
33 
 
               String id = "'" + unametxt.getText() + "'"; 
                String query1 = "select count(*) from customers where 
username=" + id; 
                Connection con3 = DriverManager.getConnection(url1, uname1, 
passwd2); 
                Statement st2 = con3.createStatement(); 
                ResultSet rs3 = st2.executeQuery(query1); 
                if (rs3.next() && rs3.getInt(1) == 0) { 
                  JOptionPane.showMessageDialog(null,"Invalid User 
Name"); 
                  return; 
                } 
                   String url="jdbc:mysql://localhost:3306/Athi"; 
                   String uname="root"; 
                   String passwd="Athi1001@"; 
                   String name1 = unametxt.getText(); 
                   String passwd1 = pwdtxt.getText(); 
     String temp="'"+name1+"'"; 
     Connection con2=DriverManager.getConnection(url,uname,passwd); 
     String query="select passwd from customers where username="+temp; 
     String query2="select id from customers where username="+temp; 
            Statement pst2=con2.createStatement(); 
            Statement pst3=con2.createStatement(); 
                   //CallableStatement cst=con2.prepareCall("{call Getname(?)}"); 
                   //cst.setString(1,name1); 
                   ResultSet rs1=pst2.executeQuery(query); 
                   ResultSet rs2=pst3.executeQuery(query2); 
                   rs1.next(); 
                   rs2.next(); 
                   String password1=rs1.getString(1); 
                   String id1=rs2.getString(1);   
     if (passwd1.equals(null)) 
   { 
    unametxt.setText(""); 
    pwdtxt.setText(""); 
    JOptionPane.showMessageDialog(null,"Invalid username or 
password"); 
   } 
   else 
   { 
   } 
                   if(password1.equals(passwd1)) 
                      {  
                       System.out.println("Login sucessful"); 
         ordlab.setVisible(true); 
bgimage.add(ordlab); 
bgimage.setBounds(1, 1, 400, 650); 
ordlab.setBounds(1, 1, 400, 650); 
bgimage.setVisible(true); 
exlab.setVisible(false); 
} 
else 
{ 
JOptionPane.showMessageDialog(null,"Invalid username or password"); 
unametxt.setText(""); 
pwdtxt.setText(""); 
} 
JLabel cul = new JLabel("Customer ID :"+id1); 
cul.setFont(new Font("Arial", Font.BOLD, 18)); 
cul.setForeground(Color.WHITE); 
cul.setBounds(1, 30, 380, 30); 
ordlab.add(cul); 
} 
catch(Exception ex) 
{ 
System.out.println(ex); 
} 
String un = unametxt.getText(); 
JLabel lul = new JLabel("Welcome Mr/Ms."+un); 
lul.setFont(new Font("Arial", Font.BOLD, 18)); 
lul.setForeground(Color.WHITE); 
lul.setBounds(1, 1, 380, 30); 
//ordlab.add(lul); 
} 
}); 
moduser.addActionListener(new ActionListener() { 
public void actionPerformed(ActionEvent e){ 
modlab.setVisible(true); 
bgimage.add(modlab); 
bgimage.setBounds(1, 1, 400, 650); 
modlab.setBounds(1, 1, 400, 650); 
bgimage.setVisible(true); 
ordlab.setVisible(false); 
try 
{ 
String url="jdbc:mysql://localhost:3306/Aravind"; 
String uname="root"; 
34 
 
35 
 
String passwd="Athi1001@"; 
String name5 = unametxt.getText(); 
String temp5="'"+name5+"'"; 
     Connection con12=DriverManager.getConnection(url,uname,passwd); 
     String query="select * from customers where username="+temp5; 
            Statement psmt2=con12.createStatement(); 
                   ResultSet rs11=psmt2.executeQuery(query); 
                   rs11.next(); 
 
  String susername=rs11.getString(2); 
  String spasswd=rs11.getString(3); 
  String sname=rs11.getString(4); 
  String saddress=rs11.getString(5); 
  String scity=rs11.getString(6); 
  String spincode=rs11.getString(7); 
  String smobileno=rs11.getString(8); 
  String smailid=rs11.getString(9); 
 
         mtxt1.setText(susername); 
  mtxt1.setEditable(false); 
         mtxt2.setText(spasswd); 
  mtxt2.setEchoChar('*'); 
         mtxt3.setText(sname); 
         mtxt4.setText(saddress); 
         mtxt5.setText(scity); 
         mtxt6.setText(spincode); 
         mtxt7.setText(smobileno); 
         mtxt8.setText(smailid); 
             } 
             catch(Exception e1) 
             {  
  //cnn4.rollback(); 
                System.out.println(e1);     
             } 
            } 
  }); 
 mback.addActionListener(new ActionListener() { 
           
            public void actionPerformed(ActionEvent e){ 
    bgimage.setBounds(1, 1, 400, 650); 
    bgimage.add(ordlab);  
    ordlab.setVisible(true); 
    bgimage.setVisible(true);                
                  modlab.setVisible(false);   
 
 
36 
 
            } 
  }); 
 
        mupdate.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
  try 
             { 
      final String DB_URL = "jdbc:mysql://localhost:3306/Athi"; 
             final String USER="root"; 
             final String PASS="Athi1001@"; 
 
             Connection cnn4 = null; 
         final String uuser=mtxt1.getText(); 
         final String upwd=mtxt2.getText(); 
         final String ucname=mtxt3.getText(); 
         final String uaddress=mtxt4.getText(); 
         final String ucity=mtxt5.getText(); 
         final String upincode=mtxt6.getText(); 
         final String umobileno=mtxt7.getText(); 
         final String umailid=mtxt8.getText(); 
 
             cnn4 = DriverManager.getConnection(DB_URL,USER,PASS); 
 
             PreparedStatement smt1 = cnn4.prepareStatement("update 
customers"+" set passwd=?,name= ?, address=?, city=?, pincode=?, 
mobileno=?, mailid=?"+"where username=?"); 
 
             smt1.setString(1,upwd); 
             smt1.setString(2,ucname); 
             smt1.setString(3,uaddress); 
             smt1.setString(4,ucity); 
             smt1.setString(5,upincode); 
             smt1.setString(6,umobileno); 
      smt1.setString(7,umailid); 
      smt1.setString(8,uuser); 
 
             smt1.executeUpdate(); 
             JOptionPane.showMessageDialog(null,"Updated Successfully!"); 
} 
             catch(Exception e11) 
             {  
                System.out.println(e11);     
             } 
            } 
         
 
37 
 
        }); 
 
 ordback.addActionListener(new ActionListener() { 
           
            public void actionPerformed(ActionEvent e){ 
  
                  System.exit(0); 
 
            } 
  }); 
 
 ordcre.addActionListener(new ActionListener() { 
           
            public void actionPerformed(ActionEvent e){ 
 
  try{ 
                   String url="jdbc:mysql://localhost:3306/Athi"; 
                   String uname="root"; 
                   String passwd="Athi1001@"; 
                   String name1 = unametxt.getText(); 
                   String passwd1 = pwdtxt.getText(); 
     String temp1="'"+name1+"'"; 
     Connection con2=DriverManager.getConnection(url,uname,passwd); 
     String query3="select id from customers where username="+temp1; 
            Statement pst3=con2.createStatement(); 
                   ResultSet rs3=pst3.executeQuery(query3); 
                   rs3.next(); 
                   String id1=rs3.getString(1);   
             JLabel cul1 = new JLabel("Customer ID :"+id1); 
         cul1.setFont(new Font("Arial", Font.BOLD, 18)); 
         //cul1.setBackground(new Color(0,20,0)); 
         cul1.setForeground(Color.WHITE); 
         cul1.setBounds(1, 30, 380, 30); 
                ordnew.add(cul1); 
                   }  
                   catch(Exception ex) 
                   { 
                      System.out.println(ex); 
                   }  
  String un = unametxt.getText(); 
             JLabel lul1 = new JLabel("Welcome Mr/Ms."+un); 
         lul1.setFont(new Font("Arial", Font.BOLD, 18)); 
         //lul1.setBackground(new Color(0,20,0)); 
         lul1.setForeground(Color.WHITE); 
         lul1.setBounds(1, 1, 380, 30);  
 
38 
 
             ordnew.add(lul1); 
    bgimage.setBounds(1, 1, 400, 650); 
    bgimage.add(ordnew);                
    ordnew.setBounds(1, 1, 400, 650); 
    bgimage.setVisible(true); 
    ordnew.setVisible(true);  
                  ordlab.setVisible(false); 
    cfrm.add(bgimage);  
    eqtxt.setText(""); 
    cqtxt.setText("");      
 
            } 
  }); 
 
 ordsubmit.addActionListener(new ActionListener() { 
           
            public void actionPerformed(ActionEvent e){ 
       String s1 = eqtxt.getText(); 
        String s2 = cqtxt.getText(); 
  if (!s1.equals(s2)) 
     {  
                      JOptionPane.showMessageDialog(null,"Confirm Quantity not 
Matched"); 
     } 
  else 
    { 
  try{ 
          String eqty1=eqtxt.getText(); 
                   String url2="jdbc:mysql://localhost:3306/Athi"; 
                   String uname2="root"; 
                   String passwd2="Athi1001@"; 
     Connection cn7 = null; 
                   String name1 = unametxt.getText(); 
     String temp2="'"+name1+"'"; 
     String q1="select id,name,address,city,pincode,mobileno,mailid from 
customers where username="+temp2; 
     cn7=DriverManager.getConnection(url2,uname2,passwd2); 
            Statement st1=cn7.createStatement(); 
                   ResultSet rs6=st1.executeQuery(q1); 
                   rs6.next(); 
                   String id2=rs6.getString(1); 
     String oname=rs6.getString(2); 
                   String oaddress=rs6.getString(3); 
                   String ocity=rs6.getString(4); 
                   String opincode=rs6.getString(5); 
 
39 
 
                   String omobileno=rs6.getString(6); 
                   String omailid=rs6.getString(7); 
 
     String oorderdate=dtxt.getText(); 
     //Integer oorderqty=eqtxt.getText(); 
   
        String DB_URL = "jdbc:mysql://localhost:3306/Athi"; 
        String USER="root"; 
        String PASS="Athi1001@"; 
        Connection conn9 = null; 
               conn9 = 
DriverManager.getConnection(DB_URL,USER,PASS); 
               String q2="select max(orderno) from orders"; 
               Statement st9=conn9.createStatement(); 
               ResultSet rs9=st9.executeQuery(q2); 
               rs9.next(); 
               int orderno1=rs9.getInt(1); 
               orderno1=orderno1+1; 
              String q3="insert into orders values(?,?,?,?,?,?,?,?,?,?)"; 
               PreparedStatement pst9=conn9.prepareStatement(q3); 
               pst9.setString(1,id2); 
               pst9.setString(2,oname); 
               pst9.setString(3,oaddress); 
              pst9.setString(4,ocity); 
               pst9.setString(5,opincode); 
               pst9.setString(6,omobileno); 
               pst9.setString(7,omailid); 
               pst9.setInt(8,orderno1); 
               pst9.setString(9,oorderdate); 
   int oorderqty=Integer.parseInt(eqtxt.getText()); 
               pst9.setInt(10,oorderqty); 
 
               int rows=pst9.executeUpdate(); 
               if(rows==1) 
                { 
                     JOptionPane.showMessageDialog(null,"Order Placed 
Successfully!"); 
       bgimage.setBounds(1, 1, 400, 650); 
       bgimage.add(ordlab);  
       ordlab.setVisible(true); 
       bgimage.setVisible(true);                
                     ordnew.setVisible(false);   
                } 
                else 
                { 
 
40 
 
                    JOptionPane.showMessageDialog(null,"Not Inserted!"); 
                } 
 
   } 
     
               catch(Exception ep) 
                  {  
                  System.out.println(ep);     
                  } 
    } 
  } 
 
  }); 
 
 back2.addActionListener(new ActionListener() { 
           
            public void actionPerformed(ActionEvent e){ 
    bgimage.setBounds(1, 1, 400, 650); 
    bgimage.add(ordlab);  
    ordlab.setVisible(true); 
    bgimage.setVisible(true);                
                  ordnew.setVisible(false);   
 
            } 
  });