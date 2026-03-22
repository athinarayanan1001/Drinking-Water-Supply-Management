//Filled Can Stock - Date Wise Report settings... 
 
        JLabel fcsr = new JLabel(); 
        fcsr.setOpaque(true); 
        fcsr.setBackground(new Color(10,10,10,100)); 
        Label fcsrlbl; 
        JLabel fcsrlbl2,fcsrlbl3; 
        TextField fcsrtxt1,fcsrtxt2,fcsrtxt3; 
        Button fcsrb1,fcsrb2,fcsrb3,fcsrb4; 
 
        fcsrlbl = new Label("Filled Can Stock Report - Date Wise"); 
        fcsrlbl2 = new JLabel("Starting Date :"); 
        fcsrlbl3 = new JLabel("End Date :"); 
        fcsrlbl.setFont(new Font("Arial", Font.BOLD, 18)); 
        fcsrlbl2.setFont(new Font("Arial", Font.BOLD, 18)); 
        fcsrlbl3.setFont(new Font("Arial", Font.BOLD, 18)); 
        fcsrlbl.setForeground(Color.WHITE); 
        fcsrlbl.setBackground(new Color(10,10,10)); 
        fcsrlbl2.setForeground(Color.WHITE); 
        fcsrlbl3.setForeground(Color.WHITE); 
 
        fcsrlbl.setBounds(50, 50, 340, 50); 
        fcsrlbl2.setBounds(50, 115, 150, 50); 
        fcsrlbl3.setBounds(50, 165, 150, 50); 
 
        fcsrtxt2 = new TextField(); 
        fcsrtxt3 = new TextField(); 
        fcsrtxt2.setFont(new Font("Arial", Font.BOLD, 16)); 
        fcsrtxt3.setFont(new Font("Arial", Font.BOLD, 16)); 
        fcsrtxt2.setBounds(200, 125, 160, 33); 
        fcsrtxt3.setBounds(200, 175, 160, 33); 
 LocalDate dt6 = LocalDate.now(); 
        fcsrtxt2.setText(dt6.toString()); 
        fcsrtxt3.setText(dt6.toString()); 
 
        fcsrb1 = new Button("Generate Table"); 
        fcsrb2 = new Button("Back"); 
        fcsrb4 = new Button("Clear Table"); 
 
        fcsrb1.setFont(new Font("Arial", Font.BOLD, 18)); 
        fcsrb2.setFont(new Font("Arial", Font.BOLD, 18)); 
        fcsrb4.setFont(new Font("Arial", Font.BOLD, 18)); 
 
        fcsrb1.setBounds(50, 230, 140, 40); 
        fcsrb2.setBounds(50, 300, 140, 40); 
        fcsrb4.setBounds(200, 230, 140, 40); 
 
        fcsr.add(fcsrlbl); 
        fcsr.add(fcsrlbl2); 
        fcsr.add(fcsrlbl3); 
        fcsr.add(fcsrtxt2); 
        fcsr.add(fcsrtxt3); 
        fcsr.add(fcsrb1); 
        fcsr.add(fcsrb2); 
        fcsr.add(fcsrb4); 
 
        fcsr.setBounds(5, 10, 1200, 600); 
        fcsr.setVisible(false); 
        bgl.add(fcsr); 
 
 DefaultTableModel modelfc = new DefaultTableModel(); 
        JTable tablefc = new JTable(); 
 
        fcsrb1.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
  if(modelfc.getRowCount()==0){ 
 
    final String URL =  "jdbc:mysql://localhost:3306/Aravind"; 
    final String USER = "root"; 
    final String PASSWORD = "Aravind2005@"; 
 
     LocalDate sd2 = LocalDate.parse(fcsrtxt2.getText()); 
     LocalDate ed2 = LocalDate.parse(fcsrtxt3.getText()); 
 
            Date startDate = Date.valueOf(sd2);   
            Date endDate = Date.valueOf(ed2);     
 
 
        String queryfc = "SELECT * FROM fcstock WHERE Fc_Date BETWEEN ? AND 
?"; 
 tablefc.setModel(modelfc); 
 
        modelfc.addColumn("Serial No.");  
        modelfc.addColumn("Can Receipt Date");  
        modelfc.addColumn("Receipt No."); 
        modelfc.addColumn("Receipt Qty"); 
        modelfc.addColumn("Delivery No."); 
        modelfc.addColumn("Delivery Qty"); 
        modelfc.addColumn("Filled Can Balance"); 
 
        try (Connection connection2 = DriverManager.getConnection(URL, USER, 
PASSWORD); 
             PreparedStatement statement2 = connection2.prepareStatement(queryfc)) { 
              
            statement2.setDate(1, startDate); 
            statement2.setDate(2, endDate); 
 
            try (ResultSet resultSet2 = statement2.executeQuery()) { 
                // Check if there's data 
 
                if (!resultSet2.isBeforeFirst()) { 
                    JOptionPane.showMessageDialog(tablefc, "No data found for ID: " + sd2 + 
" in the selected date range."); 
                }  
                    while (resultSet2.next()) { 
                        Object[] rowData2 = new Object[]{ 
                                resultSet2.getObject("Fcs_Slno"),  
                                resultSet2.getObject("Fc_Date"),  
                                resultSet2.getObject("Fcr_No"),  
                                resultSet2.getObject("Fcr_Qty"),  
                                resultSet2.getObject("Fcd_No"),  
                                resultSet2.getObject("Fcd_Qty"),  
                                resultSet2.getObject("Fcd_Balance"),  
                        }; 
                  modelfc.addRow(rowData2); 
                     
                } 
            } 
        }  
 catch (Exception e5) { 
 
            e5.printStackTrace(); 
            JOptionPane.showMessageDialog(tablefc, "Error fetching data: " + 
e5.getMessage()); 
        } 
            tablefc.setFont(new Font("Arial", Font.BOLD, 12)); 
            JScrollPane scrollPane = new JScrollPane(tablefc); 
     scrollPane.setBounds(400,50,800,500); 
     scrollPane.setVisible(true); 
            fcsr.add(scrollPane, BorderLayout.CENTER); 
 
  } 
           } 
         
        }); 
 
        fcsrb2.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
             fcsr.setVisible(false); 
             mmp.setVisible(true);  
            } 
         
        }); 
 
        fcsrb4.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
  if(modelfc.getRowCount()>0){ 
  modelfc.setRowCount(0); 
  modelfc.setColumnCount(0); 
  } 
 
  } 
 }); 
 
        mmbfcds.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
 
             mmp.setVisible(false); 
             fcsr.setVisible(true);  
 
  } 
 });