 //Order Status Report settings... 
 
JLabel osr = new JLabel(); 
osr.setOpaque(true); 
osr.setBackground(new Color(0,40,0,200)); 
JLabel osrlbl,osrlbl2,osrlbl3,osrlbl4,osrlbl5; 
JTextField osrtxt2,osrtxt3; 
Button osrb1,osrb2,osrb3; 
 
osrlbl = new JLabel("Order Status"); 
osrlbl2 = new JLabel("Starting Date :"); 
osrlbl3 = new JLabel("End Date :"); 
osrlbl4 = new JLabel("Status-Order Delivered"); 
osrlbl5 = new JLabel("Status-Order Pending"); 
osrlbl.setFont(new Font("Arial", Font.BOLD, 18)); 
osrlbl2.setFont(new Font("Arial", Font.BOLD, 18)); 
osrlbl3.setFont(new Font("Arial", Font.BOLD, 18)); 
osrlbl4.setFont(new Font("Arial", Font.BOLD, 18)); 
osrlbl5.setFont(new Font("Arial", Font.BOLD, 18)); 
osrlbl.setForeground(Color.WHITE); 
//osrlbl.setBackground(new Color(10,10,10)); 
osrlbl2.setForeground(Color.WHITE); 
osrlbl3.setForeground(Color.WHITE); 
osrlbl4.setForeground(Color.WHITE); 
osrlbl5.setForeground(Color.WHITE); 
osrlbl.setBounds(150, 50, 130, 50); 
osrlbl2.setBounds(50, 115, 150, 30); 
osrlbl3.setBounds(50, 145, 150, 30); 
osrlbl4.setBounds(95, 260, 250, 30); 
osrlbl5.setBounds(100, 405, 250, 30); 
osrtxt2 = new JTextField(); 
osrtxt3 = new JTextField(); 
osrtxt2.setFont(new Font("Arial", Font.BOLD, 16)); 
osrtxt3.setFont(new Font("Arial", Font.BOLD, 16)); 
osrtxt2.setBounds(230, 115, 100, 25); 
osrtxt3.setBounds(230, 155, 100, 25); 
LocalDate dtf1 = LocalDate.now(); 
osrtxt2.setText(dtf1.toString()); 
osrtxt3.setText(dtf1.toString()); 
osrb1 = new Button("Submit"); 
osrb2 = new Button("Back"); 
osrb3 = new Button("Clear"); 
osrb1.setFont(new Font("Arial", Font.BOLD, 18)); 
osrb2.setFont(new Font("Arial", Font.BOLD, 18)); 
osrb3.setFont(new Font("Arial", Font.BOLD, 18)); 
osrb1.setBounds(50, 200, 80, 30); 
osrb2.setBounds(150, 200, 80, 30); 
osrb3.setBounds(250, 200, 80, 30); 
osr.add(osrlbl); 
osr.add(osrlbl2); 
osr.add(osrlbl3); 
osr.add(osrlbl4); 
osr.add(osrlbl5); 
osr.add(osrtxt2); 
osr.add(osrtxt3); 
osr.add(osrb1); 
41 
 
