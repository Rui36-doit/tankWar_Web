package org.example.Tank;

import javax.swing.*;
import java.awt.*;

public class Gif {
    Image[] images = new Image[3];
    int number = 0;
    public Gif (){
        //加载图片
        for(int i = 0; i < 3; i++){
            images[i] = new ImageIcon("image//boom" + (i + 1) + ".png").getImage();
        }
    }
    public void drawboom(int x, int y, Graphics g){
        if(number < 3) {
            int index = number % 3;
            g.drawImage(images[index], x, y, 100, 100, null);
            number++;
        }
    }
}
