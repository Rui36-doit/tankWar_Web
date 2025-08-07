package org.example.Tank;

import org.example.Tank.server.Server;

import javax.swing.*;
import java.awt.*;

public class Bullet extends ObjectMove {
    public int location;
    public boolean isVisble = true;
    public Bullet(int x, int y, int diration, int location){
        super();
        setImage(new ImageIcon("image//img.png"));
        setX(x);
        setY(y);
        setSize(30);
        setDiration(diration);
        if(diration == 1){
            setSpeedx(-10);
        }else if(diration == 2){
            setSpeedx(10);
        }else if(diration == 3){
            setSpeedy(-10);
        } else if (diration == 4) {
            setSpeedy(10);
        }
    }

    public void check(){
        if (collision(getX(), getY())) {
            //TankThread.bulletslist.remove(location);
            isVisble = false;
        }

    }

    /**
     * 子弹移动
     */
    public void move(){
        int nextx = getX() + getSpeedx();
        int nexty = getY() + getSpeedy();
        //System.out.println("速度是" + getSpeedx());
        boolean falg = collision(nextx, nexty);
        if(!falg){
            isVisble = true;
        }
        setX(nextx);
        setY(nexty);
    }

    public void drawBullet(Graphics g){
        g.drawImage(getImage().getImage(), getX(), getY(), getSize(), getSize(), null);
    }

    /**
     * 判断是否碰撞
     * @param x
     * @param y
     * @return
     */
    //碰撞测试
    public boolean collision(int x, int y){
        int mapx = x / 100;
        int mapy = y / 100;
        int endx = (x + getSize() - 1) / 100;
        int endy = (y + getSize() - 1) / 100;

        //边界判断
        if(y <= 0 || y + getSize() >= 1000){
            return true;
        }
        if(x <= 0 || x + getSize() >= 1000 ){
            return true;
        }


        for(int i = mapx; i <= endx; i++){
            for(int j = mapy; j <= endy; j++){
                if(Server.map[j][i] == 1 || Server.map[j][i] == 2){
                    return true;
                }
            }
        }
        return false;
    }
}
