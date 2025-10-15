package dProducerConsumer;

import java.util.LinkedList;
import java.util.Queue;


public class Buffer {
    private final Queue<Integer> queue = new LinkedList<>();
    private final int capacity;


    public Buffer(int capacity) {
        this.capacity = capacity;
    }


    // Metodo para producir un elemento (espera si el buffer está lleno)
    public synchronized void put(int value) throws InterruptedException {
        while (queue.size() == capacity) {
        // Esperar hasta que haya espacio
            wait();
        }
        queue.add(value);
        // Notificar a los consumidores que hay un nuevo elemento
        notifyAll();
    }


    // Metodo para consumir un elemento (espera si el buffer está vacío)
    public synchronized int take() throws InterruptedException {
        while (queue.isEmpty()) {
// Esperar hasta que haya algo para consumir
            wait();
        }
        int val = queue.remove();
// Notificar a los productores que hay espacio
        notifyAll();
        return val;
    }
}
