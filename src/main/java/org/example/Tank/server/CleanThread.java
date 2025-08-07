package org.example.Tank.server;

import org.example.Tank.Bullet;

import java.util.ArrayList;

public class CleanThread implements Runnable{
    @Override
    public void run() {
        while (true) {
            synchronized (GameThread.bullets) {
                int i = 0;
                Bullet bullet;
                while (i < GameThread.bullets.size()){
                    bullet = GameThread.bullets.get(i);
                    i++;
                    if(!bullet.isVisble){
                        GameThread.bullets.remove(i);
                        i--;
                    }
                }
            }
        }
    }
}
