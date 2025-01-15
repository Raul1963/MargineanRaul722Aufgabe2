import Krankenhausmanagement.KrankenhausController;
import Krankenhausmanagement.KrankenhausService;
import Krankenhausmanagement.Repository.MedikamentenRepo;
import Krankenhausmanagement.Repository.PatientenRepo;
import Krankenhausmanagement.UI;

public class Main {
    public static void main(String[] args) {
        MedikamentenRepo medikamentenRepo = new MedikamentenRepo();
        PatientenRepo patientenRepo = new PatientenRepo();
        KrankenhausService krankenhausService = new KrankenhausService(patientenRepo, medikamentenRepo);
        KrankenhausController krankenhausController = new KrankenhausController(krankenhausService);
        UI ui = new UI(krankenhausController);
        ui.start();
    }
}