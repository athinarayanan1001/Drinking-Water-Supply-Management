 //New User Creation Menu settings... 
        JLabel Nuc = new JLabel(); 
        Nuc.setOpaque(true); 
        Nuc.setBackground(new Color(10,10,10,100)); 
        Label Nuclbl; 
        JLabel Nuclbl1,Nuclbl2; 
        TextField Nuctxt1,Nuctxt2; 
        Button Nucb1,Nucb2; 
        Nuclbl = new Label("   Enter New User details here..."); 
        Nuclbl1 = new JLabel("User Name :"); 
        Nuclbl2 = new JLabel("Pass Word :"); 
        Nuclbl.setFont(new Font("Arial", Font.BOLD, 18)); 
        Nuclbl1.setFont(new Font("Arial", Font.BOLD, 18)); 
        Nuclbl2.setFont(new Font("Arial", Font.BOLD, 18)); 
        Nuclbl.setForeground(Color.WHITE); 
        Nuclbl.setBackground(new Color(10,10,10)); 
        Nuclbl1.setForeground(Color.WHITE);  
 
        Nuclbl2.setForeground(Color.WHITE); 
        Nuclbl.setBounds(50, 5, 300, 50); 
        Nuclbl1.setBounds(50, 65, 120, 50); 
        Nuclbl2.setBounds(50, 115, 120, 50); 
        Nuctxt1 = new TextField(); 
        Nuctxt1.setFont(new Font("Arial", Font.BOLD, 16)); 
        Nuctxt2 = new TextField(); 
        Nuctxt2.setEchoChar('*'); 
        Nuctxt1.setBounds(170, 75, 190, 30); 
        Nuctxt2.setBounds(170, 125, 190, 33); 
        Nucb1 = new Button("Save"); 
        Nucb2 = new Button("Back"); 
        Nucb1.setFont(new Font("Arial", Font.BOLD, 18)); 
        Nucb2.setFont(new Font("Arial", Font.BOLD, 18)); 
        Nucb1.setBounds(80, 205, 100, 50); 
        Nucb2.setBounds(230, 205, 100, 50); 
        Nuc.add(Nuclbl); 
        Nuc.add(Nuclbl1); 
        Nuc.add(Nuclbl2); 
        Nuc.add(Nuctxt1); 
        Nuc.add(Nuctxt2); 
        Nuc.add(Nucb1); 
        Nuc.add(Nucb2); 
        Nuc.setBounds(50, 100, 400, 300); 
        Nuc.setVisible(false); 
        bgl.add(Nuc); 
        // Button Action Area.... 
        Nucb1.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
             final String DB_URL = "jdbc:mysql://localhost:3306/Aravind"; 
             final String USER="root"; 
             final String PASS="Aravind2005@"; 
             Connection conn = null; 
             final String d_userid=Nuctxt1.getText(); 
             final String d_password=Nuctxt2.getText();  
             try 
             { 
             conn = DriverManager.getConnection(DB_URL,USER,PASS); 
             String q="insert into users values(?,?)"; 
             PreparedStatement stmt = conn.prepareStatement(q); 
             stmt.setString(1,d_userid); 
             stmt.setString(2,d_password);               
             int rows = stmt.executeUpdate(); 
             if (rows == 1){ 
             JOptionPane.showMessageDialog(null,"Inserted Successfully!"); 
              }  
             else 
              { 
                   JOptionPane.showMessageDialog(null,"Not Inserted!"); 

 
              }        
             } 
             catch(Exception e1) 
             {  
                System.out.println(e1);     
             } 
            } 
        }); 
        Nucb2.addActionListener(new ActionListener() { 
            public void actionPerformed(ActionEvent e){ 
             Nuctxt1.setText(""); 
             Nuc.setVisible(false); 
             mmp.setVisible(true);  
            } 
        }); 
