/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

/**
 *
 * @author Pc di Longhi
 */

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;


public class server {

    public static void main(String[] args)throws Exception {
        
        ArrayList<Socket> s=new ArrayList<>();
        
       Accetta a=new Accetta(s);
       
       a.start();
       
    }
}
