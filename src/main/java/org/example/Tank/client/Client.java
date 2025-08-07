package org.example.Tank.client;

import org.example.Tank.Bullet;
import org.example.Tank.MTank;

import javax.swing.*;
import java.io.*;
import java.net.Socket;
import java.util.ArrayList;

/**
 * 客户端
 */
public class Client {
    Socket socket;
    int port;
    String name;
    String ip;
    DataOutputStream dos;
    DataInputStream dis;
    ArrayList<MTank> tanks;
    ArrayList<Bullet> bullets;

    public Client(int port, String ip){
        try {
            this.port = port;
            this.ip = ip;
            socket = new Socket(ip, port);
            OutputStream os = socket.getOutputStream();
            InputStream is = socket.getInputStream();
            dos = new DataOutputStream(os);
            dis = new DataInputStream(is);
            tanks = new ArrayList<>();
            bullets = new ArrayList<>();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 启动服务端
     */
    public void start(){
        LoginUI loginUI = new LoginUI(dis, dos);
        loginUI.loginUI();
        try {
            int is = dis.readInt();
            System.out.println("服务端的返回值是"+is);
            //开始游戏
            if(is == 1){
                loginUI.setVisible(false);
                TankUI tanksUI =  new TankUI(dos);
                tanksUI.initUI();
                DataListener dataListener = new DataListener(tanks, bullets, dos, dis);
                new Thread(dataListener).start();
                DrawThread drawThread = new DrawThread(tanksUI.gamePanal.getGraphics(), tanks, bullets);
                new Thread(drawThread).start();
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        Client client = new Client(6666, "localhost");
        client.start();
    }
}
