package dProducerConsumer;

public class Consumer implements Runnable {
    private final Buffer buffer;
    private final int id;


    public Consumer(Buffer buffer, int id) {
        this.buffer = buffer;
        this.id = id;
    }


    @Override
    public void run() {
        try {
            for (int i = 0; i < 10; i++) {
                int value = buffer.take();
                System.out.println("Consumer " + id + " consumed " + value);
                Thread.sleep(150);
            }
        } catch (InterruptedException e) {
            System.out.println("Consumer " + id + " interrupted");
            Thread.currentThread().interrupt();
        }
    }
}