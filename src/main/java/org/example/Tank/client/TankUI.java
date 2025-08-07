package org.example.Tank.client;

import org.example.Tank.GameListener;
import org.example.Tank.MTank;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.DataOutputStream;

/**
 * 游戏的界面
 */
public class TankUI {
    JPanel gamePanal;
    DataOutputStream dos;
    public TankUI(DataOutputStream dos){
        this.dos = dos;
    }
    public void initUI(){
        JFrame jf = new JFrame();
        jf.setTitle("线程游戏");
        jf.setSize(1000, 1100);
        jf.setDefaultCloseOperation(3);
        jf.setLocationRelativeTo(null);
        jf.getContentPane().setBackground(Color.WHITE);

        gamePanal = new JPanel();
        jf.add(gamePanal, BorderLayout.CENTER);
        gamePanal.setBackground(Color.WHITE);
        gamePanal.setOpaque(true);

        jf.setVisible(true);
        OrderListener ol = new OrderListener(dos);
        gamePanal.addKeyListener(ol);
        gamePanal.requestFocus();
    }

}
