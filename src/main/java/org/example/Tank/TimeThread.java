package org.example.Tank;

import java.util.ArrayList;
import java.util.Random;

public class TimeThread extends Thread{
    ArrayList<EnemyTank> list;
    int[][] map;
    //最大坦克数量
    int max = 20;
    public TimeThread(ArrayList<EnemyTank> list, int[][] map){
        this.list = list;
        this.map = map;
    }

    @Override
    public void run() {
        Random random = new Random();
        int num = 0;
        while(true) {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            synchronized (list) {
                if(GameListener.stop){
                    continue;
                }
                if (list.size() < 3) {
                    //添加坦克
                    EnemyTank enemyTank = new EnemyTank(num*300, 100, 4, map, 100);
                    list.add(enemyTank);
                    num++;
                    max--;
                }else{
                    //设置随机生成位置
                    num = random.nextInt(3);
                    //进入等待状态
                    try {
                        list.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }

        }
    }
}
