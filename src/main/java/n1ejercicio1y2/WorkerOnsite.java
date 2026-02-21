package n1ejercicio1y2;

public class WorkerOnsite extends Worker {
    private static final double GASOLINE_PLUS = 62.0;

    WorkerOnsite(String name, String surname, double hourlyRate) {
        super(name, surname, hourlyRate);
    }

    @Override
    public double calculateSalary(int hours) {
        return super.calculateSalary(hours) + GASOLINE_PLUS;
    }

    @Override
    public String toString() {
        return "(OnsiteW) " + super.toString();
    }

    @Deprecated
    public double getBonus() {
        return GASOLINE_PLUS;
    }
}
