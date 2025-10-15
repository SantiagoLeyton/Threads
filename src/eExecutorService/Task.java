package eExecutorService;

import java.util.concurrent.Callable;

public class Task implements Callable<String> {
    private final int id;
    public Task(int id) {
        this.id = id;
    }
    @Override
    public String call() throws Exception {
        // Simular trabajo
        Thread.sleep(200 + (id * 50));
        return "Task-" + id + " result";
    }
}