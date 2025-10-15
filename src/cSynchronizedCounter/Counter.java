package cSynchronizedCounter;

public class Counter {
    private int value = 0;


    // Metodo para incrementar el contador de forma segura
    public synchronized void increment() {
    // Comentario: 'synchronized' asegura que un solo hilo ejecute este bloque a la vez
        int before = value;
        value = before + 1;
    }


    // Obtener el valor actual
    public synchronized int getValue() {
        return value;
    }
}