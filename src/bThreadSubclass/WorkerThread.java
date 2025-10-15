package bThreadSubclass;

// Ejemplo usando una subclase de Thread en lugar de implementar Runnable.


public class WorkerThread extends Thread {
    private final String name;


    public WorkerThread(String name) {
        this.name = name;
    }


    @Override
    public void run() {
        System.out.println("[" + name + "] start (Thread subclass)");
        try {
            for (int i = 0; i < 5; i++) {
                Thread.sleep(300);
                System.out.println("[" + name + "] tick " + i);
            }
        } catch (InterruptedException e) {
            System.out.println("[" + name + "] interrupted");
            Thread.currentThread().interrupt();
        }
        System.out.println("[" + name + "] finished (Thread subclass)");
    }
}