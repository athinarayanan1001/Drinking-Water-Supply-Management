//Login Menu settings... 

JLabel exlab = new JLabel();       
exlab.setOpaque(true); 
exlab.setBackground(new Color(0,40,0,200)); 

//login menu to place order 

JLabel uname1=new JLabel("User Name:"); 
JLabel passwd=new JLabel("Password:"); 
JTextField unametxt=new JTextField(); 
TextField pwdtxt=new TextField(); 
pwdtxt.setEchoChar('*'); 
JButton login=new JButton("Login"); 
JButton back1=new JButton("Back"); 
uname1.setFont(new Font("Arial", Font.BOLD, 18)); 
passwd.setFont(new Font("Arial", Font.BOLD, 18)); 
unametxt.setFont(new Font("Arial", Font.BOLD, 16)); 
pwdtxt.setFont(new Font("Arial", Font.BOLD, 16)); 
login.setFont(new Font("Arial", Font.BOLD, 20)); 
back1.setFont(new Font("Arial", Font.BOLD, 20)); 
login.setBounds(85, 390, 100, 35); 
back1.setBounds(215, 390, 100, 35); 
uname1.setForeground(Color.WHITE); 
passwd.setForeground(Color.WHITE); 
uname1.setBounds(50,205,120,100); 
passwd.setBounds(50,245,120,100); 
unametxt.setBounds(180,235,160,30); 
pwdtxt.setBounds(180,285,160,30); 
exlab.add(uname1); 
exlab.add(passwd); 
exlab.add(unametxt); 
exlab.add(pwdtxt); 
exlab.add(login); 
exlab.add(back1); 
22 
exlab.setBounds(1, 1, 400, 650); 

