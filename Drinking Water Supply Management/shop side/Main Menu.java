//Main Menu settings... 

JLabel mpg = new JLabel(); 
mpg.setOpaque(true); 
mpg.setBackground(new Color(0,40,0,200)); 
JLabel mpgtl1,mpgtl2; 
JButton mpgb1,mpgb2,mpgbe; 
mpgtl1 = new JLabel("Grace - Customers Portal"); 
mpgtl2 = new JLabel("Welcomes You"); 
mpgtl1.setFont(new Font("Arial", Font.BOLD, 26)); 
mpgtl2.setFont(new Font("Arial", Font.BOLD, 26)); 
mpgtl1.setForeground(Color.WHITE); 
mpgtl2.setForeground(Color.WHITE); 
mpgtl1.setBounds(45, 5, 350, 50); 
mpgtl2.setBounds(100, 30, 350, 50); 
mpgb1 = new JButton("Existing Customer"); 
mpgb2 = new JButton("New Customer"); 
mpgbe = new JButton("Exit"); 
mpgb1.setFont(new Font("Arial", Font.BOLD, 20)); 
mpgb2.setFont(new Font("Arial", Font.BOLD, 20)); 
mpgbe.setFont(new Font("Arial", Font.BOLD, 20)); 
mpgb1.setBounds(80, 200, 220, 35); 
mpgb2.setBounds(80, 260, 220, 35); 
21 
mpgbe.setBounds(80, 320, 220, 35); 
mpg.add(mpgtl1); 
mpg.add(mpgtl2); 
mpg.add(mpgb1); 
mpg.add(mpgb2); 
mpg.add(mpgbe); 
mpg.setBounds(1, 1, 400, 650); 
mpg.setVisible(true); 
bgimage.add(mpg); 
bgimage.setVisible(true); 
cfrm.add(bgimage); 
cfrm.setSize(400,650);  
cfrm.setLocationRelativeTo(null); 

//Login Menu settings... 

JLabel exlab = new JLabel();       
exlab.setOpaque(true); 
exlab.setBackground(new Color(0,40,0,200)); 

