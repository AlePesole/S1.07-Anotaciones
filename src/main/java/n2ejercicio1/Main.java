package n2ejercicio1;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Cristiano", "Ronaldo", 41);
        Car car = new Car("Ferrari", "Red");
        Pet pet = new Pet("Cat", "Luna"); // Without annotation

        try {
            SerializeObjectJson.serialize(person);
            SerializeObjectJson.serialize(car);
            SerializeObjectJson.serialize(pet); // No serializable
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
