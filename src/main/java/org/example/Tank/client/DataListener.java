package org.example.Tank.client;

import org.example.Tank.Bullet;
import org.example.Tank.MTank;
import org.example.Tank.server.Server;

import java.io.*;
import java.util.ArrayList;

/**
 * 接受服务端传回来的数据
 */
public class DataListener implements Runnable{
    ArrayList<MTank> tanks;
    ArrayList<Bullet> bullets;
    DataOutputStream dos;
    DataInputStream dis;
    public DataListener(ArrayList<MTank> tanks, ArrayList<Bullet> bullets, DataOutputStream dos, DataInputStream dis){
        this.tanks = tanks;
        this.bullets = bullets;
        this.dos = dos;
        this.dis = dis;
    }

    /**
     * 不断获取服务端传回来的数据
     */
    @Override
    public void run() {
        while (true){
            try {
                Thread.sleep(30);
                //读取坦克的信息
                synchronized (tanks) {
                    DrawThread.tanks_number = dis.readInt();
                    for(int i = 0; i < DrawThread.tanks_number; i++){
                        int x = dis.readInt();
                        //System.out.println("x = " + x);
                        int y = dis.readInt();
                        int direction = dis.readInt();
                        //System.out.println("y = " + y);
                        String user = dis.readUTF();
                        //System.out.println("名字是" + user);
                        boolean isNew = dis.readBoolean();
                        //System.out.println("isNew = " + isNew);
                        boolean isBreak = dis.readBoolean();
                        //System.out.println("isBreak = " + isBreak);
                    if(!findTank(user)) {
                            MTank tank = new MTank(x, y, Server.map, user);
                            tank.isBreak = isBreak;
                            tank.setDiration(direction);
                            tanks.add(tank);
                        }else {
                            MTank tank = tanks.get(i);
                            tank.setX(x);
                            tank.setY(y);
                            tank.setDiration(direction);
                            tank.user = user;
                            tank.isBreak = isBreak;
                        }
                    }
                }
                //读取子弹的信息
                synchronized (bullets) {
                    DrawThread.bullets_size = dis.readInt();
                    for(int i = 0; i < DrawThread.bullets_size; i++){
                        int x = dis.readInt();
                        int y = dis.readInt();
                        int direction = dis.readInt();
                        boolean isVisible = dis.readBoolean();
                        if(i >= bullets.size()){
                            Bullet bullet = new Bullet(x, y, direction, bullets.size());
                            bullets.add(bullet);
                            bullet.isVisble = isVisible;
                        }else {
                            Bullet bullet = bullets.get(i);
                            bullet.setX(x);
                            bullet.setY(y);
                            bullet.setDiration(direction);
                            bullet.isVisble = isVisible;
                        }
                    }
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public boolean findTank(String user){
        for(int i = 0; i < tanks.size(); i++){
            MTank tank = tanks.get(i);
            if(tank.user.equals(user)){
                return true;
            }
        }
        return false;
    }
}
