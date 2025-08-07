package org.example.Tank.server;

import org.example.Tank.Bullet;
import org.example.Tank.GameListener;
import org.example.Tank.MTank;
import org.example.Tank.TankThread;

import java.awt.event.KeyEvent;
import java.io.*;
import java.net.Socket;
import java.util.ArrayList;

/**
 * 监听,广播客户端的线程类
 */
public class ClientHandler {
    Socket socket;
    DataInputStream dis;
    DataOutputStream dos;
    String name;
    MTank tank;
    public ClientHandler(Socket socket, DataInputStream dis, DataOutputStream dos, String name, MTank tank){
        this.socket = socket;
        this.dis = dis;
        this.dos = dos;
        this.name = name;
        this.tank = tank;
    }

    /**
     * 监听客户端的指令
     * 1 左
     * 2 右
     * 3 上
     * 4 下
     * 5 停止
     * 6 开火
     * @return
     */
    public void listenOrder(){
        Thread t = new Thread(){
            @Override
            public void run() {
                try {
                    while (true){
                        int order = dis.readInt();
                        switch (order){
                            case 1:
                                tank.setDiration(1);
                                tank.setSpeedx(-6);
                                tank.setSpeedy(0);
                                break;
                            case 2:
                                tank.setDiration(2);
                                tank.setSpeedx(6);
                                tank.setSpeedy(0);
                                break;
                            case 3:
                                tank.setDiration(3);
                                tank.setSpeedx(0);
                                tank.setSpeedy(-6);
                                break;
                            case 4:
                                tank.setDiration(4);
                                tank.setSpeedx(0);
                                tank.setSpeedy(6);
                                break;
                            case 5:
                                tank.setSpeedx(0);
                                tank.setSpeedy(0);
                                break;
                            case 6:
                                synchronized (GameThread.bullets){
                                    GameThread.bullets.add(tank.shout());
                                }
                                System.out.println(GameThread.bullets.size());
                                break;
                        }
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        };
        t.start();
    }

    /**
     * 向客户端发送数据
     */
    public void sendDate(){
        Thread t = new Thread(){
            @Override
            public void run() {
                while (true){
                    try {
                        Thread.sleep(30);
                        //写回坦克的坐标
                        synchronized (GameThread.tanks) {
                            dos.writeInt(GameThread.tanks.size());
                            //System.out.println("坦克数量" + GameThread.tanks.size());
                            for(int i = 0; i < GameThread.tanks.size(); i++){
                                MTank tank = GameThread.tanks.get(i);
                                int x = tank.getX();
                                dos.writeInt(x);
                                int y = tank.getY();
                                dos.writeInt(y);
                                dos.writeInt(tank.getDiration());
                                dos.writeUTF(tank.user);
                                dos.writeBoolean(tank.isNew);
                                //System.out.println("发出的isNew是" + tank.isNew);
                                dos.writeBoolean(tank.isBreak);
                                tank.isNew = false;
                                dos.flush();
                            }
                        }
                        //写回子弹的坐标
                        synchronized (GameThread.bullets){
                            int size = GameThread.bullets.size();
                            dos.writeInt(size);
                            for(int i = 0; i < size; i++){
                                Bullet bullet = GameThread.bullets.get(i);
                                int x = bullet.getX();
                                dos.writeInt(x);
                                int y = bullet.getY();
                                dos.writeInt(y);
                                int direction = bullet.getDiration();
                                dos.writeInt(direction);
                                dos.writeBoolean(bullet.isVisble);
                                dos.flush();
                            }
                        }
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        };
        t.start();
    }

}
