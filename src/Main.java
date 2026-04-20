import java.io.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student.Builder("Анна Гольдшмидт").age(25).gender("женский").build());
        String [] names = {"Ярослав Малышев", "Кирилл Журавлев", "Амина Филатова", "Максим Латышев",
                           "Арсений Гришин", "Варвара Крючкова", "Юлия Савельева", "Платон Попов",
                           "Софья Крылова", "Даниил Комаров", "Тимофей Зайцев", "Мила Алексеева",
                           "София Сафонова","Мирослав Егоров", "Любовь Родина", "Григорий Сорокин",
                           "Александр Медведев", "Дмитрий Андрианов"};
        String [] gender = {"мужской", "мужской", "женский", "мужской", "мужской", "женский", "женский", "мужской",
                            "женский", "мужской", "мужской", "женский", "женский", "мужской", "женский", "мужской",
                            "мужской", "мужской"};
        int [] age = {18, 18, 19, 27, 24, 18, 29, 32, 26, 16, 20, 17, 16, 16, 32, 17, 34, 29};

        boolean equalArrayLength = names.length == gender.length && gender.length == age.length;

        if (equalArrayLength) {
            for (int i = 0; i < names.length; i++) {
                students.add(new Student.Builder(names[i]).age(age[i]).gender(gender[i]).build());
                }
            }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("students.txt"))) {
            for (Student s : students) {
                writer.write(s.getName() + "," + s.getAge() + "," + s.getGender());
                writer.newLine();
                }
        } catch (IOException e) {
            throw new RuntimeException(e);
            }

        File file = new File("students.txt");
        System.out.println("Файл сохранён в: " + file.getAbsolutePath());

        // Вариант получения данных из оперативной памяти
        for (Student s : students) {
            if (s.getGender().equals("женский")) {
                System.out.println(s);
            }
        }

        // Вариант получения данных из сохраненного файла
        try (BufferedReader reader= new BufferedReader(new FileReader("students.txt"))) {
            String student;
            String targetGender = "женский";
            int count = 0;
            while ((student = reader.readLine()) != null) {
                String[] studentData = student.split(",");
                if (studentData.length == 3 && studentData[2].equals("женский")) {
                    System.out.println("Имя: " + studentData[0] + ", возраст: " +  studentData[1] + " лет, пол: " +
                            studentData[2]);
                    count++;
                }
            }
            if (count == 0) {
                System.out.println("Студентов с полом '" + targetGender + "' не найдено.");
            }
        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
            e.printStackTrace();
            }
    }
}