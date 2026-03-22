 //Empty Can Stock - Date Wise Report settings... 
 
        JLabel ecsr = new JLabel(); 
        ecsr.setOpaque(true); 
        ecsr.setBackground(new Color(10,10,10,100)); 
        Label ecsrlbl; 
        JLabel ecsrlbl2,ecsrlbl3; 
        TextField ecsrtxt1,ecsrtxt2,ecsrtxt3; 
        Button ecsrb1,ecsrb2,ecsrb3,ecsrb4; 
 
        ecsrlbl = new Label("Empty Can Stock Report - Date Wise"); 
        ecsrlbl2 = new JLabel("Starting Date :"); 
        ecsrlbl3 = new JLabel("End Date :"); 
        ecsrlbl.setFont(new Font("Arial", Font.BOLD, 18)); 
        ecsrlbl2.setFont(new Font("Arial", Font.BOLD, 18)); 
        ecsrlbl3.setFont(new Font("Arial", Font.BOLD, 18)); 
 
        ecsrlbl.setForeground(Color.WHITE); 
        ecsrlbl.setBackground(new Color(10,10,10)); 
        ecsrlbl2.setForeground(Color.WHITE); 
        ecsrlbl3.setForeground(Color.WHITE); 
 
        ecsrlbl.setBounds(50, 50, 340, 50); 
        ecsrlbl2.setBounds(50, 115, 150, 50); 
        ecsrlbl3.setBounds(50, 165, 150, 50); 
 
        ecsrtxt2 = new TextField(); 
        ecsrtxt3 = new TextField(); 
        ecsrtxt2.setFont(new Font("Arial", Font.BOLD, 16)); 
        ecsrtxt3.setFont(new Font("Arial", Font.BOLD, 16)); 
        ecsrtxt2.setBounds(200, 125, 160, 33); 
        ecsrtxt3.setBounds(200, 175, 160, 33); 
 LocalDate dt7 = LocalDate.now(); 
        ecsrtxt2.setText(dt7.toString()); 
        ecsrtxt3.setText(dt7.toString()); 
 
        ecsrb1 = new Button("Generate Table"); 
        ecsrb2 = new Button("Back"); 
        ecsrb4 = new Button("Clear Table"); 
 
        ecsrb1.setFont(new Font("Arial", Font.BOLD, 18)); 
        ecsrb2.setFont(new Font("Arial", Font.BOLD, 18)); 
        ecsrb4.setFont(new Font("Arial", Font.BOLD, 18)); 
 
        ecsrb1.setBounds(50, 230, 140, 40); 
        ecsrb2.setBounds(50, 300, 140, 40); 
        ecsrb4.setBounds(200, 230, 140, 40); 
 
        ecsr.add(ecsrlbl); 
        ecsr.add(ecsrlbl2); 
        ecsr.add(ecsrlbl3); 
        ecsr.add(ecsrtxt2); 
        ecsr.add(ecsrtxt3); 
        ecsr.add(ecsrb1); 
        ecsr.add(ecsrb2); 
        ecsr.add(ecsrb4); 
 
        ecsr.setBounds(5, 10, 1200, 600); 
        ecsr.setVisible(false); 
        bgl.add(ecsr); 
 
 DefaultTableModel modelec = new DefaultTableModel(); 
        JTable tableec = new JTable(); 
 
        ecsrb1.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
  if(modelec.getRowCount()==0){ 
 
    final String URL =  "jdbc:mysql://localhost:3306/Aravind"; 
    final String USER = "root"; 
    final String PASSWORD = "Aravind2005@"; 
 
     LocalDate sd3 = LocalDate.parse(ecsrtxt2.getText()); 
     LocalDate ed3 = LocalDate.parse(ecsrtxt3.getText()); 
 
            Date startDate = Date.valueOf(sd3);   
            Date endDate = Date.valueOf(ed3);     
 
 
        String queryfc = "SELECT * FROM ecstock WHERE Ec_Date BETWEEN ? AND 
?"; 
 tableec.setModel(modelec); 
 
        modelec.addColumn("Serial No.");  
        modelec.addColumn("Can Receipt Date");  
        modelec.addColumn("Receipt No."); 
        modelec.addColumn("Receipt Qty"); 
        modelec.addColumn("Delivery No."); 
        modelec.addColumn("Delivery Qty"); 
        modelec.addColumn("Filled Can Balance"); 
 
        try (Connection connection3 = DriverManager.getConnection(URL, USER, 
PASSWORD); 
             PreparedStatement statement3 = connection3.prepareStatement(queryfc)) { 
              
            statement3.setDate(1, startDate); 
            statement3.setDate(2, endDate);
            try (ResultSet resultSet2 = statement3.executeQuery()) { 
                // Check if there's data 
 
                if (!resultSet2.isBeforeFirst()) { 
                    JOptionPane.showMessageDialog(tableec, "No data found for ID: " + sd3 + 
" in the selected date range."); 
                }  
                    while (resultSet2.next()) { 
                        Object[] rowData3 = new Object[]{ 
                                resultSet2.getObject("Ecs_Slno"),  
                                resultSet2.getObject("Ec_Date"),  
                                resultSet2.getObject("Ecr_No"),  
                                resultSet2.getObject("Ecr_Qty"),  
                                resultSet2.getObject("Ecd_No"),  
                                resultSet2.getObject("Ecd_Qty"),  
                                resultSet2.getObject("Ecd_Balance"),  
                        }; 
                        modelec.addRow(rowData3); 
                     
                } 
            } 
        }  
 catch (Exception e5) { 
 
            e5.printStackTrace(); 
            JOptionPane.showMessageDialog(tableec, "Error fetching data: " + 
e5.getMessage()); 
        } 
            tableec.setFont(new Font("Arial", Font.BOLD, 12)); 
            JScrollPane scrollPane2 = new JScrollPane(tableec); 
     scrollPane2.setBounds(400,50,800,500); 
     scrollPane2.setVisible(true); 
            ecsr.add(scrollPane2, BorderLayout.CENTER); 
 
  } 
           } 
         
        }); 
 
        ecsrb2.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
             ecsr.setVisible(false); 
             mmp.setVisible(true);  
            } 
         
        }); 
 
        ecsrb4.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
  if(modelec.getRowCount()>0){ 
  modelec.setRowCount(0); 
  modelec.setColumnCount(0); 
  } 
 
  } 
 }); 
 
        mmbecrs.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
 
             mmp.setVisible(false); 
             ecsr.setVisible(true);  
 
  } 
 }); 
 
        frm.setLayout(new FlowLayout()); 
        frm.setVisible(true); 
 
        // Buttons Events  
        Lb1.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
                 try{ 
                   //String name="Aravind"; 
                   String url="jdbc:mysql://localhost:3306/Aravind"; 
                   String uname="root"; 
                   String passwd1="Aravind2005@"; 
                   String name = txt1.getText(); 
                   String passwd = txt2.getText(); 
                   Connection con=DriverManager.getConnection(url,uname,passwd1); 
                   CallableStatement cst=con.prepareCall("{call Getname(?)}"); 
                   cst.setString(1,name); 
                   //Statement st=con.createStatement(); 
                   ResultSet rs=cst.executeQuery(); 
                   rs.next(); 
                   String password=rs.getString(1); 
                   //JOptionPane.showMessageDialog(null,password); 
                   if(password.equals(passwd)) 
                      {  
                       System.out.println("Login sucessful");  
                       log.setVisible(false);   
                       mmp.setBounds(1, 1, 500, 1500); 
                       mmp.setVisible(true); 
                       bgl.add(mmp); 
                       } 
                     else 
                     { 
                     JOptionPane.showMessageDialog(null,"Invalid username or password"); 
                     } 
                   } 
                   catch(Exception ex) 
                   { 
                      System.out.println("exception occured"); 
                   }  
  String un = txt1.getText(); 
             Label mmlul = new Label("Logged User : "+un); 
         mmlul.setFont(new Font("Arial", Font.BOLD, 18)); 
         mmlul.setBackground(new Color(0,0,100)); 
         mmlul.setForeground(Color.WHITE); 
         mmlul.setBounds(5, 2, 377, 40);  
             mmp.add(mmlul);          
                } 
 
        }); 
 
        mmbuc.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
             mmp.setVisible(false);   
             Nuc.setBounds(50, 100, 400, 300); 
             Nuc.setVisible(true);  
             bgl.add(Nuc); 
 
            } 
         
        }); 
 
 
        Lb2.addActionListener(new ActionListener() { 
           
            public void actionPerformed(ActionEvent e){                 
                  System.exit(0); 
            } 
         
        }); 
 
        mmbeb.addActionListener(new ActionListener() { 
           
            public void actionPerformed(ActionEvent e){ 
                  System.exit(0); 
            } 
        }); 
 
        mmbsc.addActionListener(new ActionListener() { 
           
            public void actionPerformed(ActionEvent e){ 
             mmp.setVisible(false);  
             mcsp.setBounds(5, 5, 600, 600); 
             mcsp.setVisible(true);  
             bgl.add(mcsp); 
 
            } 
        }); 
 
        mmbsa.addActionListener(new ActionListener() { 
     public void actionPerformed(ActionEvent e) { 
 
        DefaultTableModel model2 = new DefaultTableModel(); 
        JTable masjt = new JTable(model2); 
 
        final String URL = "jdbc:mysql://localhost:3306/Aravind"; 
        final String USER = "root"; 
        final String PASSWORD = "Aravind2005@"; 
        String query2 = "SELECT * FROM supplier"; 
 
        model2.addColumn("Supplier-ID");  
        model2.addColumn("Supplier Name");  
        model2.addColumn("Door No.");  
        model2.addColumn("Address");  
        model2.addColumn("City"); 
        model2.addColumn("Pincode"); 
        model2.addColumn("Contact No"); 
 
        try (Connection conn2 = DriverManager.getConnection(URL, USER, 
PASSWORD); 
             PreparedStatement stmt2 = conn2.prepareStatement(query2); 
             ResultSet rs2 = stmt2.executeQuery()) { 
 
            while (rs2.next()) { 
                Object[] rowData = new Object[]{ 
                    rs2.getObject("Id"),  
                    rs2.getObject("sname"),  
                    rs2.getObject("doorno"),  
                    rs2.getObject("a_name"),  
                    rs2.getObject("c_name"),  
                    rs2.getObject("pincode"),  
                    rs2.getObject("contno"),  
                }; 
                model2.addRow(rowData); 
            } 
        } catch (SQLException ep) { 
            ep.printStackTrace(); 
        } 
 
        masjt.setFont(new Font("Arial", Font.BOLD, 14)); 
        masjt.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); 
 TableColumnModel colModel = masjt.getColumnModel(); 
 colModel.getColumn(0).setPreferredWidth(70);   
 colModel.getColumn(1).setPreferredWidth(200);   
 colModel.getColumn(2).setPreferredWidth(80);   
 colModel.getColumn(3).setPreferredWidth(250);   
 colModel.getColumn(4).setPreferredWidth(100);  
 colModel.getColumn(5).setPreferredWidth(80);  
 colModel.getColumn(6).setPreferredWidth(120);  
 
        JScrollPane masjsp = new JScrollPane(masjt); 
        masjsp.setBounds(570, 100, 700, 400); 
        
masjsp.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AL
WAYS); 
        masp.add(masjsp); 
 
        mmp.setVisible(false);  
        masp.setBounds(5, 5, 1300, 600); 
        masp.setVisible(true); 
        bgl.add(masp); 
      } 
 }); 
 
        mmbfc.addActionListener(new ActionListener() { 
           
            public void actionPerformed(ActionEvent e){ 
 
        DefaultTableModel model2a = new DefaultTableModel(); 
        JTable masjt_a = new JTable(model2a); 
 
        final String URL = "jdbc:mysql://localhost:3306/Aravind"; 
        final String USER = "root"; 
        final String PASSWORD = "Aravind2005@"; 
        String query2a = "SELECT * FROM supplier"; 
        model2a.addColumn("Supplier-ID");  
        model2a.addColumn("Supplier Name");  
        model2a.addColumn("Door No.");  
        model2a.addColumn("Address");  
        model2a.addColumn("City"); 
        model2a.addColumn("Pincode"); 
        model2a.addColumn("Contact No"); 
 
        try (Connection conn2a = DriverManager.getConnection(URL, USER, 
PASSWORD); 
             PreparedStatement stmt2a = conn2a.prepareStatement(query2a); 
             ResultSet rs2a = stmt2a.executeQuery()) { 
 
            while (rs2a.next()) { 
                Object[] rowData = new Object[]{ 
                    rs2a.getObject("Id"),  
                    rs2a.getObject("sname"),  
                    rs2a.getObject("doorno"),  
                    rs2a.getObject("a_name"),  
                    rs2a.getObject("c_name"),  
                    rs2a.getObject("pincode"),  
                    rs2a.getObject("contno"),  
                }; 
                model2a.addRow(rowData); 
            } 
        } catch (SQLException ep1) { 
            ep1.printStackTrace(); 
        } 
 
        masjt_a.setFont(new Font("Arial", Font.BOLD, 14)); 
        masjt_a.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); 
 
 TableColumnModel colModel1a = masjt_a.getColumnModel(); 
 colModel1a.getColumn(0).setPreferredWidth(70);   
 colModel1a.getColumn(1).setPreferredWidth(200);   
 colModel1a.getColumn(2).setPreferredWidth(80);   
 colModel1a.getColumn(3).setPreferredWidth(250);   
 colModel1a.getColumn(4).setPreferredWidth(100);  
 colModel1a.getColumn(5).setPreferredWidth(80);  
 colModel1a.getColumn(6).setPreferredWidth(120);  
 
        JScrollPane masjsp1a = new JScrollPane(masjt_a); 
        masjsp1a.setBounds(570, 100, 700, 400); 
        
masjsp1a.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_A
LWAYS); 
        mfcrp.add(masjsp1a); 
 
        mmp.setVisible(false);  
        mfcrp.setBounds(5, 5, 1300, 650); 
        mfcrp.setVisible(true); 
        bgl.add(mfcrp); 
 mfcrsidt.setText(""); 
 mfcrst.setText(""); 
 mfcrnt.setText(""); 
 mfcrqt.setText(""); 
 mfcrsat1a.setText(""); 
 mfcrsat2a.setText(""); 
 mfcrsat3a.setText(""); 
 mfcrsat4a.setText(""); 
 mfcrsal5a.setText(""); 
 
            } 
        }); 
        mmbfca.addActionListener(new ActionListener() { 
           
            public void actionPerformed(ActionEvent e){ 
 
        DefaultTableModel model3 = new DefaultTableModel(); 
        JTable masjt2 = new JTable(model3); 
 
        final String URL = "jdbc:mysql://localhost:3306/Aravind"; 
        final String USER = "root"; 
        final String PASSWORD = "Aravind2005@"; 
        String qr3a = "SELECT * FROM canreceipt"; 
        model3.addColumn("Can Receipt No.");  
        model3.addColumn("Can Receipt Date");  
        model3.addColumn("Supplier ID No.");  
        model3.addColumn("Supplier Name"); 
        model3.addColumn("Received Qty"); 
        model3.addColumn("Received Can Type"); 
 
        try (Connection conn3 = DriverManager.getConnection(URL, USER, 
PASSWORD); 
             PreparedStatement stmt3 = conn3.prepareStatement(qr3a); 
             ResultSet rs3 = stmt3.executeQuery()) { 
 
            while (rs3.next()) { 
                Object[] rowData = new Object[]{ 
                    rs3.getObject("crn"),  
                    rs3.getObject("crd"),  
                    rs3.getObject("sid"),  
                    rs3.getObject("s_name"),  
                    rs3.getObject("rq"),  
                    rs3.getObject("cantype"),  
                }; 
                model3.addRow(rowData); 
            } 
        } catch (SQLException ex1) { 
            ex1.printStackTrace(); 
        } 
 
        masjt2.setFont(new Font("Arial", Font.BOLD, 14)); 
        masjt2.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); 
 
 TableColumnModel colModel4 = masjt2.getColumnModel(); 
 colModel4.getColumn(0).setPreferredWidth(100);   
 colModel4.getColumn(1).setPreferredWidth(110);   
 colModel4.getColumn(2).setPreferredWidth(100);    
 colModel4.getColumn(3).setPreferredWidth(250);    
 colModel4.getColumn(4).setPreferredWidth(90);   
 colModel4.getColumn(5).setPreferredWidth(120);   
        JScrollPane masjsp2 = new JScrollPane(masjt2); 
        masjsp2.setBounds(570, 10, 700, 200); 
        
masjsp2.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AL
WAYS); 
        mfcrap.add(masjsp2); 
 
             mmp.setVisible(false);  
             mfcrap.setBounds(5, 5, 1300, 650); 
             mfcrap.setVisible(true); 
 
  mfcrasidt.setText(""); 
  mfcrast.setText(""); 
  mfcrant.setText(""); 
  mfcradtt.setText(""); 
  mfcraqt.setText(""); 
  mfcrasat1.setText(""); 
  mfcrasal2a.setText(""); 
  mfcrasal3a.setText(""); 
  mfcrasal4a.setText(""); 
  mfcrasal5a.setText(""); 
 
 
        DefaultTableModel model2b = new DefaultTableModel(); 
        JTable masjt_b = new JTable(model2b); 
        String query2b = "SELECT * FROM supplier"; 
        model2b.addColumn("Supplier-ID");  
        model2b.addColumn("Supplier Name");  
        model2b.addColumn("Door No.");  
        model2b.addColumn("Address");  
        model2b.addColumn("City"); 
        model2b.addColumn("Pincode"); 
        model2b.addColumn("Contact No"); 
 
        try (Connection conn2b = DriverManager.getConnection(URL, USER, 
PASSWORD); 
             PreparedStatement stmt2b = conn2b.prepareStatement(query2b); 
             ResultSet rs2b = stmt2b.executeQuery()) { 
 
            while (rs2b.next()) { 
                Object[] rowData = new Object[]{ 
                    rs2b.getObject("Id"),  
                    rs2b.getObject("sname"),  
                    rs2b.getObject("doorno"),  
                    rs2b.getObject("a_name"),  
                    rs2b.getObject("c_name"),  
                    rs2b.getObject("pincode"),  
                    rs2b.getObject("contno"),  
 
                }; 
                model2b.addRow(rowData); 
            } 
        } catch (SQLException ep2) { 
            ep2.printStackTrace(); 
        } 
 masjt_b.setFont(new Font("Arial", Font.BOLD, 14)); 
        masjt_b.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); 
 
 TableColumnModel colModel1b = masjt_b.getColumnModel(); 
 colModel1b.getColumn(0).setPreferredWidth(70);   
 colModel1b.getColumn(1).setPreferredWidth(200);   
 colModel1b.getColumn(2).setPreferredWidth(80);   
 colModel1b.getColumn(3).setPreferredWidth(250);   
 colModel1b.getColumn(4).setPreferredWidth(100);  
 colModel1b.getColumn(5).setPreferredWidth(80);  
 colModel1b.getColumn(6).setPreferredWidth(120);  
 
        JScrollPane masjsp1b = new JScrollPane(masjt_b); 
        masjsp1b.setBounds(570, 250, 700, 200); 
        
