package org.example.Tank;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class TankThread implements Runnable{

    public MTank tank;
    public MTank tankB;
    public Graphics g;//窗体画布上面的画笔
    public int[][] map;
    public Image[] map_images = new Image[4];
    public ArrayList<EnemyTank> etanklist;
    public static ArrayList<Bullet> bulletslist = new ArrayList<>();
    public TankThread(){

    }

    public TankThread(MTank tank, Graphics g, int[][] map, ArrayList<EnemyTank> list){
        this.tank = tank;
        this.tankB = new MTank(100, 400, GameListener.map, "B");
        this.g = g;
        this.map = map;
        this.etanklist = list;
        for(int i = 0; i < 4; i++){
            map_images[i] = new ImageIcon("image//map" + (i + 1) + ".png").getImage();
        }
    }

    public void run(){
        //创建缓冲区图片
        BufferedImage bufferedImage = new BufferedImage(1000, 1100, BufferedImage.TYPE_INT_RGB);
        //获取缓冲图片上的画笔
        Graphics bufferG = bufferedImage.getGraphics();
        while (true){
            try {
                Thread.sleep(30);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            //绘制地图
            drawmap(bufferG);
            //绘制我方坦克
            tank.drawTank(bufferG);
            tank.drawmove(bufferG);
            tankB.drawTank(bufferG);
            tankB.drawmove(bufferG);
            //gif.drawboom(0, 0, bufferG);
            //绘制敌方坦克
            /*for (int i = 0; i < etanklist.size(); i++) {
                EnemyTank etank = etanklist.get(i);
                etank.drawTank(bufferG);
                etank.drawmove(bufferG);
            }*/
            //绘制子弹
            synchronized (bulletslist) {
                for (int i = 0; i < bulletslist.size(); i++) {
                    Bullet bullet = bulletslist.get(i);
                    if(bullet.isVisble){
                    bullet.drawmove(bufferG);
                    bullet.check();
                    }
                }
            }
            //判断子弹是否和坦克发生碰撞
            tank.isAttact(bulletslist);
            tankB.isAttact(bulletslist);
            //绘画缓冲图片
            g.drawImage(bufferedImage, 0, 0, null);
        }
    }

    public void drawmap(Graphics g){
        for(int i = 0; i < map.length; i++){
            for(int j = 0; j < map[0].length; j++){
                if(map[i][j] == 1){
                    g.drawImage(map_images[0], j*100, i*100, 100, 100, null);
                } else if (map[i][j] == 2) {
                    g.drawImage(map_images[1], j*100, i*100, 100, 100, null);
                } else if (map[i][j] == 3) {
                    g.drawImage(map_images[2], j*100, i*100, 100, 100, null);
                } else if(map[i][j] == 0){
                    g.setColor(Color.BLACK);
                    g.fillRect(j*100, i*100, 100, 100);
                }
            }
        }
    }
}
