package dProducerConsumer;

public class Main {
    public static void main(String[] args) {
        Buffer buffer = new Buffer(5);


        Thread p1 = new Thread(new Producer(buffer, 1));
        Thread p2 = new Thread(new Producer(buffer, 2));


        Thread c1 = new Thread(new Consumer(buffer, 1));
        Thread c2 = new Thread(new Consumer(buffer, 2));


        p1.start();
        p2.start();
        c1.start();
        c2.start();


        // Esperar a que terminen
        try {
            p1.join();
            p2.join();
            c1.join();
            c2.join();
        } catch (InterruptedException e) {
            System.out.println("Main interrupted while joining");
            Thread.currentThread().interrupt();
        }


        System.out.println("Producer-consumer demo finished");
    }
}
