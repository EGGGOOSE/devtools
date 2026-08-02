package ru.mentee.power.devtools.progress;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.data.Offset.offset;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Тестирование ProgressTracker")
class ProgressLoopTest {

    private ProgressTracker tracker;

    @BeforeEach
    void setUp() {
        tracker = new ProgressTracker();
    }

    @Test
    @DisplayName("Суммарный прогресс для нескольких mentee с разным прогрессом")
    void shouldCalculateTotalProgress_whenMultipleMentees() {
        Mentee[] mentees = {
                new Mentee("Иван", "Москва", "Backend разработка", 5, 12),
                new Mentee("Мария", "Санкт-Петербург", "Fullstack", 8, 12),
                new Mentee("Пётр", "Казань", "Java Backend", 12, 12)
        };

        assertThat(mentees).extracting(Mentee::name).containsExactly("Иван", "Мария", "Пётр");

        String result = tracker.calculateTotalProgress(mentees);

        assertThat(result)
                .contains("пройдено 25 из 36 уроков")
                .contains("осталось 11 уроков");
    }

    @Test
    @DisplayName("Все mentee завершили курс — осталось 0")
    void shouldCalculateTotalProgress_whenAllMenteesCompleted() {
        Mentee[] mentees = {
                new Mentee("Иван", "Москва", "Backend", 12, 12),
                new Mentee("Мария", "СПб", "Fullstack", 12, 12)
        };

        String result = tracker.calculateTotalProgress(mentees);

        assertThat(result)
                .contains("пройдено 24 из 24 уроков")
                .contains("осталось 0 уроков");
    }

    @Test
    void shouldPrintCorrectAnswer_whenValidData() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        ProgressTracker.runDemo(new Mentee[]{
                new Mentee("Иван", "Москва", "Backend разработка", 5, 12),
                new Mentee("Мария", "Санкт-Петербург", "Fullstack", 8, 12),
                new Mentee("Пётр", "Казань", "Java Backend", 12, 12)
        });

        System.setOut(System.out);
        assertThat(out.toString())
                .contains("Суммарно: пройдено 25 из 36 уроков, осталось 11 уроков");
    }

    @Test
    @DisplayName("Пустой массив mentee — возвращает корректное сообщение")
    void shouldHandleEmptyMenteeArray() {
        Mentee[] emptyArray = {};

        String result = tracker.calculateTotalProgress(emptyArray);

        assertThat(result)
                .contains("пройдено 0 из 0 уроков")
                .contains("осталось 0 уроков");
    }

    @Test
    @DisplayName("Null — выбрасывает IllegalArgumentException")
    void shouldThrowException() {
        assertThatThrownBy(() -> tracker.calculateTotalProgress(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Массив mentees не может быть null");
    }

    @Test
    void shouldReturnFiftyPercent_whenAllMenteesHalfDone() {
        Mentee[] mentees = {
                new Mentee("Артем", "Ростов-на-Дону", "backend", 6, 12),
                new Mentee("Макс", "Москва", "frontend", 8, 16),
        };
        assertThat(tracker.averageProgressPercent(mentees)).isEqualTo(50.0);
    }

    @Test
    void shouldReturnCorrectAverage_whenFractions() {
        Mentee[] mentees = {
                new Mentee("Иван", "Москва", "Backend", 5, 12),
                new Mentee("Мария", "СПб", "Frontend", 8, 12),
                new Mentee("Пётр", "Казань", "Fullstack", 12, 12)
        };
        double result = tracker.averageProgressPercent(mentees);
        double expected = (5.0 / 12 + 8.0 / 12 + 12.0 / 12) * 100 / 3.0;
        assertThat(result).isCloseTo(expected, offset(.1));
    }

    @Test
    void shouldThrowException_whenMenteeListEmpty() {
        Mentee[] empty = {};
        assertThatThrownBy(() -> tracker.averageProgressPercent(empty))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Пустой список");
    }

    @Test
    void shouldBeBetweenZeroAndHundred_whenProgressExists() {
        Mentee[] mentees = {
                new Mentee("Иван", "Москва", "Backend", 3, 12),
                new Mentee("Мария", "СПб", "Frontend", 9, 12)
        };
        double result = tracker.averageProgressPercent(mentees);
        assertThat(result).isGreaterThan(0).isLessThanOrEqualTo(100);
    }
}
