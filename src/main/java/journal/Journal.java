package journal;

import java.util.concurrent.ConcurrentHashMap;

public class Journal {
    private final ConcurrentHashMap<String, Integer> grades = new ConcurrentHashMap<>();

    public void setGrade(String student, int grade) {
        grades.put(student, grade);
        System.out.println(Thread.currentThread().getName() + " -> " + student + ": " + grade);
    }

    public ConcurrentHashMap<String, Integer> getGradesMap() {
        return grades;
    }
}