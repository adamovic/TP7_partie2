package Exercice4;

import java.io.FileWriter;
import java.io.IOException;

public class MainWithSynchronized {
    public static void main(String[] args) throws IOException {
        CompteurAvecSynchronized compteur = new CompteurAvecSynchronized();
        FileWriter writer = new FileWriter("resultat_sync.csv");

        Thread[] threads = new Thread[5];
        for (int i = 0; i < 5; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 10000; j++) compteur.incrementer(writer);
            }, "T" + (i + 1));
            threads[i].start();
        }

        for (Thread t : threads) {
            try { t.join(); } catch (InterruptedException e) { e.printStackTrace(); }
        }

        writer.close();
        System.out.println("Valeur finale : " + compteur.getValue());
    }
}
