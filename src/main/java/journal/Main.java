package journal;

public class Main {
    public static void main(String[] args) {
        Journal journal = new Journal();

        Thread lecturer = new Thread(new Teacher(journal, "Лектор"));
        Thread assistant1 = new Thread(new Teacher(journal, "Асистент 1"));
        Thread assistant2 = new Thread(new Teacher(journal, "Асистент 2"));
        Thread assistant3 = new Thread(new Teacher(journal, "Асистент 3"));

        lecturer.start();
        assistant1.start();
        assistant2.start();
        assistant3.start();
        try {
            lecturer.join();
            assistant1.join();
            assistant2.join();
            assistant3.join();
        }catch(InterruptedException e){
            System.err.println("Очікування потоків було перервано!");
            Thread.currentThread().interrupt();
        }
        System.out.println("\nОстаточний вигляд журналу");
        journal.getGradesMap().forEach((student, grade) ->
                System.out.println(student + " фінальна оцінка: " + grade)
        );
    }
}
