/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Pc di Longhi
 */
import java.io.IOException;
import java.net.Socket;
import java.net.ServerSocket;
import java.util.ArrayList;

public class Accetta extends Thread{
    
    private ServerSocket ss;
    private ArrayList<Socket> s;

    public Accetta(ArrayList<Socket> s) throws Exception{
        this.s=s;
        ss= new ServerSocket(1234);
    }
    

    @Override
    public void run() {
        
        try{
            while(true){
                Socket client = ss.accept();
                synchronized(s){
                    s.add(client);
                }
            }
        }catch(IOException e){
            System.out.println("problemi con i socket");
        }
    }

}
