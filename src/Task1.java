import java.util.Date;
import java.text.SimpleDateFormat;

public class Task1 {
    public static void main(String[] args) {
        Date receivedDate = new Date();
        long submissionTime = System.currentTimeMillis() + 2 * 60 * 60 * 1000;
        Date submissionDate = new Date(submissionTime);

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");

        System.out.println("=== ЗАДАНИЕ 1 ===");
        System.out.println("Фамилия разработчика: Литвинов");
        System.out.println("Дата и время получения задания: " + dateFormat.format(receivedDate));
        System.out.println("Дата и время сдачи задания: " + dateFormat.format(submissionDate));

        long receivedMillis = System.currentTimeMillis();
        long submissionMillis = receivedMillis + 2 * 60 * 60 * 1000;

        System.out.println("Время получения (мс): " + receivedMillis);
        System.out.println("Время сдачи (мс): " + submissionMillis);
        System.out.println("Дата получения: " + new Date(receivedMillis));
        System.out.println("Дата сдачи: " + new Date(submissionMillis));
    }
}