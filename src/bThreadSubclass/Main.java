package bThreadSubclass;

public class Main {
    public static void main(String[] args) {
        // Crear y arrancar dos hilos
        WorkerThread w1 = new WorkerThread("Worker-A");
        WorkerThread w2 = new WorkerThread("Worker-B");


        w1.start();
        w2.start();


        // No se hace join intencionalmente para demostrar ejecución concurrente
        System.out.println("Main thread does not wait for workers (unless join is used)");
    }
}
