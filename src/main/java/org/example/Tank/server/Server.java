package org.example.Tank.server;

import org.example.Tank.Bullet;
import org.example.Tank.MTank;
import org.example.Tank.TankThread;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

/**
 * 服务器
 */
public class Server {
    int port;
    ServerSocket serverSocket;
    ArrayList<ClientHandler> clients;
    //ArrayList<Bullet> bullets = new ArrayList<>();
    public static int[][] map;
    public Server(int port){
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
        try {
            this.port = port;
            this.serverSocket = new ServerSocket(port);
            clients = new ArrayList<>();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 登录的用户
     */
    public void listenClient(){
        GameThread gameThread = new GameThread();
        Thread t = new Thread(gameThread);
        checkBullets();
        t.start();
        while (true){
            try {
                Socket socket = serverSocket.accept();
                System.out.println("有用户连接");
                InputStream is = socket.getInputStream();
                OutputStream os = socket.getOutputStream();
                DataInputStream dis = new DataInputStream(is);
                DataOutputStream dos = new DataOutputStream(os);
                System.out.println("输入流初始化完成");
                String name = dis.readUTF();
                System.out.println("客户端的名字是"+name);
                //返回1表示登录成功
                dos.writeInt(1);
                dos.flush();
                MTank tank = new MTank(410, 700, map, name);
                tank.setDiration(1);
                GameThread.tanks.add(tank);
                ClientHandler clientHandler = new ClientHandler(socket, dis, dos, name, tank);
                clientHandler.listenOrder();
                clientHandler.sendDate();
                clients.add(clientHandler);
                System.out.println("创建客户端成功");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void checkBullets(){
        Thread t = new Thread(){
            @Override
            public void run() {
                while (true) {
                    synchronized (GameThread.bullets) {
                        /*int i = 0;
                        Bullet bullet;
                        while (i < GameThread.bullets.size()){
                            bullet = GameThread.bullets.get(i);
                            i++;
                            if(!bullet.isVisble){
                                GameThread.bullets.remove(i);
                                System.out.println("清除一个");
                                i--;
                            }
                        }*/
                        for(int i = 0; i < GameThread.bullets.size(); i++){
                            Bullet bullet = GameThread.bullets.get(i);
                            if(!bullet.isVisble){
                                GameThread.bullets.remove(i);
                                System.out.println("移除一个");
                            }
                        }
                    }
                }
            }
        };
        t.start();
    }

    public static void main(String[] args) {
        Server server = new Server(6666);
        //启动游戏线程
        server.listenClient();
    }

}
