package org.example.Tank;

import javax.swing.*;
import java.awt.*;

public class ObjectMove {
    private int x;
    private int y;
    private int speedx;
    private int speedy;
    private int size;
    private int diration; // 左1 右2 前3 后4
    private ImageIcon image;
    public ObjectMove(){

    }

    public ObjectMove(int x, int y){
        this.x = x;
        this.y = y;
    }

    public void drawmove(Graphics g){
        /*g.setColor(Color.BLACK);
        g.fillRect(x, y, size, size);*/
        if(!GameListener.stop) {
            this.move();
        }
        g.drawImage(image.getImage(), getX(), getY(), getSize(), getSize(), null);
    }

    public void move(){
        x = x + speedx;
        y = y + speedy;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getSpeedx() {
        return speedx;
    }

    public void setSpeedx(int speedx) {
        this.speedx = speedx;
    }

    public int getSpeedy() {
        return speedy;
    }

    public void setSpeedy(int speedy) {
        this.speedy = speedy;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public int getDiration() {
        return diration;
    }

    public void setDiration(int diration) {
        this.diration = diration;
    }

    public void setImage(ImageIcon image){
        this.image = image;
    }

    public ImageIcon getImage(){
        return image;
    }


}
