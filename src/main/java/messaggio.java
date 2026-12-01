/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Pc di Longhi
 */
import java.io.Serializable;

public class messaggio implements Serializable{
    
    private String mittente;
    private int tipo;
    private String messaggio;
    private String nome;
    private byte file[];

    public messaggio(String mittente, String messaggio) {
        this.mittente = mittente;
        this.messaggio = messaggio;
        tipo=1;
    }

    public messaggio(String mittente, String nome, byte[] file) {
        this.mittente = mittente;
        this.nome = nome;
        this.file = file;
        tipo=2;
    }

    

    public String getMittente() {
        return mittente;
    }

    public int getTipo() {
        return tipo;
    }

    public String getMessaggio() {
        return messaggio;
    }

    public String getNome() {
        return nome;
    }

    public byte[] getFile() {
        return file;
    }
    
    
    
}
