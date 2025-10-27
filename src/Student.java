import java.util.Date;
import java.text.SimpleDateFormat;

public class Student {
    private String name;
    private int age;
    private Date birthDate;

    public Student(String name, int age, Date birthDate) {
        this.name = name;
        this.age = age;
        this.birthDate = birthDate;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }

    public String getFormattedBirthDate(String formatType) {
        SimpleDateFormat dateFormat;

        switch (formatType.toLowerCase()) {
            case "short":
                dateFormat = new SimpleDateFormat("dd.MM.yy");
                break;
            case "medium":
                dateFormat = new SimpleDateFormat("dd MMM yyyy");
                break;
            case "full":
                dateFormat = new SimpleDateFormat("EEEE, d MMMM yyyy 'года'");
                break;
            case "iso":
                dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                break;
            default:
                dateFormat = new SimpleDateFormat("dd.MM.yyyy");
        }

        return dateFormat.format(birthDate);
    }

    @Override
    public String toString() {
        return String.format("Student{name='%s', age=%d, birthDate=%s}",
                name, age, getFormattedBirthDate("medium"));
    }
}