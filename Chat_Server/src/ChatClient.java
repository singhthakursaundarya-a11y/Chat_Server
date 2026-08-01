
import java.net.*;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import javax.swing.*;
import java.awt.*;
public class ChatClient extends JFrame implements ActionListener,Runnable {

 JLabel L1,L2;
 JTextArea ta1;
 JButton b1,b2;
 JPanel p1,inputPanel,centerPanel,ButtonPanel;
 JTextField t1;
 String name;
 
 Thread th1;
 //ServerSocket ss;
 Socket s;
 
 BufferedReader br;
 BufferedWriter bw;
 
 
 
 public ChatClient()
 {
  this.setVisible(true);
  this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  this.setSize(300,400);
  L1 = new JLabel("Name :");
  L2 = new JLabel();
  ta1 = new JTextArea(5,20);
  JScrollPane js= new JScrollPane(ta1);
  t1 = new JTextField(20);
  b1 = new JButton("Send");
  b2 = new JButton("Close");
  p1 = new JPanel();
  inputPanel= new JPanel();
  centerPanel = new JPanel();
  ButtonPanel = new JPanel();
  p1.setLayout(new BorderLayout());
  inputPanel.add(L1);inputPanel.add(L2);
  p1.add(inputPanel,"North");
  centerPanel.setLayout(new BorderLayout());
  centerPanel.add(js,"Center");
  centerPanel.add(t1,"South");
  p1.add(centerPanel,"Center");
  ButtonPanel.add(b1);ButtonPanel.add(b2);
  p1.add(ButtonPanel,"South");
  this.getContentPane().add(p1);
  
  p1.setBorder(BorderFactory.createTitledBorder("Chat Client"));
  
  Font f1 = new Font("Arial",Font.BOLD+Font.ITALIC,20);
  Color c = new Color(200,100,50);//r,g,b  max=255
  L2.setForeground(c);
  L2.setFont(f1);
  
  name = JOptionPane.showInputDialog("Enter Name");
  L2.setText(name);
  
  ta1.setEditable(false);
  b1.addActionListener(this);
  b2.addActionListener(this);
 
  //192,168,1,51
  try {
   //ss = new ServerSocket(8888);
   //s = ss.accept();// store client socket
   
   s = new Socket("192.168.1.51",8888);
   
   br = new BufferedReader(new InputStreamReader(s.getInputStream()));
   bw = new BufferedWriter(new OutputStreamWriter(s.getOutputStream()));
   bw.write("hi");
   bw.newLine();
   bw.flush();
   th1 = new Thread(this);
   th1.start();
  }
  catch(Exception e)
  {
   System.out.println(e);
  }
  
  
 }
 
 
 public void run()
 {
  for(;;)
  {
   try {
    ta1.append(br.readLine()+"\n");
   }
   catch(Exception e)
   {
    
   }
  }
 }
 
 
 public void actionPerformed (ActionEvent e)
 {
  if(e.getSource()==b1)
  {
   try {
   String msg = "User :"+name+" says--->"+t1.getText();
   bw.write(msg);
   bw.newLine();
   bw.flush();
   ta1.append(msg+"\n");
   t1.setText("");
   }
   catch(Exception e1) {}
  }
  else
  {
   System.exit(0);
  }
 }
 public static void main(String[] args) {
  new ChatClient();

 }

}
