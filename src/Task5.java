import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public class Task5 {
    private static final int OPERATION_COUNT = 100000;

    public static void main(String[] args) {
        System.out.println("=== ЗАДАНИЕ 5 ===");
        System.out.println("Сравнение производительности ArrayList и LinkedList");
        System.out.println("Количество операций: " + OPERATION_COUNT);

        List<Integer> arrayList = new ArrayList<>();
        long arrayListTime = testListPerformance(arrayList, "ArrayList");

        List<Integer> linkedList = new LinkedList<>();
        long linkedListTime = testListPerformance(linkedList, "LinkedList");

        System.out.println("\n=== РЕЗУЛЬТАТЫ ===");
        System.out.printf("ArrayList время: %,d наносекунд\n", arrayListTime);
        System.out.printf("LinkedList время: %,d наносекунд\n", linkedListTime);
        System.out.printf("Разница: %,d наносекунд\n", Math.abs(arrayListTime - linkedListTime));

        if (arrayListTime < linkedListTime) {
            System.out.println("ArrayList быстрее на " +
                    String.format("%.2f", ((double)(linkedListTime - arrayListTime) / linkedListTime * 100)) + "%");
        } else {
            System.out.println("LinkedList быстрее на " +
                    String.format("%.2f", ((double)(arrayListTime - linkedListTime) / arrayListTime * 100)) + "%");
        }
    }

    private static long testListPerformance(List<Integer> list, String listType) {
        System.out.println("\nТестирование " + listType + "...");

        Random random = new Random();
        long startTime = System.nanoTime();

        long addStart = System.nanoTime();
        for (int i = 0; i < OPERATION_COUNT; i++) {
            list.add(i);
        }
        long addTime = System.nanoTime() - addStart;

        long insertStart = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            list.add(0, i);
        }
        long insertTime = System.nanoTime() - insertStart;

        long searchStart = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            list.contains(random.nextInt(OPERATION_COUNT));
        }
        long searchTime = System.nanoTime() - searchStart;

        long removeStart = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            if (!list.isEmpty()) {
                list.remove(0);
            }
        }
        long removeTime = System.nanoTime() - removeStart;

        long totalTime = System.nanoTime() - startTime;

        System.out.println("  Добавление: " + addTime / 1000000 + " мс");
        System.out.println("  Вставка: " + insertTime / 1000000 + " мс");
        System.out.println("  Поиск: " + searchTime / 1000000 + " мс");
        System.out.println("  Удаление: " + removeTime / 1000000 + " мс");
        System.out.println("  Общее время: " + totalTime / 1000000 + " мс");

        return totalTime;
    }
}