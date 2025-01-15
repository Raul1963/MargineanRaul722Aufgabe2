package Krankenhausmanagement;

import Krankenhausmanagement.Model.Medikamente;
import Krankenhausmanagement.Model.Patienten;

public class KrankenhausController {
    private final KrankenhausService krankenhausService;
    /**
     * Constructs a new Controller with the given Service.
     *
     * @param krankenhausService The service that provides the business logic for the  system.
     */
    public KrankenhausController(KrankenhausService krankenhausService) {
        this.krankenhausService = krankenhausService;
    }
    /**
     * Adds a new object to the system.
     *
     * @param patienten The object to add.
     */
    public void addPatienten(Patienten patienten) {
        krankenhausService.addPatienten(patienten);
    }
    /**
     * Adds a new object to the system.
     *
     * @param medikamente The object to add.
     */
    public void addMedikament(Medikamente medikamente){
        krankenhausService.addMedikament(medikamente);
    }
    /**
     * Deletes an object from the system.
     *
     * @param id The unique identifier of the object to delete.
     */
    public void removePatienten(int id){
        krankenhausService.removePatienten(id);
    }
    /**
     * Deletes an object from the system.
     *
     * @param name The unique identifier of the object to delete.
     */
    public void removeMedikament(String name){
        krankenhausService.removeMedikament(name);
    }
    /**
     * Displays an object by its unique identifier
     *
     * @param id The unique identifier of the object to display.
     */
    public void getPatientenById(int id){
        System.out.println(krankenhausService.getPatientenById(id));
    }
    /**
     * Displays an object by its name
     *
     * @param name The name of the object to display.
     */
    public void getProduktByName(String name){
        System.out.println(krankenhausService.getMedikamentByName(name));
    }

    /**
     * Updates an existing object in the system.
     *
     * @param patienten The object with updated information.
     */
    public void updatePatienten(Patienten patienten){
        krankenhausService.updatePatienten(patienten);
    }
    /**
     * Updates an existing object in the system.
     *
     * @param medikamente The object with updated information.
     */
    public void updateMedikament(Medikamente medikamente){
        krankenhausService.updateMedikament(medikamente);
    }
    /**
     * Displays all clients.
     */
    public void getAllPatienten(){
        System.out.println(krankenhausService.getAllPatienten());
    }
    /**
     * Displays all the products.
     */
    public void getAllMedikament(){
        System.out.println(krankenhausService.getAllMedikament());
    }

    /**
     * Finds an object by its name.
     *
     * @param name The name of the object to find.
     * @return The object if found.
     */
    public Medikamente findMedikament(String name){
        return krankenhausService.findMedikament(name);
    }

    /**
     * Filters clients by their location.
     *
     * @param diagnosis The location to filter client by.
     */
    public void filterPatientBydiagnosis(String diagnosis){
        System.out.println(krankenhausService.filterPatientByDiagnosis(diagnosis));
    }

    /**
     * Displays clients who bought a product in a specific season.
     *
     * @param krankheit The krankheit to filter clients by.
     */
    public void viewPatientsByKrankheit(String krankheit){
        System.out.println(krankenhausService.viewPatientsByKrankheit(krankheit));
    }
    /**
     * Sorts and displays the products of a specific client.
     *
     * @param kunde The ID of the client whose products should be sorted.
     * @param sorting The sorting order (e.g., "aufsteigend" or "absteigend").
     */
    public void sortProducts(int kunde,String sorting){
        System.out.println(krankenhausService.sortProducts(kunde,sorting));
    }

}
