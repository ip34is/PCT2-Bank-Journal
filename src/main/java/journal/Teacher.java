package journal;

import java.util.Random;

public class Teacher implements Runnable {
    private Journal journal;
    private String name;

    public Teacher(Journal journal, String name) {
        this.journal = journal;
        this.name = name;
    }

    @Override
    public void run() {
        Random rand = new Random();
        for (int i = 1; i <= 15; i++) {
            journal.setGrade("Студент_" + i, rand.nextInt(101));
            try { Thread.sleep(50); } catch (InterruptedException e) {}
        }
    }
}