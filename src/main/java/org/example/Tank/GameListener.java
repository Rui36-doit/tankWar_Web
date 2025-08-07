package org.example.Tank;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;

public class GameListener implements KeyListener {
    public Graphics g;
    public MTank tank;
    public TankThread tankThread;
    public BulletThread bulletThread;
    public static int[][] map;
    public ArrayList<EnemyTank> enemyTankslist = new ArrayList<>();
    //public TimeThread timeThread;
    public static boolean stop;
    public GameListener(){

    }

    public GameListener(Graphics g){
        this.g = g;
        stop = false;
        //0表示无，1表示砖，2表示墙，3表示草地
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

    public void setTank(MTank tank){
        this.tank = tank;
    }

    public void keyTyped(KeyEvent e){
        //System.out.println("type");
    }

    public void keyPressed(KeyEvent e){
        int key = e.getKeyCode();
        switch (key){
            case KeyEvent.VK_A:
                tank.setDiration(1);
                tank.setSpeedx(-6);
                tank.setSpeedy(0);
                break;
            case KeyEvent.VK_D:
                tank.setDiration(2);
                tank.setSpeedx(6);
                tank.setSpeedy(0);
                break;
            case KeyEvent.VK_W:
                tank.setDiration(3);
                tank.setSpeedx(0);
                tank.setSpeedy(-6);
                break;
            case KeyEvent.VK_S:
                tank.setDiration(4);
                tank.setSpeedx(0);
                tank.setSpeedy(6);
                break;
            case KeyEvent.VK_J:

                break;
        }
    }

    public void keyReleased(KeyEvent e){
        //System.out.println("release");
        tank.setSpeedx(0);
        tank.setSpeedy(0);
    }
}
