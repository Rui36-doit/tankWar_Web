package org.example.Tank.server;

import org.example.Tank.Bullet;
import org.example.Tank.MTank;
import java.util.ArrayList;

/**
 * 服务端游戏代码的运行线程
 */
public class GameThread implements Runnable{
    public static ArrayList<MTank> tanks = new ArrayList<>();
    public static ArrayList<Bullet> bullets = new ArrayList<>();
    public GameThread(){

    }
    /**
     * 运行游戏的过程
     */
    @Override
    public void run() {
        while (true){
            try {
                Thread.sleep(30);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            //运行子弹的流程
            synchronized (bullets) {
                for (int i = 0; i < bullets.size(); i++) {
                    Bullet bullet = bullets.get(i);
                    if(bullet.isVisble){
                        bullet.move();
                        bullet.check();
                    }
                }
            }

            //运行坦克的流程
            synchronized (tanks) {
                for (int i = 0; i < tanks.size(); i++) {
                    MTank tank = tanks.get(i);
                    tank.move();
                }
            }

        }
    }


}
