package aSimpleRunnable;

// Este archivo define una clase que implementa Runnable.
// Comentarios en español explican cada paso.


public class SimpleRunnable implements Runnable {
    private final String name;


    // Constructor: recibe un nombre para identificar la tarea
    public SimpleRunnable(String name) {
        this.name = name;
    }


    // Metodo run: lo que hará el hilo cuando se ejecute
    @Override
    public void run() {
        // Mostrar inicio
        System.out.println("[" + name + "] start");
        // Simular trabajo con sleep
        try {
            for (int i = 1; i <= 3; i++) {
                // Comentario: dormir para simular trabajo
                Thread.sleep(500);
                System.out.println("[" + name + "] working " + i);
            }
        } catch (InterruptedException e) {
            // Si se interrumpe, mostrar mensaje
            System.out.println("[" + name + "] was interrupted");
            Thread.currentThread().interrupt();
        }
        System.out.println("[" + name + "] finished");
    }
}
