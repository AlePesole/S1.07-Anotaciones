package n1ejercicio1y2;

public class WorkerOnline extends Worker {
    private static final double INTERNET_PLUS = 40.0;

    WorkerOnline(String name, String surname, double hourlyRate) {
        super(name, surname, hourlyRate);
    }

    @Override
    public double calculateSalary(int hours) {
        return super.calculateSalary(hours) + INTERNET_PLUS;
    }

    @Override
    public String toString() {
        return "(OnlineW) " + super.toString();
    }

    @Deprecated
    public double getBonus() {
        return INTERNET_PLUS;
    }
}
