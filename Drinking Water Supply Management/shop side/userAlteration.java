//User Alteration Menu settings... 
        JLabel Ua = new JLabel(); 
        Ua.setOpaque(true); 
        Ua.setBackground(new Color(10,10,10,100)); 
        Label Ualbl,Ualb; 
        JLabel Ualbl1,Ualbl2; 
        TextField Uatxt1,Uatxt2; 
        Button Uab1,Uab2,Uab3; 
        Ualbl = new Label("   User details Alteration..."); 
        Ualb = new Label("Click in List & Press Add Button"); 
        Ualbl1 = new JLabel("User Name :"); 
        Ualbl2 = new JLabel("Pass Word :"); 
        Ualbl.setFont(new Font("Arial", Font.BOLD, 18)); 
        Ualb.setFont(new Font("Arial", Font.BOLD, 18)); 
        Ualbl1.setFont(new Font("Arial", Font.BOLD, 18)); 
        Ualbl2.setFont(new Font("Arial", Font.BOLD, 18)); 
        Ualbl.setForeground(Color.WHITE); 
        Ualbl.setBackground(new Color(10,10,10)); 
        Ualb.setForeground(Color.WHITE); 
        Ualb.setBackground(new Color(10,10,10)); 
        Ualbl1.setForeground(Color.WHITE); 
        Ualbl2.setForeground(Color.WHITE); 
        Ualbl.setBounds(50, 5, 300, 50); 
        Ualb.setBounds(380, 20, 300, 50); 
        Ualbl1.setBounds(50, 65, 120, 50); 
        Ualbl2.setBounds(50, 115, 120, 50); 
        Uatxt1 = new TextField(); 
        Uatxt2 = new TextField(); 
        Uatxt2.setEchoChar('*'); 
        Uatxt1.setBounds(170, 75, 190, 30); 
        Uatxt2.setBounds(170, 125, 190, 33); 
        Uab1 = new Button("Save"); 
        Uab2 = new Button("Back"); 
        Uab3 = new Button("Add"); 
 
        Uab1.setFont(new Font("Arial", Font.BOLD, 18)); 
        Uab2.setFont(new Font("Arial", Font.BOLD, 18)); 
        Uab3.setFont(new Font("Arial", Font.BOLD, 18)); 
        Uab1.setBounds(80, 205, 100, 50); 
        Uab2.setBounds(230, 205, 100, 50); 
        Uab3.setBounds(380, 300, 300, 35); 
        Ua.add(Ualbl); 
        Ua.add(Ualb); 
        Ua.add(Ualbl1); 
        Ua.add(Ualbl2); 
        Ua.add(Uatxt1); 
        Ua.add(Uatxt2); 
        Ua.add(Uab1); 
        Ua.add(Uab2); 
        Ua.add(Uab3); 
        Ua.setVisible(false); 
     // Button Action Area.... 
        Uab1.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
             final String DB_URL = "jdbc:mysql://localhost:3306/Aravind"; 
             final String USER="root"; 
             final String PASS="Aravind2005@"; 
             Connection conn = null; 
             final String d_userid=Uatxt1.getText(); 
             final String d_password=Uatxt2.getText(); 
             try 
             { 
             conn = DriverManager.getConnection(DB_URL,USER,PASS); 
             String q="update users set pwd = ? where username=?"; 
             PreparedStatement stmt = conn.prepareStatement(q); 
             stmt.setString(1,d_password); 
             stmt.setString(2,d_userid); 
             int rows = stmt.executeUpdate(); 
             if (rows == 1){ 
             JOptionPane.showMessageDialog(null,"Password Changed Successfully!"); 
              }  
             else 
              { 
                   JOptionPane.showMessageDialog(null,"Not Updated!"); 
              }       
             } 
             catch(Exception e1) 
             {  
                System.out.println(e1);     
             } 
            } 
         
        }); 
        mmbua.addActionListener(new ActionListener() {
 
            public void actionPerformed(ActionEvent e){ 
             mmp.setVisible(false); 
   try 
   {  
       String DB_URL = "jdbc:mysql://localhost:3306/Aravind"; 
       String USER="root"; 
       String PASS="Aravind2005@"; 
       Connection conn = null; 
       String query="SELECT USERNAME FROM USERS;"; 
       conn = DriverManager.getConnection(DB_URL,USER,PASS); 
 DefaultListModel<String> model = new DefaultListModel<>(); 
       Statement st=conn.createStatement(); 
       ResultSet rs=st.executeQuery(query); 
        JList<String> LB1=new JList<>(model); 
        LB1.setFont(new Font("Arial", Font.BOLD, 18)); 
        LB1.setBounds(380, 70, 300, 150); 
        String[] arr=new String[10]; 
       while(rs.next()) 
        { 
           String user=rs.getString("USERNAME"); 
  model.addElement(user); 
        } 
 JScrollPane JSP = new JScrollPane(); 
 JSP.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWA
YS); 
 JSP.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS); 
        JSP.setPreferredSize(new Dimension(300,150)); 
 LB1.setModel(model); 
        JSP.setViewportView(LB1); 
        JSP.setBounds(380, 70, 340, 200); 
        LB1.setLayoutOrientation(JList.VERTICAL); 
 JSP.setVisible(true); 
        Ua.add(JSP,BorderLayout.CENTER); 
        Uab3.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
            Uatxt1.setText(LB1.getSelectedValue().toString()); 
            } 
        }); 
         } 
        catch(Exception e3) 
  { 
 System.out.println(e3); 
        } 
             Ua.setBounds(50, 100, 900, 400); 
             Ua.setVisible(true);  
             bgl.add(Ua); 
 
            } 
        });  
 
        Uab2.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
             Ua.setVisible(false); 
             mmp.setVisible(true);  
            } 
         
        }); 
        