package org.example.Tank.client;

import org.example.Tank.Bullet;
import org.example.Tank.MTank;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

/**
 * 渲染画面线程
 */
public class DrawThread implements Runnable{
    static int bullets_size = 0;
    static int tanks_number = 0;
    Graphics g;
    int[][] map;
    ArrayList<MTank> tanks;
    ArrayList<Bullet> bullets;
    public Image[] map_images = new Image[4];
    public DrawThread(Graphics g, ArrayList<MTank> tanks, ArrayList<Bullet> bullets){
        this.g = g;
        this.tanks = tanks;
        this.bullets = bullets;
        for(int i = 0; i < 4; i++){
            map_images[i] = new ImageIcon("image//map" + (i + 1) + ".png").getImage();
        }
        map = new int[][]{{0,0,3,3,3,3,3,0,0,0,0},
                {0,0,0,0,0,0,0,0,0,0,0},
                {0,0,0,0,1,0,1,0,0,0,0},
                {0,0,0,0,2,0,2,0,0,0,0},
                {0,0,1,1,1,1,1,1,1,0,0},
                {3,3,3,0,0,0,0,0,3,3,3},
                {0,0,1,1,0,0,1,1,0,0,0},
                {0,0,0,0,0,0,0,0,0,0,0},
                {0,0,0,0,0,0,0,0,0,0,0},
                {1,1,0,2,2,2,2,2,0,1,1}
        };
    }

    /**
     * 渲染画面
     */
    @Override
    public void run() {
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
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
            drawmap(bufferG);
            //System.out.println(tanks.size());
            //画出坦克
            synchronized (tanks){
                for(int i = 0; i < tanks_number; i++){
                    MTank tank = tanks.get(i);
                    //System.out.println("方向是" + tank.getDiration());
                    tank.drawTank(bufferG);
                }
            }
            //画出子弹
            synchronized (bullets){
                for(int i = 0; i < bullets_size; i++){
                    Bullet bullet = bullets.get(i);
                    if(bullet.isVisble){
                        bullet.drawBullet(bufferG);
                    }
                }
            }
            g.drawImage(bufferedImage, 0, 0, null);
        }
    }

    /**
     * 画出地图
     * @param g
     */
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
