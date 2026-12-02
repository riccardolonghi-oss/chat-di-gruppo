
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;

public class GestisciClient extends Thread{
    private Socket client;
    private ArrayList<Socket> s;

    public GestisciClient(Socket client, ArrayList<Socket> s) {
        this.client = client;
        this.s = s;
    }
    
    @Override
    public void run() {
        try {
            ObjectInputStream in = new ObjectInputStream(client.getInputStream());
            while (true) {
                Messaggio m = (Messaggio) in.readObject();
                synchronized (s) {
                    for (Socket sk : s) {
                        ObjectOutputStream out = new ObjectOutputStream(sk.getOutputStream());
                        out.writeObject(m);
                        out.flush();
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("client disconnesso");
        }
    }
    
}
