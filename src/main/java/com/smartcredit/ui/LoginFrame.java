package com.smartcredit.ui;

import com.smartcredit.dao.CreditDAO;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
 private final JTextField user=new JTextField("admin",18);
 private final JPasswordField pass=new JPasswordField("admin123",18);

 public LoginFrame(){
  setTitle("SmartCredit | Login");setSize(430,340);setLocationRelativeTo(null);setDefaultCloseOperation(EXIT_ON_CLOSE);
  getContentPane().setBackground(new Color(13,31,58));
  JPanel p=new JPanel(new GridBagLayout());p.setOpaque(false);
  GridBagConstraints g=new GridBagConstraints();g.insets=new Insets(8,8,8,8);g.fill=GridBagConstraints.HORIZONTAL;

  JLabel title=new JLabel("SMARTCREDIT",SwingConstants.CENTER);title.setForeground(Color.WHITE);title.setFont(new Font("Segoe UI",Font.BOLD,26));
  g.gridx=0;g.gridy=0;g.gridwidth=2;p.add(title,g);

  JLabel sub=new JLabel("Sistem Simulasi Kredit & Pembiayaan",SwingConstants.CENTER);sub.setForeground(new Color(190,205,225));sub.setFont(new Font("Segoe UI",Font.PLAIN,12));
  g.gridy++;p.add(sub,g);

  styleField(user);styleField(pass);
  g.gridwidth=1;g.gridy++;g.gridx=0;p.add(label("Username"),g);g.gridx=1;p.add(user,g);
  g.gridy++;g.gridx=0;p.add(label("Password"),g);g.gridx=1;p.add(pass,g);

  JButton login=new JButton("MASUK"){
   @Override protected void paintComponent(Graphics g0){
    Graphics2D g2=(Graphics2D)g0.create();
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
    Color bg=getModel().isPressed()?new Color(20,92,168):getModel().isRollover()?new Color(44,134,225):new Color(28,119,210);
    g2.setColor(bg);g2.fillRoundRect(0,0,getWidth(),getHeight(),12,12);
    g2.dispose();
    super.paintComponent(g0);
   }
  };
  login.setContentAreaFilled(false);login.setOpaque(false);login.setBorderPainted(false);login.setFocusPainted(false);login.setRolloverEnabled(true);
  login.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
  login.setForeground(Color.WHITE);login.setFont(new Font("Segoe UI",Font.BOLD,13));
  login.setBorder(BorderFactory.createEmptyBorder(11,16,11,16));
  login.addActionListener(e->doLogin());
  g.gridx=0;g.gridy++;g.gridwidth=2;p.add(login,g);

  JLabel hint=new JLabel("Demo: admin / admin123",SwingConstants.CENTER);hint.setForeground(new Color(170,185,205));hint.setFont(new Font("Segoe UI",Font.PLAIN,12));
  g.gridy++;p.add(hint,g);

  add(p);getRootPane().setDefaultButton(login);
 }

 private void styleField(JTextField f){
  f.setFont(new Font("Segoe UI",Font.PLAIN,13));
  f.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(210,220,235)),BorderFactory.createEmptyBorder(5,8,5,8)));
 }

 private JLabel label(String s){JLabel l=new JLabel(s);l.setForeground(Color.WHITE);l.setFont(new Font("Segoe UI",Font.PLAIN,12));return l;}

 private void doLogin(){
  try{
   if(new CreditDAO().login(user.getText().trim(),new String(pass.getPassword()))){dispose();new MainFrame().setVisible(true);}
   else JOptionPane.showMessageDialog(this,"Username atau password salah.","Login gagal",JOptionPane.ERROR_MESSAGE);
  }catch(Exception ex){
   JOptionPane.showMessageDialog(this,"Koneksi database gagal: "+ex.getMessage()+"\nPastikan MySQL aktif dan smartcredit.sql sudah diimpor.","Database",JOptionPane.ERROR_MESSAGE);
  }
 }
}