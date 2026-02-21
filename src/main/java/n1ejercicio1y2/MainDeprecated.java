package n1ejercicio1y2;

import java.util.Arrays;
import java.util.List;

public class MainDeprecated {
    @SuppressWarnings("deprecation")
    public static void main(String[] args) {
        WorkerOnsite workerOnsite = new WorkerOnsite("Lionel", "Messi", 35);
        WorkerOnline workerOnline = new WorkerOnline("Francesco", "Totti", 20);

        List<Worker> workerOnlineList = Arrays.asList(workerOnline, workerOnsite);
        System.out.println("--Workers-bonus--");

        // @Deprecated Method getBonus();
        for (Worker worker : workerOnlineList) {
            if (worker instanceof WorkerOnline w) System.out.println(w + "BonusMOnthly= " + w.getBonus());
            if (worker instanceof WorkerOnsite w) System.out.println(w + "BonusMOnthly= " + w.getBonus());
        }
    }
}
