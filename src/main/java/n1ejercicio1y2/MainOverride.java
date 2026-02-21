package n1ejercicio1y2;

import java.util.Arrays;
import java.util.List;

public class MainOverride {
    public static void main(String[] args) {
        Worker worker = new Worker("Cristiano", "Ronaldo", 28);
        WorkerOnsite workerOnsite = new WorkerOnsite("Lionel", "Messi", 35);
        WorkerOnline workerOnline = new WorkerOnline("Francesco", "Totti", 20);

        int monthlyHour = 150;

        List<Worker> workerOnlineList = Arrays.asList(worker, workerOnline, workerOnsite);
        // @Override methods: toString() & calculateSalary().
        for (Worker w : workerOnlineList) {
            System.out.println(w + " •Salary: " + w.calculateSalary(monthlyHour) + "€");
        }
    }
}
