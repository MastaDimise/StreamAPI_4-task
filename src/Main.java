import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Jack", "Connor", "Harry", "George", "Samuel", "John");
        List<String> families = Arrays.asList("Evans", "Young", "Harris", "Wilson", "Davies", "Adamson", "Brown");
        Collection<Person> persons = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            persons.add(new Person(
                    names.get(new Random().nextInt(names.size())),
                    families.get(new Random().nextInt(families.size())),
                    new Random().nextInt(100),
                    Sex.values()[new Random().nextInt(Sex.values().length)],
                    Education.values()[new Random().nextInt(Education.values().length)])
            );
        }
        // Реализация стрима для поиска несовершеннолетних.
        long yang = persons.stream()
                .filter(x -> x.getAge() < 18)
                .count();
        System.out.println("Количество несовершеннолетних: " + yang);

        // Реализация стрима для поиска призывников.
        List<String> solders = persons.stream()
                .filter(x -> x.getSex() == Sex.MAN && x.getAge() >= 18 && x.getAge() <= 27)
                .map(Person::getFamily)
                .collect(Collectors.toList());
        System.out.println(solders.toString());

        // Реализация стрима отсортированного по фамилии списка
        // потенциально работоспособных людей с высшим образованием
        // в выборке (т.е. людей с высшим образованием от 18 до
        // 60 лет для женщин и до 65 лет для мужчин).
        List<Person> worker = persons.stream()
                .filter(x -> x.getEducation() == Education.HIGHER)
                .filter(x -> x.getAge() >= 18 && x.getAge() <= 60)
                .filter(x -> {
                    if (x.getSex() == Sex.WOMAN) {
                        return x.getAge() >= 18 && x.getAge() <= 60;
                    } else {
                        return x.getAge() >= 18 && x.getAge() <= 65;
                    }
                })
                .sorted(Comparator.comparing(Person::getFamily))
                .collect(Collectors.toList());
        System.out.println(worker.toString());

    }

    public enum Sex {
        MAN,
        WOMAN
    }


    public enum Education {
        ELEMENTARY,
        SECONDARY,
        FURTHER,
        HIGHER
    }


    static class Person {
        private String name;
        private String family;
        private Integer age;
        private Sex sex;
        private Education education;

        public Person(String name, String family, int age, Sex sex, Education education) {
            this.name = name;
            this.family = family;
            this.age = age;
            this.sex = sex;
            this.education = education;
        }

        public String getName() {
            return name;
        }

        public String getFamily() {
            return family;
        }

        public Integer getAge() {
            return age;
        }

        public Sex getSex() {
            return sex;
        }

        public Education getEducation() {
            return education;
        }

        @Override
        public String toString() {
            return "Человек{" +
                    "Имя: '" + name + '\'' +
                    ", Фамилия: '" + family + '\'' +
                    ", Возраст: " + age +
                    ", Пол: " + sex +
                    ", Образование: " + education +
                    '}';
        }
    }
}