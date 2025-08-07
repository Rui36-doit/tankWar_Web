package org.example.Tank;

import java.util.ArrayList;

public class BulletThread implements Runnable{
    public ArrayList<Bullet> bulletlist;

    public BulletThread(ArrayList<Bullet> bulletlist){
        this.bulletlist = bulletlist;
    }

    @Override
    public void run() {
        synchronized (bulletlist){
            for(int i = 0; i < bulletlist.size(); i++){
                Bullet bullet = bulletlist.get(i);
                if(!bullet.isVisble){
                    bulletlist.remove(bullet);
                }
            }
        }
    }
}
