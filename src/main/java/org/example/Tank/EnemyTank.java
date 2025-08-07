package org.example.Tank;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class EnemyTank extends ObjectMove {
    private ImageIcon[] images = new ImageIcon[4];
    int[][] map;
    public EnemyTank(){

    }
    public EnemyTank (int x, int y, int diretion, int[][] map, int size){
        setX(x);
        setY(y);
        setDiration(diretion);
        setSpeedy(5);
        this.map = map;
        setSize(size);
        //加载图片
        for(int i = 0; i < 4; i++){
            images[i] = new ImageIcon("image//" + (i + 1) + ".png");
        }
    }

    public void move(){
        int nextx = getX() + getSpeedx();
        int nexty = getY() + getSpeedy();
        boolean falg = collision(nextx, nexty);
        //System.out.println(falg);
        if(!falg){
            setX(nextx);
            setY(nexty);
        } else {
            if(getDiration() == 1){
                setDiration(2);
                setSpeedx(-getSpeedx());
            }else if(getDiration() == 2){
                setDiration(1);
                setSpeedx(-getSpeedx());
            }else if(getDiration() == 3){
                setDiration(4);
                setSpeedy(-getSpeedy());
            }else if (getDiration() == 4) {
                setDiration(3);
                setSpeedy(-getSpeedy());
            }
        }
    }

    //绘画坦克
    public void drawTank(Graphics g){
        switch (getDiration()){
            case 1:
                g.drawImage(images[0].getImage(), getX(), getY(), getSize(), getSize(), null);
                setImage(images[0]);
                break;
            case 2:
                g.drawImage(images[1].getImage(), getX(), getY(), getSize(), getSize(), null);
                setImage(images[1]);
                break;
            case 3:
                g.drawImage(images[2].getImage(), getX(), getY(), getSize(), getSize(), null);
                setImage(images[2]);
                break;
            case 4:
                g.drawImage(images[3].getImage(), getX(), getY(), getSize(), getSize(), null);
                setImage(images[3]);
                break;
        }
    }

    //碰撞测试
    public boolean collision(int x, int y){
        int mapx = x / 100;
        int mapy = y / 100;
        int endx = (x + getSize() - 1) / 100;
        int endy = (y + getSize() - 1) / 100;

        //边界判断
        /*if(y <= 0 || y + getSize() >= 1000){
            return true;
        }
        if(x <= 0 || x + getSize() >= 1000 ){
            return true;
        }
*/
        if(y == 0 || y + getSize() == 1000){
            int d = getDiration();
            if(d == 1 || d == 2){
                return false;
            }
            return true;
        }

        if(x == 0 || x + getSize() == 1000){
            int d = getDiration();
            if(d == 3 || d == 4){
                return false;
            }
            return true;
        }

        for(int i = mapx; i <= endx; i++){
            for(int j = mapy; j <= endy; j++){
                if(map[j][i] == 1 || map[j][i] == 2){
                    return true;
                }
            }
        }
        return false;
    }

    //判断子弹碰撞
    public boolean isAttact(ArrayList<Bullet> bullets){
        for(int i = 0; i < bullets.size(); i++){
            Bullet bullet = bullets.get(i);
            if(bullet.isVisble){
                if(checkbullect(bullet)){
                    bullet.isVisble = false;
                    return true;
                }
            }
        }
        return false;
    }

    public boolean checkbullect(Bullet bullet){
        if((bullet.getX() > getX() && bullet.getX() < getX() + getSize()) && (bullet.getY() > getY() && bullet.getY() < getY() + getSize())){
            return true;
        }
        return false;
    }
}
