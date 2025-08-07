package org.example.Tank;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MTank extends ObjectMove {
    public String user;
    //存储图片
    public ImageIcon[] images = new ImageIcon[4];
    public int[][] map;
    public int mapx1;
    public int mapy1;
    public int mapx2;
    public int mapy2;
    public boolean isNew;
    public boolean isBreak;

    public MTank(int x, int y, int[][] map, String user){
        super();
        this.map = map;
        setSize(80);
        setDiration(3);
        setX(x);
        setY(y);
        this.user = user;
        //加载图片
        for(int i = 0; i < 4; i++){
            images[i] = new ImageIcon("image//" + (i + 1) + ".png");
            System.out.println(user + "加载图片完成");
        }
        setImage(images[0]);
        this.isNew = true;
        this.isBreak = false;
    }

    //移动
    public void move(){
        int nextx = getX() + getSpeedx();
        int nexty = getY() + getSpeedy();
        //System.out.println("速度是" + getSpeedx());
        boolean falg = collision(nextx, nexty);
        //System.out.println(falg);
        if(!falg){
            setX(nextx);
            setY(nexty);
        }
    }

    //绘画坦克
    public void drawTank(Graphics g){
        switch (getDiration()){
            case 1:
                g.drawImage(images[0].getImage(), getX(), getY(), getSize(), getSize(), null);
                setImage(images[0]);
                mapx1 = getX() / 100;
                mapy1 = getY() / 100;
                mapx2 = mapx1;
                mapy2 = (getY() + getSize() - 1) / 100;
                break;
            case 2:
                g.drawImage(images[1].getImage(), getX(), getY(), getSize(), getSize(), null);
                setImage(images[1]);
                mapx1 = (getX() + getSize() - 1) / 100;
                mapy1 = getY() / 100;
                mapx2 = mapx1;
                mapy2 = (getY() + getSize() - 1) / 100;
                break;
            case 3:
                g.drawImage(images[2].getImage(), getX(), getY(), getSize(), getSize(), null);
                setImage(images[2]);
                mapx1 = getX() / 100;
                mapy1 = getY() / 100;
                mapx2 = (getX() + getSize() - 1) / 100;
                mapy2 = mapy1;
                break;
            case 4:
                g.drawImage(images[3].getImage(), getX(), getY(), getSize(), getSize(), null);
                setImage(images[3]);
                mapx1 = getX() / 100;
                mapy1 = (getY() + getSize() - 1) / 100;
                mapx2 = (getX() + getSize() - 1) / 100;
                mapy2 = mapy1;
                break;
        }
    }

    public Bullet shout(){
            int x = 0;
            int y = 0;
            if (getDiration() == 1) {
                x = getX() - 30;
                y = getY() + 30;
            } else if (getDiration() == 2) {
                x = getX() + 100;
                y = getY() + 30;
            } else if (getDiration() == 3) {
                x = getX() + 50;
                y = getY();
            } else if (getDiration() == 4) {
                x = getX() + 50;
                y = getY() + 100;
            }
            Bullet bullet = new Bullet(x, y, getDiration(), TankThread.bulletslist.size());
            return bullet;
    }

    //碰撞测试
    public boolean collision(int x, int y){
        /*
        if(mapx1 < 0 || mapx1 > 10 || mapy1 < 0 || mapy1 > 11){
            return true;
        }
        if(mapx2 < 0 || mapx2 > 10 || mapy2 < 0 || mapy2 > 11){
            return true;
        }
        if(map[mapy1][mapx1] == 1 || map[mapy1][mapx1] == 2){
            return true;
        }
        if(map[mapy2][mapx2] == 1 || map[mapy2][mapx2] == 2){
            return true;
        }
        */
        //边界判断
        if(y <= 1 || y + getSize() >= 1000){
            return true;
        }else if(x <= 1 || x + getSize() >= 1000 ){
            return true;
        }

        int mapx = x / 100;
        int mapy = y / 100;
        int endx = (x + getSize() - 1) / 100;
        int endy = (y + getSize() - 1) / 100;

        /*
        System.out.println("mapx = " + mapx);
        System.out.println("mapy = " + mapy);
        System.out.println("endx = " + endx);
        System.out.println("endy = " + endy);
         */
        //砖块碰撞判断
        for(int i = mapx; i <= endx; i++){
            for(int j = mapy; j <= endy; j++){
                if(map[j][i] == 1 || map[j][i] == 2){
                    return true;
                }
            }
        }


        return false;
    }

    /**
     *
     * @param bullets
     * @return
     */
    public boolean isAttact(ArrayList<Bullet> bullets){
        for(int i = 0; i < bullets.size(); i++){
            Bullet bullet = bullets.get(i);
            if(bullet.isVisble){
                if(checkbullect(bullet)){
                    bullet.isVisble = false;
                    isBreak = true;
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * 判断子弹是否发生碰撞
     * @param bullet
     * @return
     */
    public boolean checkbullect(Bullet bullet){
        if((bullet.getX() > getX() && bullet.getX() < getX() + getSize()) && (bullet.getY() > getY() && bullet.getY() < getY() + getSize())){
            return true;
        }
        return false;
    }
}