masjsp1b.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_A
LWAYS); 
        mfcrap.add(masjsp1b); 
        bgl.add(mfcrap); 
 
            } 
        }); 
 
        maseb.addActionListener(new ActionListener() { 
           
            public void actionPerformed(ActionEvent e){ 
             masp.setVisible(false);  
             mmp.setVisible(true);  
            } 
        });  
 
        mfcreb.addActionListener(new ActionListener() { 
           
            public void actionPerformed(ActionEvent e){ 
             mfcrp.setVisible(false);  
             mmp.setVisible(true);  
            } 
        });  
 
        mfcraeb.addActionListener(new ActionListener() { 
           
            public void actionPerformed(ActionEvent e){ 
             mfcrap.setVisible(false);  
             mmp.setVisible(true);  
            } 
        }); 
 
 
        mmbcw.addActionListener(new ActionListener() { 
     public void actionPerformed(ActionEvent e) { 
        DefaultTableModel mdlc = new DefaultTableModel(); 
        JTable cwjt = new JTable(mdlc); 
 
        final String URL = "jdbc:mysql://localhost:3306/Aravind"; 
        final String USER = "root"; 
        final String PASSWORD = "Aravind2005@"; 
        String qrc = "SELECT * FROM customers"; 
        mdlc.addColumn("Cust-ID");  
        mdlc.addColumn("Customer Name"); 
        mdlc.addColumn("Address");  
        mdlc.addColumn("City"); 
        mdlc.addColumn("Pincode"); 
        mdlc.addColumn("Contact No"); 
        mdlc.addColumn("eMail-ID"); 
 
        try (Connection connection = DriverManager.getConnection(URL, USER, 
PASSWORD); 
             PreparedStatement stmc = connection.prepareStatement(qrc); 
             ResultSet rstc = stmc.executeQuery()) { 
 
            while (rstc.next()) { 
                Object[] rowData = new Object[]{ 
                    rstc.getObject("id"),  
                    rstc.getObject("name"),  
                    rstc.getObject("address"),  
                    rstc.getObject("city"),  
                    rstc.getObject("pincode"), 
                    rstc.getObject("mobileno"), 
                    rstc.getObject("mailid") 
                }; 
                mdlc.addRow(rowData); 
            } 
        } catch (SQLException ex) { 
            ex.printStackTrace(); 
        } 
        cwjt.setFont(new Font("Arial", Font.BOLD, 12)); 
        cwjt.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); 
 
 TableColumnModel colModel = cwjt.getColumnModel(); 
 colModel.getColumn(0).setPreferredWidth(50);    
 colModel.getColumn(1).setPreferredWidth(150);   
 colModel.getColumn(2).setPreferredWidth(200);   
 colModel.getColumn(3).setPreferredWidth(100);   
 colModel.getColumn(4).setPreferredWidth(60);   
 colModel.getColumn(5).setPreferredWidth(100);   
 colModel.getColumn(6).setPreferredWidth(250);   
 
        JScrollPane cwjsp = new JScrollPane(cwjt); 
        cwjsp.setBounds(400, 20, 800, 200); 
        
cwjsp.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALW
AYS); 
        cwr.add(cwjsp); 
 
             mmp.setVisible(false);  
             cwr.setBounds(5, 5, 1200, 600); 
             cwr.setVisible(true);  
             bgl.add(cwr); 
 
      } 
 }); 
                      
