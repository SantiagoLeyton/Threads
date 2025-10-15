package dProducerConsumer;

public class Producer implements Runnable {
    private final Buffer buffer;
    private final int id;


    public Producer(Buffer buffer, int id) {
        this.buffer = buffer;
        this.id = id;
    }


    @Override
    public void run() {
        try {
            for (int i = 0; i < 10; i++) {
                int value = id * 100 + i;
                buffer.put(value);
                System.out.println("Producer " + id + " produced " + value);
                Thread.sleep(100);
            }
        } catch (InterruptedException e) {
            System.out.println("Producer " + id + " interrupted");
            Thread.currentThread().interrupt();
        }
    }
}