package ru.mentee.power.devtools.progress;

public class ProgressTracker {

    /**
     * Суммарный прогресс группы mentee.
     */
    public String calculateTotalProgress(Mentee[] mentees) {
        if (mentees == null) {
            throw new IllegalArgumentException("Массив mentees не может быть null");
        }

        int totalLessonsCompleted = 0;
        int totalLessons = 0;

        for (Mentee mentee : mentees) {
            totalLessonsCompleted += mentee.completedLessons();
            totalLessons += mentee.totalLessons();
        }
        return "Суммарно: пройдено %d из %d уроков, осталось %d уроков"
                .formatted(totalLessonsCompleted, totalLessons,
                        totalLessons - totalLessonsCompleted);
    }

    public static void runDemo(Mentee[] mentees) {
        System.out.println(new ProgressTracker().calculateTotalProgress(mentees));
    }

    public static void main(String[] args) {
        runDemo(new Mentee[]{
                new Mentee("Иван", "Москва", "Backend разработка", 5, 12),
                new Mentee("Мария", "Санкт-Петербург", "Fullstack", 8, 12),
                new Mentee("Пётр", "Казань", "Java Backend", 12, 12)
        });
    }

    /**
     * Средний процент прохождения по всем mentee.
     *
     * @throws IllegalArgumentException если массив пуст
     */
    public double averageProgressPercent(Mentee[] mentees) {
        if (mentees.length == 0) {
            throw new IllegalArgumentException("Пустой список mentee");
        }
        double sum = 0;
        for (Mentee mentee : mentees) {
            sum += mentee.completedLessons() * 100.0 / mentee.totalLessons();
        }
        return sum / mentees.length;
    }
}