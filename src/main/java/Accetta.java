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
                new GestisciClient(client, s).start();
            }
        }catch(IOException e){
            System.out.println("problemi con i socket");
        }
    }

}
