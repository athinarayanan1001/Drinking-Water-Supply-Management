//Supplier Master Alteration Menu settings... 
        JLabel masp = new JLabel(); 
        masp.setOpaque(true); 
        masp.setBackground(new Color(10,10,100,100)); 
        Label masptl; 
        JLabel masidl,masnl,masal1,masal2,masal3,masal4,masal5; 
        TextField masidt,masnt,masat1,masat2,masat3,masat4,masat5; 
        Button masgb,masub,maseb; 
        masptl = new Label("  Master Alteration - Suppliers"); 
        masidl = new JLabel("Enter ID Number :"); 
        masnl = new JLabel("Supplier Name :"); 
        masal1 = new JLabel("Door/Flat No.:"); 
        masal2 = new JLabel("Area,Street Name:"); 
        masal3 = new JLabel("City Name:"); 
        masal4 = new JLabel("PIN Code:"); 
        masal5 = new JLabel("Contact Nos.:"); 
        masptl.setFont(new Font("Arial", Font.BOLD, 18)); 
        masptl.setBackground(new Color(10,10,10)); 
        masptl.setForeground(Color.WHITE); 
        masidl.setForeground(Color.WHITE); 
        masnl.setForeground(Color.WHITE); 
        masal1.setForeground(Color.WHITE); 
        masal2.setForeground(Color.WHITE); 
        masal3.setForeground(Color.WHITE); 
        masal4.setForeground(Color.WHITE); 
        masal5.setForeground(Color.WHITE); 
        masidl.setFont(new Font("Arial", Font.BOLD, 18)); 
        masnl.setFont(new Font("Arial", Font.BOLD, 18)); 
        masal1.setFont(new Font("Arial", Font.BOLD, 18)); 
        masal2.setFont(new Font("Arial", Font.BOLD, 18)); 
        masal3.setFont(new Font("Arial", Font.BOLD, 18)); 
        masal4.setFont(new Font("Arial", Font.BOLD, 18)); 
        masal5.setFont(new Font("Arial", Font.BOLD, 18)); 
        masptl.setBounds(30, 30, 490, 40); 
        masidl.setBounds(30, 90, 170, 50); 
        masnl.setBounds(30, 140, 170, 50); 
        masal1.setBounds(30, 190, 170, 50); 
        masal2.setBounds(30, 240, 170, 50); 
        masal3.setBounds(30, 290, 170, 50); 
        masal4.setBounds(30, 340, 170, 50); 
        masal5.setBounds(30, 390, 170, 50); 
        masidt = new TextField(); 
 
        masnt = new TextField(); 
        masat1 = new TextField(); 
        masat2 = new TextField(); 
        masat3 = new TextField(); 
        masat4 = new TextField(); 
        masat5 = new TextField(); 
        masidt.setFont(new Font("Arial", Font.BOLD, 14)); 
        masnt.setFont(new Font("Arial", Font.BOLD, 14)); 
        masat1.setFont(new Font("Arial", Font.BOLD, 14)); 
        masat2.setFont(new Font("Arial", Font.BOLD, 14)); 
        masat3.setFont(new Font("Arial", Font.BOLD, 14)); 
        masat4.setFont(new Font("Arial", Font.BOLD, 14)); 
        masat5.setFont(new Font("Arial", Font.BOLD, 14)); 
        masidt.setBounds(210, 100, 110, 35); 
        masnt.setBounds(210, 150, 330, 35); 
        masat1.setBounds(210, 200, 330, 35); 
        masat2.setBounds(210, 250, 330, 35); 
        masat3.setBounds(210, 300, 330, 35); 
        masat4.setBounds(210, 350, 330, 35); 
        masat5.setBounds(210, 400, 330, 35); 
        masgb = new Button("<--Get details"); 
        masub = new Button("Update"); 
        maseb = new Button("Back"); 
        masgb.setFont(new Font("Arial", Font.BOLD, 18)); 
        masub.setFont(new Font("Arial", Font.BOLD, 18)); 
        maseb.setFont(new Font("Arial", Font.BOLD, 18)); 
        masgb.setBounds(325, 102, 130, 35); 
        masub.setBounds(150, 520, 100, 50); 
        maseb.setBounds(300, 520, 100, 50); 
        masp.add(masptl); 
        masp.add(masidl); 
        masp.add(masnl); 
        masp.add(masal1); 
        masp.add(masal2); 
        masp.add(masal2); 
        masp.add(masal3); 
        masp.add(masal4); 
        masp.add(masal5); 
        masp.add(masgb); 
        masp.add(masub); 
        masp.add(maseb); 
        masp.add(masidt); 
        masp.add(masnt); 
        masp.add(masat1); 
        masp.add(masat2); 
        masp.add(masat3); 
        masp.add(masat4); 
        masp.add(masat5); 
 masgb.addActionListener(new ActionListener() {          
 
            public void actionPerformed(ActionEvent e){ 
     try 
       {  
  //int id=1; 
  String id = masidt.getText(); 
       String DB_URL = "jdbc:mysql://localhost:3306/Aravind"; 
       String USER="root"; 
       String PASS="Aravind2005@"; 
       Connection conn = null; 
       String query="SELECT * FROM SUPPLIER WHERE ID="+id; 
       conn = DriverManager.getConnection(DB_URL,USER,PASS); 
  Statement st=conn.createStatement(); 
  ResultSet rs=st.executeQuery(query); 
  rs.next(); 
  String sname=rs.getString(2); 
  String doorno=rs.getString(3); 
  String a_name=rs.getString(4); 
  String c_name=rs.getString(5); 
  String pincode=rs.getString(6); 
  String conno=rs.getString(7); 
        masnt.setText(sname); 
        masat1.setText(doorno); 
        masat2.setText(a_name); 
        masat3.setText(c_name); 
        masat4.setText(pincode); 
        masat5.setText(conno); 
        } 
     catch(Exception ep) 
       { 
  System.out.println("Exception occured while fetching supplier details"); 
       } 
              
             } 
    }); 
        masp.setVisible(false); 
        bgl.add(masp); 
        masub.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
             final String DB_URL = "jdbc:mysql://localhost:3306/Aravind"; 
             final String USER="root"; 
             final String PASS="Aravind2005@"; 
             Connection conn4 = null; 
             try 
             { 
  final int u_id=Integer.parseInt(masidt.getText()); 
        final String u_sname=masnt.getText(); 
        final String u_doorno=masat1.getText(); 
        final String u_a_name=masat2.getText(); 
        final String u_c_name=masat3.getText(); 
final String u_pincode=masat4.getText(); 
final String u_conno=masat5.getText(); 
conn4 = DriverManager.getConnection(DB_URL,USER,PASS); 
PreparedStatement stmt1 = conn4.prepareStatement("update supplier"+" set 
sname=?,doorno= ?, a_name=?, c_name=?, pincode=?, contno=?"+"where id=?"); 
stmt1.setString(1,u_sname); 
stmt1.setString(2,u_doorno); 
stmt1.setString(3,u_a_name); 
stmt1.setString(4,u_c_name); 
stmt1.setString(5,u_pincode); 
stmt1.setString(6,u_conno); 
stmt1.setInt(7,u_id); 
stmt1.executeUpdate(); 
JOptionPane.showMessageDialog(null,"Updated Successfully!"); 
} 
catch(Exception e1) 
{  
System.out.println(e1);     
} 
} 
}); 
// Can Receipts Entry Menu settings... 
JLabel mfcrp = new JLabel(); 
mfcrp.setOpaque(true); 
mfcrp.setBackground(new Color(10,10,100,100)); 
Label mfcrtl; 
JLabel 
mfcrsl,mfcrsidl,mfcrnl,mfcrdtl,mfcrql,mfcrql1,mfcrsal1,mfcrsal2,mfcrsal3,mfcrsal4,mf
crsal5,mfctl; 
TextField mfcrsidt,mfcrst,mfcrnt,mfcrdtt,mfcrqt; 
Button mfcrgb,mfcrsb,mfcreb; 
TextField mfcrsat1a,mfcrsat2a,mfcrsat3a,mfcrsat4a,mfcrsal5a; 
mfcrtl = new Label("Entry - Can Receipts from Suppliers"); 
mfcrnl = new JLabel("Can Receipt No. :"); 
mfcrdtl = new JLabel("Receipt Date :"); 
mfcrsidl = new JLabel("Supplier ID No. :"); 
mfcrsl = new JLabel("Supplier Name :"); 
mfcrsal1 = new JLabel("Door/Flat No.:"); 
mfcrsal2 = new JLabel("Area,Street Name:"); 
mfcrsal3 = new JLabel("City Name:"); 
mfcrsal4 = new JLabel("PIN Code:"); 
mfcrsal5 = new JLabel("Contact Nos.:"); 
mfcrql = new JLabel("Received Quantity:"); 
mfcrql1 = new JLabel("Nos."); 
mfctl = new JLabel("Can Type :"); 
mfcrtl.setFont(new Font("Arial", Font.BOLD, 18)); 
mfcrtl.setBackground(new Color(10,10,10)); 
mfcrsidl.setForeground(Color.WHITE); 
mfcrtl.setForeground(Color.WHITE); 
        mfcrsl.setForeground(Color.WHITE); 
        mfcrsal1.setForeground(Color.WHITE); 
        mfcrsal2.setForeground(Color.WHITE); 
        mfcrsal3.setForeground(Color.WHITE); 
        mfcrsal4.setForeground(Color.WHITE); 
        mfcrsal5.setForeground(Color.WHITE); 
        mfcrnl.setForeground(Color.WHITE); 
        mfcrdtl.setForeground(Color.WHITE); 
        mfcrql.setForeground(Color.WHITE); 
        mfcrql1.setForeground(Color.WHITE); 
        mfctl.setForeground(Color.WHITE); 
        mfcrsidl.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcrsl.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcrsal1.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcrsal2.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcrsal3.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcrsal4.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcrsal5.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcrnl.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcrdtl.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcrql.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcrql1.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfctl.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcrtl.setBounds(50, 20, 490, 40); 
        mfcrsidl.setBounds(50, 155, 170, 50); 
        mfcrsl.setBounds(50, 195, 170, 50); 
        mfcrsal1.setBounds(50, 235, 170, 50); 
        mfcrsal2.setBounds(50, 275, 170, 50); 
        mfcrsal3.setBounds(50, 315, 170, 50); 
        mfcrsal4.setBounds(50, 355, 170, 50); 
        mfcrsal5.setBounds(50, 395, 170, 50); 
        mfcrnl.setBounds(50, 80, 170, 50); 
        mfcrdtl.setBounds(50, 120, 170, 50); 
        mfcrql.setBounds(50, 435, 180, 50); 
        mfcrql1.setBounds(355, 435, 40, 50); 
        mfctl.setBounds(50, 470, 180, 50); 
     mfcrnt = new TextField(); 
     mfcrdtt = new TextField(); 
        mfcrsidt = new TextField(); 
        mfcrst = new TextField(); 
 LocalDate d1 = LocalDate.now(); 
        mfcrdtt.setText(d1.toString()); 
 mfcrqt = new TextField(); 
 Choice mfctt = new Choice(); 
 mfctt.add("Filled Can"); 
 mfctt.add("Empty Can"); 
    mfcrsidt.setFont(new Font("Arial", Font.BOLD, 18)); 
    mfcrst.setFont(new Font("Arial", Font.BOLD, 18)); 
 mfcrnt.setFont(new Font("Arial", Font.BOLD, 18)); 
 
 mfcrdtt.setFont(new Font("Arial", Font.BOLD, 18)); 
 mfcrqt.setFont(new Font("Arial", Font.BOLD, 18)); 
 mfctt.setFont(new Font("Arial", Font.BOLD, 18)); 
 mfcrnt.setBounds(230, 80, 180, 35); 
 mfcrdtt.setBounds(230, 120, 180, 35); 
    mfcrsidt.setBounds(230, 160, 100, 35); 
    mfcrst.setBounds(230, 200, 330, 35); 
 mfcrqt.setBounds(230, 445, 120, 35); 
 mfctt.setBounds(230, 485, 150, 60); 
    mfcrgb = new Button("<--Get details"); 
    mfcrsb = new Button("Save"); 
    mfcreb = new Button("Back"); 
    mfcrgb.setFont(new Font("Arial", Font.BOLD, 18)); 
    mfcrsb.setFont(new Font("Arial", Font.BOLD, 18)); 
    mfcreb.setFont(new Font("Arial", Font.BOLD, 18)); 
    mfcrgb.setBounds(340, 160, 120, 38); 
    mffcrsb.setBounds(150, 560, 100, 50); 
    mfcreb.setBounds(300, 560, 100, 50); 
    mfcrsat1a = new TextField(); 
    mfcrsat2a = new TextField(); 
    mfcrsat3a = new TextField(); 
    mfcrsat4a = new TextField(); 
    mfcrsal5a = new TextField(); 
 mfcrsat1a.setFont(new Font("Arial", Font.BOLD, 16)); 
 mfcrsat2a.setFont(new Font("Arial", Font.BOLD, 16)); 
 mfcrsat3a.setFont(new Font("Arial", Font.BOLD, 16)); 
 mfcrsat4a.setFont(new Font("Arial", Font.BOLD, 16)); 
 mfcrsal5a.setFont(new Font("Arial", Font.BOLD, 16)); 
    mfcrsat1a.setBounds(230, 245, 300, 35); 
    mfcrsat2a.setBounds(230, 285, 300, 35); 
    mfcrsat3a.setBounds(230, 325, 300, 35); 
    mfcrsat4a.setBounds(230, 365, 300, 35); 
    mfcrsal5a.setBounds(230, 405, 300, 35); 
    mfcrp.add(mfcrsat1a); 
    mfcrp.add(mfcrsat2a); 
    mfcrp.add(mfcrsat3a); 
    mfcrp.add(mfcrsat4a); 
    mfcrp.add(mfcrsal5a); 
    mfcrp.add(mfcrtl); 
    mfcrp.add(mfcrsidl); 
    mfcrp.add(mfcrsl); 
    mfcrp.add(mfcrsal1); 
    mfcrp.add(mfcrsal2); 
    mfcrp.add(mfcrsal3); 
    mfcrp.add(mfcrsal4); 
    mfcrp.add(mfcrsal5); 
    mfcrp.add(mfcrdtl); 
    mfcrp.add(mfcrql); 
    mfcrp.add(mfcrql1);
 
    mfcrp.add(mfctl); 
    mfcrp.add(mfcrsidt); 
    mfcrp.add(mfcrst); 
    mfcrp.add(mfcrdtt); 
    mfcrp.add(mfcrqt); 
    mfcrp.add(mfctt); 
    mfcrp.add(mfcrgb); 
    mfcrp.add(mfcrsb); 
    mfcrp.add(mfcreb); 
    mfcrp.setVisible(false); 
    bgl.add(mfcrp); 
 mfcrgb.addActionListener(new ActionListener() {           
            public void actionPerformed(ActionEvent e){ 
     try 
       {  
  String id = mfcrsidt.getText(); 
        String DB_URL = "jdbc:mysql://localhost:3306/Aravind"; 
        String USER="root"; 
        String PASS="Aravind2005@"; 
        Connection conn = null; 
        String query="SELECT * FROM SUPPLIER WHERE ID="+id; 
        conn = DriverManager.getConnection(DB_URL,USER,PASS); 
  Statement st=conn.createStatement(); 
  ResultSet rs=st.executeQuery(query); 
  rs.next(); 
  String sname=rs.getString(2); 
  String doorno=rs.getString(3); 
  String a_name=rs.getString(4); 
  String c_name=rs.getString(5); 
  String pincode=rs.getString(6); 
  String conno=rs.getString(7); 
        mfcrst.setText(sname); 
        mfcrsat1a.setText(doorno); 
        mfcrsat2a.setText(a_name); 
        mfcrsat3a.setText(c_name); 
        mfcrsat4a.setText(pincode); 
        mfcrsal5a.setText(conno); 
        } 
     catch(Exception en) 
       { 
  System.out.println("Exception occured while fetching supplier details"); 
       } 
              
             } 
    }); 
 
        mfcrsb.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
        String crdt=mfcrdtt.getText(); 
       String sidno=mfcrsidt.getText(); 
        String suname=mfcrst.getText(); 
       String rqt=mfcrqt.getText(); 
            String ct=mfctt.getSelectedItem(); 
        String DB_URL = "jdbc:mysql://localhost:3306/Aravind"; 
        String USER="root"; 
        String PASS="Aravind2005@"; 
        try 
         { 
         Connection conn = null; 
               conn = DriverManager.getConnection(DB_URL,USER,PASS); 
               String query3="select max(crn) from canreceipt"; 
               Statement st=conn.createStatement(); 
               ResultSet rs=st.executeQuery(query3); 
               rs.next(); 
               int crn=rs.getInt(1); 
               crn=crn+1; 
              String query4="insert into canreceipt values(?,?,?,?,?,?)"; 
               PreparedStatement pst=conn.prepareStatement(query4); 
               pst.setInt(1,crn); 
               pst.setString(2,crdt); 
               pst.setString(3,sidno); 
              pst.setString(4,suname); 
               pst.setString(5,rqt); 
               pst.setString(6,ct); 
               int rows=pst.executeUpdate(); 
               if(rows==1) 
                { 
                  JOptionPane.showMessageDialog(null,"Record Inserted 
Successfully!"); 
                } 
                else 
                { 
                    JOptionPane.showMessageDialog(null,"Not Inserted 
Successfully!"); 
                } 
               if(ct.equals("Filled Can")){ 
         Connection conn8 = null; 
   conn8 = DriverManager.getConnection(DB_URL,USER,PASS); 
               String query8="select max(Ecs_Slno) from ecstock"; 
               Statement st8=conn8.createStatement(); 
              ResultSet rs8=st8.executeQuery(query8); 
               rs8.next(); 
               int Ecs_Slno=rs8.getInt(1); 
               int Ecs_Slno2=Ecs_Slno+1; 
 
         Connection conn8a = null; 
   conn8a = DriverManager.getConnection(DB_URL,USER,PASS); 
               String query8a="select Ecd_Balance from ecstock order by 
Ecd_Balance desc"; 
               Statement st8a=conn8a.createStatement(); 
              ResultSet rs8a=st8a.executeQuery(query8a); 
               rs8a.next(); 
   int Ecd_Balance2=rs8a.getInt(1); 
 
               Ecs_Slno=Ecs_Slno+1; 
              String query9="insert into ecstock values(?,?,?,?,?,?,?)"; 
               PreparedStatement pst8=conn8.prepareStatement(query9); 
               pst8.setInt(1,Ecs_Slno2); 
               pst8.setString(2,crdt); 
               pst8.setInt(3,0); 
               pst8.setInt(4,0); 
               pst8.setInt(5,crn); 
               pst8.setString(6,rqt); 
   int rqt1 = Integer.parseInt(rqt); 
   int Bal = Ecd_Balance2-rqt1; 
               pst8.setInt(7,Bal); 
               pst8.executeUpdate(); 
    
         Connection conn8f = null; 
   conn8f = DriverManager.getConnection(DB_URL,USER,PASS); 
               String query8f="select max(Fcs_Slno) from fcstock"; 
               Statement st8f=conn8f.createStatement(); 
              ResultSet rs8f=st8f.executeQuery(query8f); 
               rs8f.next(); 
               int Fcs_Slno=rs8f.getInt(1); 
               int Fcs_Slno2=Fcs_Slno+1; 
 
         Connection conn8fa = null; 
   conn8fa = DriverManager.getConnection(DB_URL,USER,PASS); 
               String query8fa="select Ecd_Balance from fcstock order by 
Fcd_Balance desc"; 
               Statement st8fa=conn8fa.createStatement(); 
              ResultSet rs8fa=st8fa.executeQuery(query8fa); 
               rs8fa.next(); 
   int Fcd_Balance2=rs8fa.getInt(1); 
 
               Fcs_Slno=Fcs_Slno+1; 
              String query9f="insert into fcstock values(?,?,?,?,?,?,?)"; 
               PreparedStatement pst8f=conn8f.prepareStatement(query9f); 
               pst8f.setInt(1,Fcs_Slno2); 
               pst8f.setString(2,crdt); 
               pst8f.setInt(3,0); 
               pst8f.setInt(4,0); 
               pst8f.setInt(5,crn); 
               pst8f.setString(6,rqt); 
   int rqt2 = Integer.parseInt(rqt); 
 
   int Bal3 = Fcd_Balance2+rqt2; 
               pst8f.setInt(7,Bal3); 
               pst8f.executeUpdate(); 
 
   } 
   if(ct.equals("Empty Can")){ 
   Connection conn9a = null; 
   conn9a = DriverManager.getConnection(DB_URL,USER,PASS); 
               String query9a="select max(Ecs_Slno) from ecstock"; 
               Statement st9a=conn9a.createStatement(); 
              ResultSet rs9a=st9a.executeQuery(query9a); 
               rs9a.next(); 
               int Ecs_Slno=rs9a.getInt(1); 
 
         Connection conn8b = null; 
   conn8b = DriverManager.getConnection(DB_URL,USER,PASS); 
               String query8b="select Ecd_Balance from ecstock order by 
Ecd_Balance desc"; 
               Statement st8b=conn8b.createStatement(); 
              ResultSet rs8b=st8b.executeQuery(query8b); 
               rs8b.next(); 
   int Ecd_Balance3=rs8b.getInt(1); 
         Connection conn8c = null; 
   conn8c = DriverManager.getConnection(DB_URL,USER,PASS); 
               Ecs_Slno=Ecs_Slno+1; 
              String query9c="insert into ecstock values(?,?,?,?,?,?,?)"; 
               PreparedStatement pst8=conn8c.prepareStatement(query9c); 
               pst8.setInt(1,Ecs_Slno); 
               pst8.setString(2,crdt); 
               pst8.setInt(3,crn); 
               pst8.setString(4,rqt); 
               pst8.setInt(5,0); 
               pst8.setInt(6,0); 
   int rqt1 = Integer.parseInt(rqt); 
   int Bal = Ecd_Balance3+rqt1; 
               pst8.setInt(7,Bal); 
               pst8.executeUpdate(); 
   } 
        mfcrnt.setText(""); 
           mfcrsidt.setText(""); 
           mfcrst.setText(""); 
           mfcrsat1a.setText(""); 
           mfcrsat2a.setText(""); 
           mfcrsat3a.setText(""); 
           mfcrsat4a.setText(""); 
           mfcrsal5a.setText(""); 
           mfcrqt.setText(""); 
  
              } 
 
               catch(Exception e6) 
                  {  
                  System.out.println(e6);     
                  } 
    
        } 
          }); 
        //Alter Filled Can Receipts Entries Menu settings... 
        JLabel mfcrap = new JLabel(); 
        mfcrap.setOpaque(true); 
        mfcrap.setBackground(new Color(10,10,100,100)); 
        Label mfcratl; 
        JLabel 
