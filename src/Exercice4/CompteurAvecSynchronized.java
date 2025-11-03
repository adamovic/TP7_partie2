package Exercice4;

import java.io.FileWriter;
import java.io.IOException;

public class CompteurAvecSynchronized {
    private int value = 0;

    public synchronized void incrementer(FileWriter writer) {
        value++;
        try {
            writer.write(Thread.currentThread().getName() + ";" + value + "\n");
            writer.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public int getValue() {
        return value;
    }
}
