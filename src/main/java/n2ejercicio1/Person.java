package n2ejercicio1;

@SerializableJson(directory = "src/main/resources/person.json")
public class Person {
    private String name;
    private String surname;
    private int age;

    Person(String name, String surname, int age) {
        if (age <= 0 || age > 110) {
            throw new IllegalArgumentException("Invalid age");
        }
        if (name == null || name.isEmpty() || surname == null || surname.isEmpty()) {
            throw new IllegalArgumentException("Name and Surname cannot be empty");
        }
        this.name = name;
        this.surname = surname;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return name + " " + surname + " " + age;
    }
}