mfcrasl,mfcrasidl,mfcranl,mfcradtl,mfcraql,mfcraql1,mfcrasal1,mfcrasal2,mfcrasal3,m
fcrasal4,mfcrasal5; 
        TextField 
mfcrasidt,mfcrast,mfcrant,mfcradtt,mfcraqt,mfcrasat1,mfcrasal2a,mfcrasal3a,mfcrasa
l4a,mfcrasal5a; 
        Button mfcragb1,mfcragb2,mfcraub,mfcraeb; 
        mfcratl = new Label("    Alteration - Filled Can Receipts Entries "); 
        mfcrasidl = new JLabel("Supplier ID No. :"); 
        mfcrasl = new JLabel("Supplier Name :"); 
        mfcrasal1 = new JLabel("Door/Flat No.:"); 
        mfcrasal2 = new JLabel("Area,Street Name:"); 
        mfcrasal3 = new JLabel("City Name:"); 
        mfcrasal4 = new JLabel("PIN Code:"); 
        mfcrasal5 = new JLabel("Contact Nos.:"); 
        mfcranl = new JLabel("Can Receipt No. :"); 
        mfcradtl = new JLabel("Receipt Date :"); 
        mfcraql = new JLabel("Received Quantity:"); 
        mfcraql1 = new JLabel("Nos."); 
        mfcratl.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcratl.setBackground(new Color(10,10,10)); 
        mfcrasidl.setForeground(Color.WHITE); 
        mfcratl.setForeground(Color.WHITE); 
        mfcrasl.setForeground(Color.WHITE); 
        mfcrasal1.setForeground(Color.WHITE); 
        mfcrasal2.setForeground(Color.WHITE); 
        mfcrasal3.setForeground(Color.WHITE); 
        mfcrasal4.setForeground(Color.WHITE); 
        mfcrasal5.setForeground(Color.WHITE); 
        mfcranl.setForeground(Color.WHITE); 
        mfcradtl.setForeground(Color.WHITE); 
        mfcraql.setForeground(Color.WHITE); 
        mfcraql1.setForeground(Color.WHITE); 
        mfcrasidl.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcrasl.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcrasal1.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcrasal2.setFont(new Font("Arial", Font.BOLD, 18));
 
        mfcrasal3.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcrasal4.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcrasal5.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcranl.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcradtl.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcraql.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcraql1.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcratl.setBounds(50, 20, 490, 40); 
        mfcrasidl.setBounds(50, 155, 170, 50); 
        mfcrasl.setBounds(50, 195, 170, 50); 
        mfcrasal1.setBounds(50, 235, 170, 50); 
        mfcrasal2.setBounds(50, 275, 170, 50); 
        mfcrasal3.setBounds(50, 315, 170, 50); 
        mfcrasal4.setBounds(50, 355, 170, 50); 
        mfcrasal5.setBounds(50, 395, 170, 50); 
        mfcranl.setBounds(50, 80, 170, 50); 
        mfcradtl.setBounds(50, 120, 170, 50); 
        mfcraql.setBounds(50, 470, 180, 50); 
        mfcraql1.setBounds(355, 470, 40, 50); 
     mfcrant = new TextField(); 
     mfcradtt = new TextField(); 
        mfcrasidt = new TextField(); 
        mfcrast = new TextField() 
     mfcraqt = new TextField(); 
        mfcrasidt.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcrast.setFont(new Font("Arial", Font.BOLD, 18)); 
     mfcrant.setFont(new Font("Arial", Font.BOLD, 18)); 
     mfcradtt.setFont(new Font("Arial", Font.BOLD, 18)); 
     mfcraqt.setFont(new Font("Arial", Font.BOLD, 18)); 
     mfcrant.setBounds(230, 80, 180, 35); 
     mfcradtt.setBounds(230, 120, 180, 35); 
        mfcrasidt.setBounds(230, 160, 100, 35); 
        mfcrast.setBounds(230, 200, 330, 35); 
     mfcraqt.setBounds(230, 480, 120, 35); 
        mfcragb1 = new Button("<--Get details"); 
        mfcragb2 = new Button("<--Get details"); 
        mfcraub = new Button("Update"); 
        mfcraeb = new Button("Back"); 
        mfcragb1.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcragb2.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcraub.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcraeb.setFont(new Font("Arial", Font.BOLD, 18)); 
        mfcragb1.setBounds(415, 80, 120, 38); 
        mfcragb2.setBounds(335, 160, 120, 38); 
        mfcraub.setBounds(150, 560, 100, 50); 
        mfcraeb.setBounds(300, 560, 100, 50); 
        mfcrasat1 = new TextField(); 
        mfcrasal2a = new TextField(); 
        mfcrasal3a = new TextField(); 
        mfcrasal4a = new TextField(); 
        mfcrasal5a = new TextField(); 
 mfcrasat1.setFont(new Font("Arial", Font.BOLD, 16)); 
 mfcrasal2a.setFont(new Font("Arial", Font.BOLD, 16)); 
 mfcrasal3a.setFont(new Font("Arial", Font.BOLD, 16)); 
 mfcrasal4a.setFont(new Font("Arial", Font.BOLD, 16)); 
 mfcrasal5a.setFont(new Font("Arial", Font.BOLD, 16)); 
        mfcrasat1.setBounds(230, 245, 300, 35); 
        mfcrasal2a.setBounds(230, 285, 300, 35); 
        mfcrasal3a.setBounds(230, 325, 300, 35); 
        mfcrasal4a.setBounds(230, 365, 300, 35); 
        mfcrasal5a.setBounds(230, 405, 300, 35); 
        mfcrap.add(mfcrasat1); 
        mfcrap.add(mfcrasal2a); 
        mfcrap.add(mfcrasal3a); 
        mfcrap.add(mfcrasal4a); 
        mfcrap.add(mfcrasal5a); 
        mfcrap.add(mfcratl); 
        mfcrap.add(mfcrasidl); 
        mfcrap.add(mfcrasl); 
        mfcrap.add(mfcrasal1); 
        mfcrap.add(mfcrasal2); 
        mfcrap.add(mfcrasal3); 
        mfcrap.add(mfcrasal4); 
        mfcrap.add(mfcrasal5); 
        mfcrap.add(mfcranl); 
        mfcrap.add(mfcradtl); 
        mfcrap.add(mfcraql); 
        mfcrap.add(mfcraql1); 
        mfcrap.add(mfcrasidt); 
        mfcrap.add(mfcrast); 
        mfcrap.add(mfcrant); 
        mfcrap.add(mfcradtt); 
        mfcrap.add(mfcraqt); 
        mfcrap.add(mfcragb1); 
        mfcrap.add(mfcragb2); 
        mfcrap.add(mfcraub); 
        mfcrap.add(mfcraeb); 
        mfcrap.setVisible(false); 
        bgl.add(mfcrap); 
 
 mfcragb1.addActionListener(new ActionListener() {           
            public void actionPerformed(ActionEvent e){ 
 try 
       {  
  String crn1 = mfcrant.getText(); 
        String DB_URL = "jdbc:mysql://localhost:3306/Aravind"; 
        String USER="root"; 
        String PASS="Aravind2005@"; 
        Connection conn6 = null; 
        String query6="SELECT * FROM canreceipt WHERE crn="+crn1; 
        conn6 = DriverManager.getConnection(DB_URL,USER,PASS); 
  Statement st6=conn6.createStatement(); 
  ResultSet rs6=st6.executeQuery(query6); 
  rs6.next(); 
  String crd=rs6.getString(2); 
  String sid=rs6.getString(3); 
  String s_name=rs6.getString(4); 
  String rq=rs6.getString(5); 
         mfcradtt.setText(crd); 
         mfcrasidt.setText(sid); 
          mfcrast.setText(s_name); 
         mfcraqt.setText(rq); 
 
        } 
     catch(Exception ee) 
       { 
  System.out.println("Exception occured while fetching supplier details"); 
       } 
              
             } 
    }); 
 mfcragb2.addActionListener(new ActionListener() {           
            public void actionPerformed(ActionEvent e){ 
     try 
       {  
  String id = mfcrasidt.getText(); 
        String DB_URL = "jdbc:mysql://localhost:3306/Aravind"; 
        String USER="root"; 
        String PASS="Aravind2005@"; 
        Connection conn = null; 
        String query="SELECT * FROM SUPPLIER WHERE ID="+id; 
        conn = DriverManager.getConnection(DB_URL,USER,PASS); 
  Statement st=conn.createStatement(); 
  ResultSet rs=st.executeQuery(query); 
  rs.next(); 
  String sname2=rs.getString(2); 
  String doorno2=rs.getString(3); 
  String a_name2=rs.getString(4); 
  String c_name2=rs.getString(5); 
  String pincode2=rs.getString(6); 
  String conno2=rs.getString(7); 
         mfcrast.setText(sname2); 
         mfcrasat1.setText(doorno2); 
         mfcrasal2a.setText(a_name2); 
          mfcrasal3a.setText(c_name2); 
         mfcrasal4a.setText(pincode2); 
         mfcrasal5a.setText(conno2); 
        } 
     catch(Exception en) 
       { 
  //System.out.println("Exception occured while fetching supplier details"); 
          }   
             } 
    }); 
        mfcraub.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
             final String DB_URL = "jdbc:mysql://localhost:3306/Aravind"; 
             final String USER="root"; 
             final String PASS="Aravind2005@"; 
             Connection conn7 = null; 
             try 
             { 
      final int ucrn=Integer.parseInt(mfcrant.getText()); 
         final String ucrd=mfcrdtt.getText(); 
         final String usid=mfcrasidt.getText(); 
         final String us_name=mfcrast.getText(); 
         final String urq=mfcraqt.getText(); 
             conn7 = DriverManager.getConnection(DB_URL,USER,PASS); 
             PreparedStatement stmt4 = conn7.prepareStatement("update canreceipt"+" set 
crd=?,sid= ?, s_name=?, rq=?"+"where crn=?"); 
             stmt4.setString(1,ucrd); 
             stmt4.setString(2,usid); 
             stmt4.setString(3,us_name); 
             stmt4.setString(4,urq); 
      stmt4.setInt(5,ucrn); 
            stmt4.executeUpdate(); 
 
             JOptionPane.showMessageDialog(null,"Updated Successfully!"); 
             } 
             catch(Exception et) 
             {  
                System.out.println(et);     
             } 
            } 
         
        }); 
