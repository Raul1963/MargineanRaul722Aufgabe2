package Krankenhausmanagement;

import Krankenhausmanagement.Model.Medikamente;
import Krankenhausmanagement.Model.Patienten;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UI {
    private final KrankenhausController krankenhausController;
    /**
     * Constructs a new UI with the given Controller.
     *
     * @param krankenhausController The controller that handles the business logic for the system.
     */
    public UI(KrankenhausController krankenhausController) {
        this.krankenhausController = krankenhausController;
    }

    /**
     * Starts the console application, displaying a menu and handling user input.
     */
    public void start() {
        Scanner scanner = new Scanner(System.in);
        boolean continueLoop = true;

        while (continueLoop) {
            System.out.print("""
                    Select an option:

                    1. Add Patient
                    2. Remove Patient
                    3. Get Patient by Id
                    4. Update Patient
                    5. Get all Patient
                    6. Add medikament
                    7. Remove medikament
                    8. Get medikament by Id
                    9. Update medikament
                    10. Get all medikament
                    11. Filter Patient by diagnosis
                    12. Filter patient by krankheit
                    13. Sort medikamente

                    0. Exit
                    """);

            String option = scanner.nextLine();

            switch (option) {
                case "0":
                    continueLoop = false;
                    break;
                case "1":
                    krankenhausController.addPatienten(addPatient(scanner));
                    break;
                case "2":
                    krankenhausController.removePatienten(readPatientId(scanner));
                    break;
                case "3":
                    krankenhausController.getPatientenById(readPatientId(scanner));
                    break;
                case "4":
                    krankenhausController.updatePatienten(updatePatient(scanner));
                    break;
                case "5":
                    krankenhausController.getAllPatienten();
                    break;
                case "6":
                    krankenhausController.addMedikament(addMedikament(scanner));
                    break;
                case "7":
                    krankenhausController.removeMedikament(readMedikamentName(scanner));
                    break;
                case "8":
                    krankenhausController.getProduktByName(readMedikamentName(scanner));
                    break;
                case "9":
                    krankenhausController.updateMedikament(updateMedikament(scanner));
                    break;
                case "10":
                    krankenhausController.getAllMedikament();
                    break;
                case "11":
                    krankenhausController.filterPatientBydiagnosis(scanner.nextLine());
                case "12":
                    krankenhausController.viewPatientsByKrankheit(scanner.nextLine());
                case "13":
                    krankenhausController.sortProducts(readPatientId(scanner),readSorter(scanner));
                    default:
            }
        }
    }
    /**
     * Creates a new Kunde instance by collecting details from user input.
     *
     * @param scanner The Scanner object used to read user input.
     * @return A new Kunde instance populated with the provided data.
     */
    public Patienten addPatient(Scanner scanner){
        int id = readPatientId(scanner);
        System.out.println("Enter Kunde name: ");
        String name = scanner.nextLine();
        System.out.println("Enter Kunde Alter: ");
        int alter = Integer.parseInt(scanner.nextLine());
        System.out.println("Enter Kunde Diagnose: ");
        String diagnose = scanner.nextLine();
        List<Medikamente> medikamenteList = new ArrayList<>();
        while (true){
            System.out.println("Enter patient medikament: ");
            String medikament = scanner.nextLine();
            if(medikament.isEmpty()){
                break;
            }
            else {
                medikamenteList.add(krankenhausController.findMedikament(medikament));
            }
        }
        return new Patienten(id,name,alter,diagnose,medikamenteList);

    }
    /**
     * Updates an existing object by collecting updated details from user input.
     *
     * @param scanner The Scanner object used to read user input.
     * @return An updated object instance populated with the new data.
     */
    public Patienten updatePatient(Scanner scanner) {
        System.out.println("Enter patient id you want to update: ");
        int id = readPatientId(scanner);
        System.out.println("Enter new patient name: ");
        String name = scanner.nextLine();
        System.out.println("Enter patient Alter: ");
        int alter = Integer.parseInt(scanner.nextLine());
        System.out.println("Enter patient Diagnose: ");
        String diagnose = scanner.nextLine();
        List<Medikamente> produkts = new ArrayList<>();
        while (true) {
            System.out.println("Enter new patient medikament (leave empty to finish): ");
            String produkt = scanner.nextLine();
            if (produkt.isEmpty()) {
                break;
            } else {
                produkts.add(krankenhausController.findMedikament(produkt));
            }
        }
        return new Patienten(id, name,alter, diagnose, produkts);
    }
    /**
     * Creates a new Produkt instance by collecting details from user input.
     *
     * @param scanner The Scanner object used to read user input.
     * @return A new Produkt instance populated with the provided data.
     */
    public Medikamente addMedikament(Scanner scanner) {
        String name = readMedikamentName(scanner);
        System.out.println("Enter Medikament preis: ");
        int preis = Integer.parseInt(scanner.nextLine());
        System.out.println("Enter Medikament Krankheit: ");
        String medikament = scanner.nextLine();
        return new Medikamente(name,preis,medikament);
    }
    /**
     * Updates an existing object by collecting updated details from user input.
     *
     * @param scanner The Scanner object used to read user input.
     * @return An updated Produkt instance populated with the new data.
     */
    public Medikamente updateMedikament(Scanner scanner) {
        System.out.println("Enter Medikament name you want to update: ");
        String name = readMedikamentName(scanner);
        System.out.println("Enter new Medikament preis: ");
        int preis = Integer.parseInt(scanner.nextLine());
        System.out.println("Enter new Medikament krankheit: ");
        String krankheit = scanner.nextLine();
        return new Medikamente(name, preis, krankheit);
    }
    /**
     * Reads an object ID from the user input.
     *
     * @param scanner The Scanner object used to read user input.
     * @return The object ID entered by the user.
     */
    public Integer readPatientId(Scanner scanner) {
        System.out.println("Enter Patient id: ");
        return Integer.parseInt(scanner.nextLine());
    }
    /**
     * Reads an object name from the user input.
     *
     * @param scanner The Scanner object used to read user input.
     * @return The object name entered by the user.
     */
    public String readMedikamentName(Scanner scanner) {
        System.out.println("Enter Medikament name: ");
        return scanner.nextLine();
    }
    /**
     * Reads an object sorter type from the user input.
     *
     * @param scanner The Scanner object used to read user input.
     * @return The object sorter type entered by the user.
     */
    public String readSorter(Scanner scanner){
        System.out.println("Enter aufsteigend oder absteigend: ");
        String sort = scanner.nextLine();
        return sort;
    }
}
