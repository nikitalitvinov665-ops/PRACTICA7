import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.ParseException;

public class Task3 {
    public static void main(String[] args) {
        System.out.println("=== ЗАДАНИЕ 3 ===");

        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy");
            Date birthDate = dateFormat.parse("15.05.2000");
            Student student = new Student("Иван Петров", 23, birthDate);

            System.out.println("Информация о студенте:");
            System.out.println("Короткий формат: " + student.getFormattedBirthDate("short"));
            System.out.println("Средний формат: " + student.getFormattedBirthDate("medium"));
            System.out.println("Полный формат: " + student.getFormattedBirthDate("full"));
            System.out.println("ISO формат: " + student.getFormattedBirthDate("iso"));
            System.out.println("По умолчанию: " + student.getFormattedBirthDate(""));

            System.out.println("\nМетод toString(): " + student);

        } catch (ParseException e) {
            System.out.println("Ошибка при создании даты рождения");
        }
    }
}