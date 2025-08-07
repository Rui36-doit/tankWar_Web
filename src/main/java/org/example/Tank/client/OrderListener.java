package org.example.Tank.client;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.BufferedWriter;
import java.io.DataOutputStream;
import java.io.IOException;

public class OrderListener implements KeyListener {
    DataOutputStream dos;
    public OrderListener(DataOutputStream dos){
        this.dos = dos;
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    /**
     * 传递指令给服务器
     * @param e the event to be processed
     */
    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        try {
            switch (key){
                case KeyEvent.VK_A:
                    dos.writeInt(1);
                    break;
                case KeyEvent.VK_D:
                    dos.writeInt(2);
                    break;
                case KeyEvent.VK_W:
                    dos.writeInt(3);
                    break;
                case KeyEvent.VK_S:
                    dos.writeInt(4);
                    break;
                case KeyEvent.VK_J:
                    dos.writeInt(6);
                    System.out.println("J");
                    break;
            }
            dos.flush();
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        try {
            dos.writeInt(5);
            dos.flush();
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }
}
