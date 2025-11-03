package Exercice4;

import java.io.FileWriter;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantLock;

public class CompteurAvecLock {
    private int value = 0;
    private final ReentrantLock lock = new ReentrantLock();

    public void incrementer(FileWriter writer) {
        lock.lock();
        try {
            value++;
            writer.write(Thread.currentThread().getName() + ";" + value + "\n");
            writer.flush();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            lock.unlock();
        }
    }

    public int getValue() {
        return value;
    }
}
