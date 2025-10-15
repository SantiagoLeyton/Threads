package cSynchronizedCounter;

public class Main {
    public static void main(String[] args) {
        final Counter counter = new Counter();


        // Crear 10 hilos que incrementan 1000 veces cada uno
        Thread[] threads = new Thread[10];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    counter.increment();
                }
            });
            threads[i].start();
        }


        // Esperar a que terminen
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                System.out.println("Main interrupted while joining");
                Thread.currentThread().interrupt();
            }
        }


        // Mostrar resultado esperado: 10 * 1000 = 10000
        System.out.println("Final counter value: " + counter.getValue());
    }
}