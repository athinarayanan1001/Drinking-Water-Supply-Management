//Filled Can Delivery Entry Menu settings... 
        JLabel mdp = new JLabel(); 
        mdp.setOpaque(true); 
        mdp.setBackground(new Color(10,10,100,100)); 
        Label mdtl; 
        JLabel 
mdcidl,mdcnl,mdbnl,mdonl,mdbdtl,mddql,mdoql,mdcal1,mdcal2,mdcal3,mdcal4,mdca
l5,mdrl,mdal,mdrkl,mdcrql; 
 
        TextField 
mdont,mdcidt,mdcnt,mdbnt,mddtt,mdoqt,mddqt,mdcat1,mdcat2,mdcat3,mdcat4,mdca
t5,mdrt,mdat,mdrkt,mdrtqt; 
        Button mdgb,mdsb,mdeb; 
        mdtl = new Label("Entry - Filled Can Delivery to Customers"); 
        //mdbnl = new JLabel("Bill No. :"); 
        mdbdtl = new JLabel("Bill Date :"); 
        mdonl = new JLabel("Order No. :"); 
        mdcidl = new JLabel("Customer ID :"); 
        mdcnl = new JLabel("Customer Name :"); 
        mdcal1 = new JLabel("Address :"); 
        mdcal2 = new JLabel("City :"); 
        mdcal3 = new JLabel("PIN Code:"); 
        mdcal4 = new JLabel("Contact Nos.:"); 
        mdcal5 = new JLabel("e-Mail ID :"); 
        mddql = new JLabel("Delivery-Quantity:"); 
        mdoql = new JLabel("Ordered-Quantity:"); 
        mdrl = new JLabel("Rate Rs."); 
        mdal = new JLabel("Amount Rs."); 
        mdrkl = new JLabel("Remarks :"); 
        mdcrql = new JLabel("Can Return-Quantity:"); 
        mdtl.setFont(new Font("Arial", Font.BOLD, 18)); 
        mdtl.setBackground(new Color(10,10,10)); 
        //mdbnl.setForeground(Color.WHITE); 
        mdtl.setForeground(Color.WHITE); 
        mdcidl.setForeground(Color.WHITE); 
        mdcnl.setForeground(Color.WHITE); 
        mdcal1.setForeground(Color.WHITE); 
        mdcal2.setForeground(Color.WHITE); 
        mdcal3.setForeground(Color.WHITE); 
        mdcal4.setForeground(Color.WHITE); 
        mdcal5.setForeground(Color.WHITE); 
        mdonl.setForeground(Color.WHITE); 
        mdbdtl.setForeground(Color.WHITE); 
        mddql.setForeground(Color.WHITE); 
        mdoql.setForeground(Color.WHITE); 
        mdrl.setForeground(Color.WHITE); 
        mdal.setForeground(Color.WHITE); 
        mdrkl.setForeground(Color.WHITE); 
        mdcrql.setForeground(Color.WHITE); 
        //mdbnl.setFont(new Font("Arial", Font.BOLD, 18)); 
        mdcidl.setFont(new Font("Arial", Font.BOLD, 18)); 
        mdcnl.setFont(new Font("Arial", Font.BOLD, 18)); 
        mdcal1.setFont(new Font("Arial", Font.BOLD, 18)); 
        mdcal2.setFont(new Font("Arial", Font.BOLD, 18)); 
        mdcal3.setFont(new Font("Arial", Font.BOLD, 18)); 
        mdcal4.setFont(new Font("Arial", Font.BOLD, 18)); 
        mdcal5.setFont(new Font("Arial", Font.BOLD, 18)); 
        mdonl.setFont(new Font("Arial", Font.BOLD, 18)); 
        mdbdtl.setFont(new Font("Arial", Font.BOLD, 18)); 
        mddql.setFont(new Font("Arial", Font.BOLD, 18)); 
        mdoql.setFont(new Font("Arial", Font.BOLD, 18)); 
        mdrl.setFont(new Font("Arial", Font.BOLD, 18)); 
        mdal.setFont(new Font("Arial", Font.BOLD, 18)); 
        mdrkl.setFont(new Font("Arial", Font.BOLD, 18)); 
        mdcrql.setFont(new Font("Arial", Font.BOLD, 18)); 
        mdtl.setBounds(50, 20, 490, 30); 
        //mdbnl.setBounds(50, 75, 170, 30); 
        mdbdtl.setBounds(50, 110, 170, 30); 
        mdonl.setBounds(50, 145, 170, 30); 
        mdcidl.setBounds(50, 180, 170, 30); 
        mdcnl.setBounds(50, 215, 170, 30); 
        mdcal1.setBounds(50, 250, 170, 30); 
        mdcal2.setBounds(50, 285, 170, 30); 
        mdcal3.setBounds(50, 320, 170, 30); 
        mdcal4.setBounds(50, 355, 170, 30); 
        mdcal5.setBounds(50, 390, 170, 30); 
        mdoql.setBounds(50, 425, 180, 30); 
        mddql.setBounds(50, 460, 180, 30); 
        mdrl.setBounds(355, 460, 75, 30); 
        mdal.setBounds(50, 495, 150, 30); 
        mdrkl.setBounds(50, 530, 150, 30); 
        mdcrql.setBounds(50, 565, 190, 30); 
 //mdbnt = new TextField(); 
 mddtt = new TextField(); 
 LocalDate d2 = LocalDate.now(); 
        mddtt.setText(d2.toString());  
        mdont = new TextField(); 
        mdcidt = new TextField(); 
        mdcnt = new TextField(); 
        mdcat1 = new TextField(); 
        mdcat2 = new TextField(); 
        mdcat3 = new TextField(); 
        mdcat4 = new TextField(); 
        mdcat5 = new TextField(); 
 mdoqt = new TextField(); 
 mddqt = new TextField(); 
 mdrt = new TextField(); 
 mdat = new TextField(); 
 mdrkt = new TextField(); 
 mdrtqt = new TextField(); 
        mdont.setFont(new Font("Arial", Font.BOLD, 18)); 
        mdcidt.setFont(new Font("Arial", Font.BOLD, 18)); 
        mdcnt.setFont(new Font("Arial", Font.BOLD, 18)); 
 mdcat1.setFont(new Font("Arial", Font.BOLD, 16)); 
 mdcat2.setFont(new Font("Arial", Font.BOLD, 16)); 
 mdcat3.setFont(new Font("Arial", Font.BOLD, 16)); 
 mdcat4.setFont(new Font("Arial", Font.BOLD, 16)); 
 mdcat5.setFont(new Font("Arial", Font.BOLD, 16)); 
 //mdbnt.setFont(new Font("Arial", Font.BOLD, 18)); 
 mddtt.setFont(new Font("Arial", Font.BOLD, 18)); 
 mddqt.setFont(new Font("Arial", Font.BOLD, 18)); 
 mdoqt.setFont(new Font("Arial", Font.BOLD, 18)); 
 mdrt.setFont(new Font("Arial", Font.BOLD, 18)); 
 mdat.setFont(new Font("Arial", Font.BOLD, 18)); 
 mdrkt.setFont(new Font("Arial", Font.BOLD, 18)); 
 mdrtqt.setFont(new Font("Arial", Font.BOLD, 18)); 
 //mdbnt.setBounds(240, 75, 180, 30); 
 mddtt.setBounds(240, 110, 180, 30); 
        mdont.setBounds(240, 145, 160, 30); 
        mdcidt.setBounds(240, 180, 160, 30); 
        mdcnt.setBounds(240, 215, 330, 30); 
        mdcat1.setBounds(240, 250, 330, 30); 
        mdcat2.setBounds(240, 285, 300, 30); 
        mdcat3.setBounds(240, 320, 300, 30); 
        mdcat4.setBounds(240, 355, 300, 30); 
        mdcat5.setBounds(240, 390, 300, 30); 
     mdoqt.setBounds(240, 425, 100, 30); 
     mddqt.setBounds(240, 460, 100, 30); 
     mdrt.setBounds(440, 460, 60, 30); 
     mdat.setBounds(240, 495, 120, 30); 
     mdrkt.setBounds(240, 530, 330, 30); 
     mdrtqt.setBounds(240, 565, 120, 30); 
        mdgb = new Button("<--Get details"); 
        mdsb = new Button("Save"); 
        mdeb = new Button("Back"); 
        mdgb.setFont(new Font("Arial", Font.BOLD, 18)); 
        mdsb.setFont(new Font("Arial", Font.BOLD, 18)); 
        mdeb.setFont(new Font("Arial", Font.BOLD, 18)); 
        mdgb.setBounds(405, 147, 120, 35); 
        mdsb.setBounds(150, 610, 100, 40); 
        mdeb.setBounds(300, 610, 100, 40); 
        mdp.add(mdtl); 
        //mdp.add(mdbnl); 
        mdp.add(mdcidl); 
        mdp.add(mdcnl); 
        mdp.add(mdcal1); 
        mdp.add(mdcal2); 
        mdp.add(mdcal3); 
        mdp.add(mdcal4); 
        mdp.add(mdcal5); 
        mdp.add(mdonl); 
        mdp.add(mdbdtl); 
        mdp.add(mddql); 
        mdp.add(mdoql); 
        mdp.add(mdrl); 
        mdp.add(mdal); 
        mdp.add(mdrkl); 
        mdp.add(mdcrql); 
        mdp.add(mdont); 
        mdp.add(mdcidt); 
        mdp.add(mdcnt); 
        mdp.add(mdcat1); 
        mdp.add(mdcat2); 
        mdp.add(mdcat3); 
        mdp.add(mdcat4); 
        mdp.add(mdcat5); 
        mdp.add(mdbnt); 
        mdp.add(mddtt); 
        mdp.add(mdoqt); 
        mdp.add(mddqt); 
        mdp.add(mdrt); 
        mdp.add(mdat); 
        mdp.add(mdrkt); 
        mdp.add(mdrt); 
        mdp.add(mdrtqt); 
        mdp.add(mdgb); 
        mdp.add(mdsb); 
        mdp.add(mdeb); 
        mdp.setVisible(false); 
        bgl.add(mdp); 
 
 mdgb.addActionListener(new ActionListener() {           
            public void actionPerformed(ActionEvent e){ 
     try 
       {  
  String oid3 = mdont.getText(); 
        String URL1 = "jdbc:mysql://localhost:3306/Aravind"; 
        String USER="root"; 
        String PASS="Aravind2005@"; 
        Connection cn1 = null; 
        String qry="SELECT * FROM ORDERS WHERE orderno="+oid3; 
        cn1 = DriverManager.getConnection(URL1,USER,PASS); 
  Statement stt=cn1.createStatement(); 
  ResultSet rss=stt.executeQuery(qry); 
  rss.next(); 
  String cid1=rss.getString(1); 
  String cname1=rss.getString(2); 
  String caddress1=rss.getString(3); 
  String ccity1=rss.getString(4); 
  String cpincode1=rss.getString(5); 
  String cmobileno1=rss.getString(6); 
  String cmailid1=rss.getString(7); 
  String orderqty1=rss.getString(10); 
       mdcidt.setText(cid1); 
       mdcnt.setText(cname1); 
      mdcat1.setText(caddress1); 
       mdcat2.setText(ccity1); 
       mdcat3.setText(cpincode1); 
       mdcat4.setText(cmobileno1); 
       mdcat5.setText(cmailid1); 
       mdoqt.setText(orderqty1); 
       mddqt.setText(orderqty1); 
       mdrtqt.setText(orderqty1); 
        } 
     catch(Exception et) 
       { 
  System.out.println("Exception occured while fetching supplier details"); 
       } 
              
             } 
    }); 
        mdrt.addFocusListener(new FocusAdapter() { 
            @Override 
            public void focusLost(FocusEvent e) { 
  int qty=Integer.parseInt(mddqt.getText()); 
  int rat=Integer.parseInt(mdrt.getText()); 
  int amt=qty*rat; 
  String samt=Integer.toString(amt); 
         mdrtqt.setText(mddqt.getText()); 
  mdat.setText(samt); 
            } 
        }); 
        mmbd.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
        DefaultTableModel mdlfcd = new DefaultTableModel(); 
        JTable fcdjt = new JTable(mdlfcd); 
        final String URL = "jdbc:mysql://localhost:3306/Aravind"; 
        final String USER = "root"; 
        final String PASSWORD = "Aravind2005@"; 
        String qrfcd = "SELECT * FROM orders"; 
        mdlfcd.addColumn("Order No.");  
        mdlfcd.addColumn("Order Date"); 
        mdlfcd.addColumn("Order Qty"); 
        mdlfcd.addColumn("Customer-ID"); 
        mdlfcd.addColumn("Customer Name"); 
        mdlfcd.addColumn("Address");  
        mdlfcd.addColumn("City"); 
        mdlfcd.addColumn("Pincode"); 
        mdlfcd.addColumn("Contact No"); 
        mdlfcd.addColumn("eMail-ID"); 
        try (Connection confcd = DriverManager.getConnection(URL, USER, 
PASSWORD); 
             PreparedStatement stfcd = confcd.prepareStatement(qrfcd); 
             ResultSet rsfcd = stfcd.executeQuery()) { 
 
            while (rsfcd.next()) { 
                Object[] rowData = new Object[]{ 
                    rsfcd.getObject("orderno"), 
                    rsfcd.getObject("orderdate"), 
                    rsfcd.getObject("orderqty"), 
                    rsfcd.getObject("cid"),  
                    rsfcd.getObject("cname"),  
                    rsfcd.getObject("caddress"),  
                    rsfcd.getObject("ccity"),  
                    rsfcd.getObject("cpincode"),  
                    rsfcd.getObject("cmobileno"),  
                    rsfcd.getObject("cmailid"), 
                }; 
                mdlfcd.addRow(rowData); 
            } 
        } catch (SQLException ex) { 
            ex.printStackTrace(); 
        } 
        fcdjt.setFont(new Font("Arial", Font.BOLD, 14)); 
        fcdjt.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); 
 TableColumnModel colModelfcd = fcdjt.getColumnModel(); 
 colModelfcd.getColumn(0).setPreferredWidth(80);    
 colModelfcd.getColumn(1).setPreferredWidth(80);   
 colModelfcd.getColumn(2).setPreferredWidth(60);   
 colModelfcd.getColumn(3).setPreferredWidth(80);   
 colModelfcd.getColumn(4).setPreferredWidth(150);  
 colModelfcd.getColumn(5).setPreferredWidth(200);  
 colModelfcd.getColumn(6).setPreferredWidth(100);  
 colModelfcd.getColumn(7).setPreferredWidth(60);  
 colModelfcd.getColumn(8).setPreferredWidth(100);  
 colModelfcd.getColumn(9).setPreferredWidth(250);  
        JScrollPane fcdjsp = new JScrollPane(fcdjt); 
        fcdjsp.setBounds(570, 100, 700, 200); 
        
fcdjsp.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALW
AYS); 
        mdp.add(fcdjsp); 
             mmp.setVisible(false);  
             mdp.setBounds(5, 5, 1300, 670); 
             mdp.setVisible(true); 
      //mdbnt.setText(""); 
             mdont.setText(""); 
             mdcidt.setText(""); 
             mdcnt.setText(""); 
             mdcat1.setText(""); 
             mdcat2.setText(""); 
             mdcat3.setText(""); 
             mdcat4.setText(""); 
             mdcat5.setText(""); 
      mddqt.setText(""); 
      mdrt.setText(""); 
      mdat.setText(""); 
      mdrtqt.setText(""); 
             bgl.add(mdp); 
            } 
        }); 
 
