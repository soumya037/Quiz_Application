package quiz.application;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Rules extends JFrame implements ActionListener{
    
    JButton start,back;
    String name;
    Rules(String name){
        this.name=name;
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel handling= new JLabel("Welcome "+name+" to Simple Minds");
        handling.setFont(new Font("Segoe Script", Font.BOLD, 25));
        handling.setForeground(Color.BLUE);
        handling.setBounds(20, 20, 700, 30);
        add(handling);
        
        JLabel rules= new JLabel("Welcome "+name+" to Simple Minds");
        rules.setFont(new Font("Tahoma", Font.PLAIN, 15));
        rules.setBounds(20, 80, 700, 350);
        add(rules);
        rules.setText(
        "<html>" +
        "1. Each question must be answered within the given time limit." + "<br><br>" +
        "2. No use of mobile phones, books, or the internet during the quiz." + "<br><br>" +
        "3. Each correct answer carries specific marks, and no marks are given for unanswered questions." + "<br><br>" +
        "4. There is no negative marking for wrong answers." + "<br><br>" +
        "5. Do not talk or share answers with other participants." + "<br><br>" +
        "6. Follow the quizmaster’s instructions carefully throughout the test." + "<br><br>" +
        "7. Once submitted, answers cannot be changed." + "<br><br>" +
        "8. Be punctual — late entries may not be allowed." + "<br><br>" +
        "9. The decision of the quiz organizer/judge is final and binding." +
                
    "</html>"
    );
        
        back=new JButton("Back");
        back.setBounds(200, 500, 100, 30);
        back.setBackground(new Color(30,144,254));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);
        
        start=new JButton("Start");
        start.setBounds(500, 500, 100, 30);
        start.setBackground(new Color(30,144,254));
        start.setForeground(Color.WHITE);
        start.addActionListener(this);
        add(start);
        
        setSize(800,650);
        setLocation(350,100);
        setVisible(true);
    } 
    
     public void actionPerformed(ActionEvent ae){
        if(ae.getSource()== start){
           setVisible(false);
            new Quiz(name).setVisible(true);
        }else if(ae.getSource()== back){
            setVisible(false);
            new Login().setVisible(true);
        }
    }
    public static void main(String args[]){
        new Rules("User");
    }
}
