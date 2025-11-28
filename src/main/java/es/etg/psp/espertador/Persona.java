package es.etg.psp.espertador;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
abstract class Persona extends Thread {
    protected String nombre;
    
    private final String MSG_LEVANTADO = "%s se ha levantado después de &t segundos.";
    private final String MSG_INTERRUMPIDO = "%s fue interrumpido/a mientras se levantaba";
    private final int NUMERO = 1000;
    
    @Override
    public void run() {
        int tiempo = (int) (Math.random() * 8) + 3;
        
        try {
            Thread.sleep(tiempo * NUMERO);
            
            System.out.println(String.format(MSG_LEVANTADO, nombre, tiempo));
            
        } catch (InterruptedException e) {
            System.out.println(String.format(MSG_INTERRUMPIDO, nombre));
        }
    }
}
