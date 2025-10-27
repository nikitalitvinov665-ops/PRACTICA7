import java.util.Date;
import java.util.Calendar;
import java.util.Scanner;
import java.text.SimpleDateFormat;

public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== ЗАДАНИЕ 4 ===");
        System.out.println("Введите дату и время:");

        try {
            System.out.print("Год: ");
            int year = scanner.nextInt();

            System.out.print("Месяц (1-12): ");
            int month = scanner.nextInt();

            System.out.print("Число: ");
            int day = scanner.nextInt();

            System.out.print("Часы (0-23): ");
            int hours = scanner.nextInt();

            System.out.print("Минуты (0-59): ");
            int minutes = scanner.nextInt();

            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            String dateString = String.format("%02d/%02d/%04d %02d:%02d", day, month, year, hours, minutes);
            Date date = dateFormat.parse(dateString);

            Calendar calendar = Calendar.getInstance();
            calendar.set(Calendar.YEAR, year);
            calendar.set(Calendar.MONTH, month - 1);
            calendar.set(Calendar.DAY_OF_MONTH, day);
            calendar.set(Calendar.HOUR_OF_DAY, hours);
            calendar.set(Calendar.MINUTE, minutes);
            calendar.set(Calendar.SECOND, 0);
            calendar.set(Calendar.MILLISECOND, 0);

            System.out.println("\nРезультаты:");
            System.out.println("Объект Date: " + date);
            System.out.println("Объект Calendar: " + calendar.getTime());

            SimpleDateFormat outputFormat = new SimpleDateFormat("dd MMMM yyyy 'г.' HH:mm");
            System.out.println("Форматированная дата: " + outputFormat.format(date));

            System.out.println("Через Calendar: " +
                    calendar.get(Calendar.DAY_OF_MONTH) + "." +
                    (calendar.get(Calendar.MONTH) + 1) + "." +
                    calendar.get(Calendar.YEAR) + " " +
                    calendar.get(Calendar.HOUR_OF_DAY) + ":" +
                    calendar.get(Calendar.MINUTE));

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}