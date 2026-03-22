//Supplier Master Creation Menu settings... 
        JLabel mcsp = new JLabel(); 
        mcsp.setOpaque(true); 
        mcsp.setBackground(new Color(10,10,100,100)); 
        Label mcsptl; 
        JLabel mcsnl,mcsal1,mcsal2,mcsal3,mcsal4,mcsal5; 
        TextField mcsnt,mcsat1,mcsat2,mcsat3,mcsat4,mcsat5; 
        Button mcssb,mcseb; 
        mcsptl = new Label("  Master Creation - Suppliers"); 
        mcsnl = new JLabel("Supplier Name :"); 
        mcsal1 = new JLabel("Door/Flat No.:"); 
        mcsal2 = new JLabel("Area,Street Name:"); 
        mcsal3 = new JLabel("City Name:"); 
        mcsal4 = new JLabel("PIN Code:"); 
        mcsal5 = new JLabel("Contact Nos.:"); 
        mcsptl.setFont(new Font("Arial", Font.BOLD, 18)); 
        mcsptl.setBackground(new Color(10,10,10)); 
        mcsptl.setForeground(Color.WHITE); 
        mcsnl.setForeground(Color.WHITE); 
        mcsal1.setForeground(Color.WHITE); 
        mcsal2.setForeground(Color.WHITE); 
        mcsal3.setForeground(Color.WHITE); 
        mcsal4.setForeground(Color.WHITE); 
        mcsal5.setForeground(Color.WHITE); 
        mcsnl.setFont(new Font("Arial", Font.BOLD, 18)); 
        mcsal1.setFont(new Font("Arial", Font.BOLD, 18)); 
        mcsal2.setFont(new Font("Arial", Font.BOLD, 18)); 
        mcsal3.setFont(new Font("Arial", Font.BOLD, 18)); 
        mcsal4.setFont(new Font("Arial", Font.BOLD, 18)); 
        mcsal5.setFont(new Font("Arial", Font.BOLD, 18)); 
        mcsptl.setBounds(50, 20, 490, 40); 
        mcsnl.setBounds(50, 100, 170, 50); 
        mcsal1.setBounds(50, 150, 170, 50); 
        mcsal2.setBounds(50, 200, 170, 50); 
        mcsal3.setBounds(50, 250, 170, 50); 
        mcsal4.setBounds(50, 300, 170, 50); 
        mcsal5.setBounds(50, 350, 170, 50); 
        mcsnt = new TextField(); 
        mcsat1 = new TextField(); 
        mcsat2 = new TextField(); 
        mcsat3 = new TextField(); 
        mcsat4 = new TextField(); 
 
        mcsat5 = new TextField(); 
        mcsnt.setFont(new Font("Arial", Font.BOLD, 16)); 
        mcsat1.setFont(new Font("Arial", Font.BOLD, 16)); 
        mcsat2.setFont(new Font("Arial", Font.BOLD, 16)); 
        mcsat3.setFont(new Font("Arial", Font.BOLD, 16)); 
        mcsat4.setFont(new Font("Arial", Font.BOLD, 16)); 
        mcsat5.setFont(new Font("Arial", Font.BOLD, 16)); 
        mcsnt.setBounds(220, 110, 330, 35); 
        mcsat1.setBounds(220, 160, 330, 35); 
        mcsat2.setBounds(220, 210, 330, 35); 
        mcsat3.setBounds(220, 260, 330, 35); 
        mcsat4.setBounds(220, 310, 330, 35); 
        mcsat5.setBounds(220, 360, 330, 35); 
        mcssb = new Button("Save"); 
        mcseb = new Button("Back"); 
        mcssb.setFont(new Font("Arial", Font.BOLD, 18)); 
        mcseb.setFont(new Font("Arial", Font.BOLD, 18)); 
        mcssb.setBounds(150, 520, 100, 50); 
        mcseb.setBounds(300, 520, 100, 50); 
        mcsp.add(mcsptl); 
        mcsp.add(mcsnl); 
        mcsp.add(mcsal1); 
        mcsp.add(mcsal2); 
        mcsp.add(mcsal2); 
        mcsp.add(mcsal3); 
        mcsp.add(mcsal4); 
        mcsp.add(mcsal5); 
        mcsp.add(mcssb); 
        mcsp.add(mcseb); 
        mcsp.add(mcsnt); 
        mcsp.add(mcsat1); 
        mcsp.add(mcsat2); 
        mcsp.add(mcsat3); 
        mcsp.add(mcsat4); 
        mcsp.add(mcsat5); 
        mcsp.setVisible(false); 
        bgl.add(mcsp); 
     // Button Action Area.... 
        mcssb.addActionListener(new ActionListener() { 
           public void actionPerformed(ActionEvent e){ 
        String sname=mcsnt.getText(); 
        String doorno=mcsat1.getText(); 
       String aname=mcsat2.getText(); 
        String cname=mcsat3.getText(); 
        String pincode=mcsat4.getText(); 
       String phno=mcsat5.getText(); 
        String DB_URL = "jdbc:mysql://localhost:3306/Aravind"; 
        String USER="root"; 
        String PASS="Aravind2005@"; 
 
        Connection conn = null; 
        try 
         { 
               conn = DriverManager.getConnection(DB_URL,USER,PASS); 
               String query1="select max(id) from supplier"; 
               Statement st=conn.createStatement(); 
               ResultSet rs=st.executeQuery(query1); 
               rs.next(); 
               int id=rs.getInt(1); 
               id=id+1; 
              String query2="insert into supplier values(?,?,?,?,?,?,?)"; 
               PreparedStatement pst=conn.prepareStatement(query2); 
               pst.setInt(1,id); 
               pst.setString(2,sname); 
               pst.setString(3,doorno); 
              pst.setString(4,aname); 
               pst.setString(5,cname); 
               pst.setString(6,pincode); 
               pst.setString(7,phno); 
               int rows=pst.executeUpdate(); 
               if(rows==1) 
                { 
                  JOptionPane.showMessageDialog(null,"Record Inserted 
Successfully!"); 
          mcsnt.setText(""); 
          mcsat1.setText(""); 
         mcsat2.setText(""); 
          mcsat3.setText(""); 
         mcsat4.setText(""); 
          mcsat5.setText(""); 
 
                } 
                else 
                { 
                    JOptionPane.showMessageDialog(null,"Not Inserted 
Successfully!"); 
                } 
              } 
               catch(Exception e1) 
                  {  
                  System.out.println(e1);     
                   
        } 
          }); 
        mcseb.addActionListener(new ActionListener() {           
            public void actionPerformed(ActionEvent e){ 
        mcsnt.setText(""); 
        mcsat1.setText(""); 
       mcsat2.setText("");
 
        mcsat3.setText(""); 
       mcsat4.setText(""); 
        mcsat5.setText(""); 
            mcsp.setVisible(false);  
            mmp.setVisible(true);  
            } 
        }); 
     