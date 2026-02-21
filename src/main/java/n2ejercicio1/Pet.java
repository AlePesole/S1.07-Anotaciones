package n2ejercicio1;

public class Pet {
    String animal;
    String name;

    Pet(String animal, String name) {
        this.animal = animal;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getAnimal() {
        return animal;
    }

    @Override
    public String toString() {
        return "Pet: " + animal + ", Name: " + name;
    }
}
