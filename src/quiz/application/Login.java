package quiz.application;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Login extends JFrame implements ActionListener{
    JTextField tfname;
    JButton rules, back;
    Login(){
        setLayout(null);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/login.jpeg"));
        JLabel image= new JLabel(i1);
        image.setBounds(0, 0, 600, 500);
        add(image);
        
        JLabel handling= new JLabel("Simple Minds");
        handling.setFont(new Font("Segoe Script", Font.BOLD, 40));
        handling.setForeground(Color.BLUE);
        handling.setBounds(750, 60, 300, 45);
        add(handling);
        
        JLabel name= new JLabel("Enter Your Full Name");
        name.setFont(new Font("Mongolian Baiti", Font.BOLD, 18));
        name.setForeground(Color.BLUE);
        name.setBounds(810, 150, 300, 20);
        add(name);
        
        tfname =new JTextField();
        tfname.setBounds(750,200,300,25);
        tfname.setFont(new Font("Times New Roman", Font.BOLD, 17));
        add(tfname);
        
        rules=new JButton("Rules");
        rules.setBounds(750, 270, 120, 25);
        rules.setBackground(new Color(30,144,254));
        rules.setForeground(Color.WHITE);
        rules.addActionListener(this);
        add(rules);
        
        back=new JButton("Back");
        back.setBounds(930, 270, 120, 25);
        back.setBackground(new Color(30,144,254));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);
        
        getContentPane().setBackground(Color.WHITE);
        setSize(1200,500);
        setLocation(200,150);
        setVisible(true);
        
       
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()== rules){
            String name=tfname.getText();
            setVisible(false);
            new Rules(name);
        }else if(ae.getSource()== back){
            setVisible(false);
        }
    }
    public static void main(String args[]){
        new Login();
    }
}
