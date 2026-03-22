//Customer Wise Report settings... 
 
        JLabel cwr = new JLabel(); 
        cwr.setOpaque(true); 
        cwr.setBackground(new Color(10,10,10,100)); 
        Label cwrlbl; 
        JLabel cwrlbl1,cwrlbl2,cwrlbl3; 
        TextField cwrtxt1,cwrtxt2,cwrtxt3; 
        Button cwrb1,cwrb2,cwrb3,cwrb4; 
 
        cwrlbl = new Label("Customer Wise Report"); 
        cwrlbl1 = new JLabel("Customer ID :"); 
        cwrlbl2 = new JLabel("Starting Date :"); 
        cwrlbl3 = new JLabel("End Date :"); 
        cwrlbl.setFont(new Font("Arial", Font.BOLD, 18)); 
        cwrlbl1.setFont(new Font("Arial", Font.BOLD, 18)); 
        cwrlbl2.setFont(new Font("Arial", Font.BOLD, 18)); 
        cwrlbl3.setFont(new Font("Arial", Font.BOLD, 18)); 
 
 
        cwrlbl.setForeground(Color.WHITE); 
        cwrlbl.setBackground(new Color(10,10,10)); 
        cwrlbl1.setForeground(Color.WHITE); 
        cwrlbl2.setForeground(Color.WHITE); 
        cwrlbl3.setForeground(Color.WHITE); 
 
        cwrlbl.setBounds(50, 5, 310, 50); 
        cwrlbl1.setBounds(50, 65, 150, 50); 
        cwrlbl2.setBounds(50, 115, 150, 50); 
        cwrlbl3.setBounds(50, 165, 150, 50); 
 
        cwrtxt1 = new TextField(); 
        cwrtxt2 = new TextField(); 
        cwrtxt3 = new TextField(); 
        cwrtxt1.setFont(new Font("Arial", Font.BOLD, 16)); 
        cwrtxt2.setFont(new Font("Arial", Font.BOLD, 16)); 
        cwrtxt3.setFont(new Font("Arial", Font.BOLD, 16)); 
        cwrtxt1.setBounds(200, 75, 160, 30); 
        cwrtxt2.setBounds(200, 125, 160, 33); 
        cwrtxt3.setBounds(200, 175, 160, 33); 
 LocalDate dt4 = LocalDate.now(); 
        cwrtxt2.setText(dt4.toString()); 
        cwrtxt3.setText(dt4.toString()); 
        cwrb1 = new Button("Generate Table"); 
        cwrb2 = new Button("Back"); 
        cwrb3 = new Button("Export to XL"); 
        cwrb4 = new Button("Clear Table"); 
 
        cwrb1.setFont(new Font("Arial", Font.BOLD, 18)); 
        cwrb2.setFont(new Font("Arial", Font.BOLD, 18)); 
        cwrb3.setFont(new Font("Arial", Font.BOLD, 18)); 
        cwrb4.setFont(new Font("Arial", Font.BOLD, 18)); 
 
        cwrb1.setBounds(50, 230, 140, 40); 
        cwrb2.setBounds(200, 300, 140, 40); 
        cwrb3.setBounds(50, 300, 140, 40); 
        cwrb4.setBounds(200, 230, 140, 40); 
 
        cwr.add(cwrlbl); 
        cwr.add(cwrlbl1); 
        cwr.add(cwrlbl2); 
        cwr.add(cwrlbl3); 
        cwr.add(cwrtxt1); 
        cwr.add(cwrtxt2); 
        cwr.add(cwrtxt3); 
        cwr.add(cwrb1); 
        cwr.add(cwrb2); 
        cwr.add(cwrb3); 
        cwr.add(cwrb4); 
 
        cwr.setBounds(50, 100, 1200, 600); 
        cwr.setVisible(false); 
        bgl.add(cwr); 
 
 DefaultTableModel modelcw = new DefaultTableModel(); 
        JTable tablecw = new JTable(); 
 
        cwrb1.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
  if(modelcw.getRowCount()==0){ 
 
    final String URL =  "jdbc:mysql://localhost:3306/Aravind"; 
    final String USER = "root"; 
    final String PASSWORD = "Aravind2005@"; 
 
            String searchId = cwrtxt1.getText(); 
     LocalDate sd1 = LocalDate.parse(cwrtxt2.getText()); 
     LocalDate ed1 = LocalDate.parse(cwrtxt3.getText()); 
 
            Date startDate = Date.valueOf(sd1);   
            Date endDate = Date.valueOf(ed1);     
        String query = "SELECT * FROM delivery WHERE Cust_ID = ? AND Bill_Date 
BETWEEN ? AND ?"; 
 tablecw.setModel(modelcw); 
 
        // Define the column names for the JTable (change these to match your table's 
structure) 
        modelcw.addColumn("Bill No.");  
        modelcw.addColumn("Bill Date");  
        modelcw.addColumn("Customer Name"); 
        modelcw.addColumn("City"); 
        modelcw.addColumn("Order Qty"); 
        modelcw.addColumn("Delivery Qty"); 
        modelcw.addColumn("Rate"); 
        modelcw.addColumn("Amount"); 
        modelcw.addColumn("Returned Can Qty"); 
 
        try (Connection connection = DriverManager.getConnection(URL, USER, 
PASSWORD); 
             PreparedStatement statement = connection.prepareStatement(query)) { 
              
            statement.setString(1, searchId); 
            statement.setDate(2, startDate); 
            statement.setDate(3, endDate); 
 
            try (ResultSet resultSet = statement.executeQuery()) { 
 
                if (!resultSet.isBeforeFirst()) { 
                    JOptionPane.showMessageDialog(tablecw, "No data found for ID: " + 
searchId + " in the selected date range."); 
                }  
                    while (resultSet.next()) { 
                        Object[] rowData = new Object[]{ 
                                resultSet.getObject("Bill_No"),  
                                resultSet.getObject("Bill_Date"),  
                                resultSet.getObject("Cust_Name"),  
                                resultSet.getObject("City"),  
                                resultSet.getObject("Order_Qty"),  
                                resultSet.getObject("Delivery_Qty"),  
                                resultSet.getObject("Rate"),  
                                resultSet.getObject("Amount"),  
                                resultSet.getObject("Can_Returned_Qty"),  
 
                        }; 
                        modelcw.addRow(rowData); 
                     
                } 
            } 
        }  
 catch (Exception e5) { 
 
            e5.printStackTrace(); 
            JOptionPane.showMessageDialog(tablecw, "Error fetching data: " + 
e5.getMessage()); 
        } 
            tablecw.setFont(new Font("Arial", Font.BOLD, 12)); 
            tablecw.setAutoResizeMode(JTable.AUTO_RESIZE_OFF); 
 
     TableColumnModel colModel2 = tablecw.getColumnModel(); 
     colModel2.getColumn(0).setPreferredWidth(50);   
     colModel2.getColumn(1).setPreferredWidth(70);   
     colModel2.getColumn(2).setPreferredWidth(200);  
     colModel2.getColumn(3).setPreferredWidth(115);  
     colModel2.getColumn(4).setPreferredWidth(60);   
     colModel2.getColumn(5).setPreferredWidth(80);  
     colModel2.getColumn(6).setPreferredWidth(40);  
     colModel2.getColumn(7).setPreferredWidth(60);  
     colModel2.getColumn(8).setPreferredWidth(120);  
 
            JScrollPane scrollPane = new JScrollPane(tablecw); 
     scrollPane.setBounds(400,250,800,300); 
     scrollPane.setVisible(true); 
            cwr.add(scrollPane, BorderLayout.CENTER); 
 
  } 
           } 
         
        }); 
 
        cwrb2.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
             cwr.setVisible(false); 
             mmp.setVisible(true);  
            } 
         
        }); 
 
        cwrb3.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
   String fileName = "CustomerWise_Report.csv"; 
 
        try (FileWriter csv = new FileWriter(fileName)) { 
            // Write column headers 
            for (int i = 0; i < tablecw.getColumnCount(); i++) { 
                csv.write(tablecw.getColumnName(i) + (i < tablecw.getColumnCount() - 1 ? "," 
: "")); 
            } 
            csv.write("\n"); 
            // Write rows 
            for (int row = 0; row < tablecw.getRowCount(); row++) { 
                for (int col = 0; col < tablecw.getColumnCount(); col++) { 
                    Object value = tablecw.getValueAt(row, col); 
                    csv.write((value != null ? value.toString() : "") + (col < 
tablecw.getColumnCount() - 1 ? "," : "")); 
                } 
                csv.write("\n"); 
            } 
                 JOptionPane.showMessageDialog(null,"File - CustomerWise_Report.csv - 
exported"); 
        } catch (IOException ex) { 
            ex.printStackTrace(); 
        } 
 
            } 
         
        }); 
 
        cwrb4.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
                cwrtxt1.setText(""); 
  if(modelcw.getRowCount()>0){ 
  modelcw.setRowCount(0); 
  modelcw.setColumnCount(0); 
  } 
 
  } 
 }); 