import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    private String name;
    private int age;
    private String gender;

    private Student(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.gender = builder.gender;
    }

    public static class Builder {
        private final String name;
        private int age = 9;
        private String gender;


        public Builder(String name) {
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Имя не может быть пустым.");
            }
            this.name = name;
        }

        public Builder age(int age) {
            if (age < 9 || age > 100) {
                throw new IllegalArgumentException("Возраст студента может быть между 9 and 100.");
                // Помним про вундеркинда Теплякову А.Е.
            }
            this.age = age;
            return this;
        }

        public Builder gender(String gender) {
            if (gender == null) {
                throw new IllegalArgumentException("Пол должен быть указан");
            }
            boolean validGender = gender.equals("женский") || gender.equals("мужской");
            if (!validGender) {
                throw new IllegalArgumentException("Третий пол в нашей стране пока не узаконен.");
            }
            this.gender = gender;
            return this;
        }

        public Student build() {
            if (gender == null) {
                throw new IllegalStateException("При внесении данных студента должен быть указан пол.");
            }
            return new Student(this);
        }
    }
}

