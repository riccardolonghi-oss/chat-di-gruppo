import java.io.*;
import java.net.Socket;
import java.nio.file.Files;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class Ricevi extends Thread {

    private Socket s;
    private JTextArea area;

    public Ricevi(Socket s, JTextArea area) {
        this.s = s;
        this.area = area;
    }

    @Override
    public void run() {
        try {
            while (true) {
                // il server crea un nuovo stream a ogni invio,
                // quindi qui ne creo uno nuovo a ogni lettura
                ObjectInputStream in = new ObjectInputStream(s.getInputStream());
                Messaggio ric = (Messaggio) in.readObject();

                String riga = ric.getMittente() + ": " + ric.getMessaggio() + "\n";

                if (ric.getFile() != null) {
                    File cartella = new File("ricevuti");
                    cartella.mkdirs();
                    File salvato = new File(cartella, ric.getNome());
                    Files.write(salvato.toPath(), ric.getFile());
                    riga += "   [file ricevuto: " + salvato.getAbsolutePath() + "]\n";
                }

                String daMostrare = riga;
                SwingUtilities.invokeLater(() -> area.append(daMostrare));
            }
        } catch (Exception e) {
            SwingUtilities.invokeLater(() -> area.append("Connessione chiusa\n"));
        }
    }
}