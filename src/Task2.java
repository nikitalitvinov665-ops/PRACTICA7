import java.util.Date;
import java.util.Scanner;
import java.text.SimpleDateFormat;
import java.text.ParseException;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== ЗАДАНИЕ 2 ===");
        System.out.println("Введите дату для сравнения (формат: dd.MM.yyyy HH:mm):");

        try {
            String userInput = scanner.nextLine();
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy HH:mm");
            Date userDate = dateFormat.parse(userInput);
            Date currentDate = new Date();

            System.out.println("\nРезультаты сравнения:");
            System.out.println("Текущая дата: " + dateFormat.format(currentDate));
            System.out.println("Введенная дата: " + dateFormat.format(userDate));

            if (userDate.after(currentDate)) {
                System.out.println("Введенная дата БУДУЩАЯ относительно текущей");
            } else if (userDate.before(currentDate)) {
                System.out.println("Введенная дата ПРОШЛАЯ относительно текущей");
            } else {
                System.out.println("Даты РАВНЫ");
            }

            long difference = userDate.getTime() - currentDate.getTime();
            long daysDifference = difference / (1000 * 60 * 60 * 24);
            long hoursDifference = (difference % (1000 * 60 * 60 * 24)) / (1000 * 60 * 60);

            System.out.println("\nРазница во времени:");
            System.out.println("Дней: " + Math.abs(daysDifference));
            System.out.println("Часов: " + Math.abs(hoursDifference));

        } catch (ParseException e) {
            System.out.println("Ошибка: Неверный формат даты! Используйте dd.MM.yyyy HH:mm");
        } finally {
            scanner.close();
        }
    }
}