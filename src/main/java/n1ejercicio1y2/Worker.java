package n1ejercicio1y2;

public class Worker {
    private String name;
    private String surname;
    private double hourlyRate;

    public Worker(String name, String surname, double hourlyRate) {
        if (name == null || name.isEmpty() || surname == null || surname.isEmpty()) {
            throw new IllegalArgumentException("Name and Surname cannot be empty");
        }
        if (hourlyRate <= 0) {
            throw new IllegalArgumentException("Hourly Rate has to be more than 0");
        }
        this.name = name;
        this.surname = surname;
        this.hourlyRate = hourlyRate;
    }

    public double calculateSalary(int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Hours has to be more than 0");
        }
        return hourlyRate * hours;
    }

    @Override
    public String toString() {
        return name + " " + surname + " (" + hourlyRate + "€|h)";
    }
}
