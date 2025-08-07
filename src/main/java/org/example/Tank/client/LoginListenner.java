package org.example.Tank.client;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

/**
 * 登录界面监听器
 */
public class LoginListenner implements ActionListener {
    DataOutputStream dos;
    DataInputStream dis;
    public LoginListenner(DataInputStream dis, DataOutputStream dos){
        this.dis = dis;
        this.dos = dos;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String name = e.getActionCommand();
            System.out.println(name);
            dos.writeUTF(name);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }
}
