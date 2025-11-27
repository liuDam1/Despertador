package es.etg.psp.espertador;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
abstract class Persona extends Thread {
    protected String nombre;
    
    private static final String MSG_LEVANTADO = " se ha levantado después de ";
    private static final String MSG_INTERRUMPIDO = " fue interrumpido/a mientras se levantaba";
    private static final String SEGUNDOS = " segundos";
    private static final int NUMERO = 1000;
    
    @Override
    public void run() {
        int tiempo = (int) (Math.random() * 8) + 3;
        
        try {
            Thread.sleep(tiempo * NUMERO);
            
            System.out.println(nombre + MSG_LEVANTADO + tiempo + SEGUNDOS);
            
        } catch (InterruptedException e) {
            System.out.println(nombre + MSG_INTERRUMPIDO);
        }
    }
}
