package es.etg.psp.espertador;

public class Main {
    public static void main(String[] args) {
        Persona madre1 = new Madre("Madre Ana");
        Persona madre2 = new Madre("Madre María");
        Persona hija = new Hija("Hija Laura");
        Persona hijo = new Hijo("Hijo Juan");
    
        
        madre1.start();
        madre2.start(); 
        hija.start();
        hijo.start();
    }
}
