package aSimpleRunnable;

// Ejecuta varias instancias de SimpleRunnable usando hilos.

public class Main {
    public static void main(String[] args) {
        // Crear dos tareas Runnable
        SimpleRunnable r1 = new SimpleRunnable("Task-1");
        SimpleRunnable r2 = new SimpleRunnable("Task-2");


        // Envolver cada Runnable en un Thread
        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);

        // Iniciar los hilos
        t1.start();
        t2.start();

        // Esperar a que terminen
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println("Main was interrupted");
            Thread.currentThread().interrupt();
        }


        System.out.println("All simple runnable tasks completed");
    }
}