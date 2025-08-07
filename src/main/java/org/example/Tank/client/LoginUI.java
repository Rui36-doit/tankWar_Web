package org.example.Tank.client;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.DataOutputStream;

/**
 * 登录界面
 */
public class LoginUI extends JFrame {
    DataInputStream dis;
    DataOutputStream dos;
    JButton jbtA;
    JButton jbtB;
    public LoginUI(DataInputStream dis, DataOutputStream dos){
        this.dis = dis;
        this.dos = dos;
    }
    public void loginUI(){
        setSize(300, 250);
        setTitle("登录界面");
        setLocale(null);
        setDefaultCloseOperation(3);
        setLayout(new FlowLayout());
        setLocation(300, 400);
        jbtA = new JButton("A");
        jbtB = new JButton("B");
        LoginListenner loginListenner = new LoginListenner(dis, dos);
        jbtA.addActionListener(loginListenner);
        jbtB.addActionListener(loginListenner);
        add(jbtA);
        add(jbtB);
        setVisible(true);
    }

}
