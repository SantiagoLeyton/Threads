package eExecutorService;

// Main.java para ExecutorService
// Muestra cómo usar un pool de hilos con ExecutorService y futures.

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
    public static void main(String[] args) {
// Crear un pool con 3 hilos
        ExecutorService executor = Executors.newFixedThreadPool(3);


        List<Future<String>> futures = new ArrayList<>();

        // Enviar 6 tareas al pool
        for (int i = 1; i <= 6; i++) {
            futures.add(executor.submit(new Task(i)));
        }

        // Obtener resultados
        for (Future<String> f : futures) {
            try {
                String result = f.get();
                System.out.println("Got result: " + result);
            } catch (InterruptedException e) {
                System.out.println("Main interrupted while waiting for future");
                Thread.currentThread().interrupt();
            } catch (ExecutionException e) {
                System.out.println("Task threw an exception: " + e.getMessage());
            }
        }

        // Apagar el executor
        executor.shutdown();
        System.out.println("Executor service demo finished");
    }

}
