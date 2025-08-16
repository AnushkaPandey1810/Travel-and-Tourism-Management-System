package travel.management.system;
import java.awt.Choice;
import java.awt.Color;
import java.awt.event.*;
import java.awt.Font;
import java.sql.*;
import javax.swing.*;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Scrollbar;
import java.awt.TextArea;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.border.LineBorder;

public class About extends JFrame implements ActionListener{
    About(){
        setBounds(600,200,500,550);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        
        JLabel l1 = new JLabel("ABOUT");
        l1.setBounds(200,10,100,40);
        l1.setForeground(Color.RED);
        l1.setFont(new Font("Tahoma",Font.PLAIN,20));
        add(l1);
        
        String s ="Our Travel and Tourism Management System is designed to simplify the process of planning and booking travel for users. "
                + "The project provides an all-in-one platform where users can explore destinations, view travel packages, book hotels, and "
                + "manage their itineraries efficiently.\n"
                + "\n"
                + "The system allows customers to:\n"
                + "\n"
                + "Browse and select tour packages based on their preferences.\n"
                + "\n"
                + "Book hotels and manage accommodation details easily.\n"
                + "\n"
                + "Maintain personal travel records and booking history.\n"
                + "\n"
                + "Access travel information quickly through a user-friendly interface.\n"
                + "\n"
                + "This project aims to reduce the hassle of manual bookings and make travel planning more convenient, reliable, and organized."
                + " It also benefits travel agencies by providing a digital solution for managing customer data, travel packages, and bookings effectively.";

        TextArea area = new TextArea(s,10,40,Scrollbar.VERTICAL);
        area.setEditable(false);
        area.setBounds(20,100,450,300);
        add(area);
        
        JButton back = new JButton("Back");
        back.setBounds(200,420,100,25);
        back.addActionListener(this);
        add(back);
        
        setVisible(true);
    }
    public static void main(String[] args) {
        new About();
    }
    public void actionPerformed(ActionEvent ae){
        setVisible(false);
    }
}
