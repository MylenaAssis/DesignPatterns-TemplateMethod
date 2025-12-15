import br.com.lena.templateMethod.Fireman;
import br.com.lena.templateMethod.Lawyer;
import br.com.lena.templateMethod.PoliceOfficer;
import br.com.lena.templateMethod.Worker;

public class Main {
    public static void main(String[] args) {
        Worker worker = new PoliceOfficer();
        worker.execRoutine();
        Worker worker2 = new Lawyer();
        worker2.execRoutine();
    }
}