42 
 
        osr.add(osrb2); 
        osr.add(osrb3); 
        //osr.setBounds(1, 1, 400, 650); 
        osr.setVisible(false); 
 bgimage.add(osr); 
 
 ordsta.addActionListener(new ActionListener() { 
           
            public void actionPerformed(ActionEvent e){ 
 
  try{ 
                   String url="jdbc:mysql://localhost:3306/Athi"; 
                   String uname="root"; 
                   String passwd="Athi1001@"; 
                   String name1 = unametxt.getText(); 
     String temp="'"+name1+"'"; 
     Connection con2=DriverManager.getConnection(url,uname,passwd); 
     String query="select id from customers where username="+temp; 
            Statement pst2=con2.createStatement(); 
                   ResultSet rs1=pst2.executeQuery(query); 
                   rs1.next(); 
                   String cid1=rs1.getString(1); 
            JLabel Un = new JLabel ("Welcome Mr/Ms."+name1); 
     JLabel Uid = new JLabel ("Customer ID:"+cid1); 
            Un.setFont(new Font("Arial", Font.BOLD, 18)); 
            Uid.setFont(new Font("Arial", Font.BOLD, 18)); 
            Un.setForeground(Color.WHITE); 
            Uid.setForeground(Color.WHITE); 
     Un.setBounds(1,1,250,30); 
     Uid.setBounds(1,25,250,30); 
     osr.add(Un); 
     osr.add(Uid); 
   }  
                   catch(Exception ex) 
                   { 
                      System.out.println(ex); 
                   } 
    cfrm.add(bgimage); 
    bgimage.setBounds(1, 1, 400, 650); 
    bgimage.add(osr);  
    osr.setBounds(1, 1, 400, 650);  
    bgimage.setVisible(true);  
    osr.setVisible(true); 
                  ordlab.setVisible(false);  
            } 
 
43 
 
  }); 
        osrb2.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
    bgimage.setBounds(1, 1, 400, 650); 
    bgimage.add(ordlab);  
                ordlab.setVisible(true);  
    bgimage.setVisible(true);                
                  osr.setVisible(false); 
            } 
         
        }); 
 
 
        cfrm.setVisible(true); 
 
 DefaultTableModel modelos1 = new DefaultTableModel(); 
        JTable tableos1 = new JTable(); 
 DefaultTableModel modelos2 = new DefaultTableModel(); 
        JTable tableos2 = new JTable(); 
 
        osrb1.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
 if(modelos1.getRowCount()==0){ 
   
  try{ 
                   String url="jdbc:mysql://localhost:3306/Athi"; 
                   String uname="root"; 
                   String passwd="Athi1001@"; 
                   String name1 = unametxt.getText(); 
     String temp="'"+name1+"'"; 
     Connection con2=DriverManager.getConnection(url,uname,passwd); 
     String query="select id from customers where username="+temp; 
            Statement pst2=con2.createStatement(); 
                   ResultSet rs1=pst2.executeQuery(query); 
                   rs1.next(); 
                   String cid1=rs1.getString(1); 
 
     final String URL =  "jdbc:mysql://localhost:3306/Athi"; 
     final String USER = "root"; 
     final String PASSWORD = "Athi1001@"; 
 
      LocalDate sd1 = LocalDate.parse(osrtxt2.getText()); 
      LocalDate ed1 = LocalDate.parse(osrtxt3.getText()); 
             Date startDate = Date.valueOf(sd1);   
             Date endDate = Date.valueOf(ed1);     
 
44 
 
 
 
         String query3 = "SELECT * FROM delivery WHERE Cust_ID = ? AND 
Bill_Date BETWEEN ? AND ?"; 
  tableos1.setModel(modelos1); 
 
         // Define the column names for the JTable (change these to match your 
table's structure) 
         modelos1.addColumn("Date");  
         modelos1.addColumn("Order Qty"); 
         modelos1.addColumn("Delivery Qty"); 
 
            Connection connection = DriverManager.getConnection(URL, 
USER, PASSWORD); 
              PreparedStatement statement2 = 
connection.prepareStatement(query3); 
             statement2.setString(1, cid1); 
             statement2.setDate(2, startDate); 
             statement2.setDate(3, endDate); 
 
            ResultSet resultSet = statement2.executeQuery(); 
 
                // Check if there's data 
 
                if (!resultSet.isBeforeFirst()) { 
   modelos1.setRowCount(0); 
   modelos1.setColumnCount(0); 
                    JOptionPane.showMessageDialog(tableos1, "No data found for ID: 
" + cid1 + " in the selected date range."); 
                }  
                    while (resultSet.next()) { 
                        Object[] rowData = new Object[]{ 
                                resultSet.getObject("Bill_Date"),  
                                resultSet.getObject("Order_Qty"),  
                                resultSet.getObject("Delivery_Qty"),   
                                //resultSet.getObject("Can_Returned_Qty"),  
 
                        }; 
                        modelos1.addRow(rowData); 
                    } 
         String query4 = "SELECT * FROM orders WHERE cid = ? AND 
orderdate BETWEEN ? AND ?"; 
  tableos2.setModel(modelos2); 
 
 
45 
 
         // Define the column names for the JTable (change these to match your 
table's structure) 
         modelos2.addColumn("Date");  
         modelos2.addColumn("Order Qty"); 
         //modelos2.addColumn("Delivery Qty"); 
 
            Connection connection2 = DriverManager.getConnection(URL, 
USER, PASSWORD); 
              PreparedStatement statement3 = 
connection2.prepareStatement(query4); 
             statement3.setString(1, cid1); 
             statement3.setDate(2, startDate); 
             statement3.setDate(3, endDate); 
 
            ResultSet resultSet2 = statement3.executeQuery(); 
 
                // Check if there's data 
 
                if (!resultSet2.isBeforeFirst()) { 
   modelos2.setRowCount(0); 
   modelos2.setColumnCount(0); 
                    JOptionPane.showMessageDialog(tableos1, "No data found for ID: 
" + cid1 + " in the selected date range."); 
                }  
                    while (resultSet2.next()) { 
                        Object[] rowData2 = new Object[]{ 
                                resultSet2.getObject("orderdate"),  
                                resultSet2.getObject("orderqty"),  
 
                        }; 
                        modelos2.addRow(rowData2); 
 
                } 
            }  
  catch (Exception ec) { 
 
             ec.printStackTrace(); 
             JOptionPane.showMessageDialog(tableos1, "Error fetching data: " 
+ ec.getMessage()); 
         } 
            JScrollPane scrollPane = new JScrollPane(tableos1); 
     scrollPane.setBounds(50,285,300,100); 
     scrollPane.setVisible(true); 
            osr.add(scrollPane, BorderLayout.CENTER); 
 
JScrollPane scrollPane2 = new JScrollPane(tableos2); 
scrollPane2.setBounds(50,430,300,100); 
scrollPane2.setVisible(true); 
osr.add(scrollPane2, BorderLayout.CENTER); 
} 
}); 
} 
osrb3.addActionListener(new ActionListener() { 
public void actionPerformed(ActionEvent e){ 
modelos1.setRowCount(0); 
modelos1.setColumnCount(0); 
modelos2.setRowCount(0); 
modelos2.setColumnCount(0); 
} 
}); 
} 
}