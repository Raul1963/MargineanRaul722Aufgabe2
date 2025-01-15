package Krankenhausmanagement;

import Krankenhausmanagement.Model.Medikamente;
import Krankenhausmanagement.Model.Patienten;
import Krankenhausmanagement.Repository.MedikamentenRepo;
import Krankenhausmanagement.Repository.PatientenRepo;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class KrankenhausService {
    private final PatientenRepo patientenRepo;
    private final MedikamentenRepo medikamentenRepo;

    /**
     * Constructs a new Service with the given repositories.
     *
     * @param patientenRepo     The repository for courses.
     * @param medikamentenRepo   The repository for students.
     */
    public KrankenhausService(PatientenRepo patientenRepo, MedikamentenRepo medikamentenRepo) {
        this.patientenRepo = patientenRepo;
        this.medikamentenRepo = medikamentenRepo;
    }

    /**
     * Adds a Kunde object to the Kunde Repo.
     * @param patienten     The Patienten object to be added
     */
    public void addPatienten(Patienten patienten){
        patientenRepo.add(patienten);
    }
    /**
     * Adds a Produkt object to the Produkt Repo.
     * @param medikamente     The Produkt object to be added
     */
    public void addMedikament(Medikamente medikamente){
        medikamentenRepo.add(medikamente);
    }

    /**
     * Removes a Kunde object from the Kunde Repo.
     * @param id     The unique identifier of the object to be removed.
     */
    public void removePatienten(int id){
        patientenRepo.remove(id);
    }
    /**
     * Removes a Produkt object from the Produkt Repo.
     * @param name     The unique name of the object to be removed.
     */
    public void removeMedikament(String name){
        medikamentenRepo.remove(name);
    }

    /**
     * Displays an object by its unique identifier
     *
     * @param id The unique identifier of the object to display.
     * @return an object by its unique identifier
     */
    public Patienten getPatientenById(int id){
        return patientenRepo.get(id);
    }

    /**
     * Displays an object by its name
     *
     * @param name The name of the object to display.
     * @return an object by its name
     */
    public Medikamente getMedikamentByName(String name){
        return medikamentenRepo.get(name);
    }

    /**
     * Updates a Kunde object of the Kunde Repo.
     * @param kunde     The updated Kunde object
     */
    public void updatePatienten(Patienten kunde){
        patientenRepo.update(kunde);
    }

    /**
     * Updates a Produkt object of the Produkt Repo.
     * @param produkt     The updated Produkt object
     */

    public void updateMedikament(Medikamente produkt){
        medikamentenRepo.update(produkt);
    }

    /**
     * Retrieves all clients.
     *
     * @return A list of all available clients.
     */
    public List<Patienten> getAllPatienten(){
        return patientenRepo.getAll();
    }

    /**
     * Retrieves all products.
     *
     * @return A list of all available products.
     */
    public List<Medikamente> getAllMedikament(){
        return medikamentenRepo.getAll();
    }

    /**
     * Finds an object by its name.
     *
     * @param name The name of the object to find.
     * @return The object if found.
     */
    public Medikamente findMedikament(String name){
        return medikamentenRepo.get(name);
    }
    /**
     * Filters the clients by their city.
     * @param diagnosis   The city to filter clients by.
     * @return      List of clients filtered by city.
     */
    public List<Patienten> filterPatientByDiagnosis(String diagnosis){
        return patientenRepo.getAll().stream().filter(k-> Objects.equals(k.getDiagnose(), diagnosis)).toList();
    }
    public List<Patienten> viewPatientsByKrankheit(String krankheit){
        List<Patienten> kunde = patientenRepo.getAll();
        List<Patienten> filteredKunde = new ArrayList<>();
        for(Patienten k: kunde){
            boolean found = false;
            for(Medikamente p:k.getMedikamenteList()){
                if(Objects.equals(p.getKrankheit(), krankheit)){
                    found = true;
                }
            }
            if(found){
                filteredKunde.add(k);
            }
        }
        return filteredKunde;
    }
    /**
     * Sorts and displays the products of a specific client.
     *
     * @param kunde The ID of the client whose products should be sorted.
     * @param sorting The sorting order (e.g., "aufsteigend" or "absteigend").
     * @return a sorted list.
     */
    public List<Medikamente> sortProducts(int kunde,String sorting){
        List<Medikamente> produkt = patientenRepo.get(kunde).getMedikamenteList();
        if(sorting.equals("aufsteigend")){
            produkt.sort((p1,p2)->p1.getName().compareTo(p2.getName()));
        }
        else if(sorting.equals("absteigend")){
            produkt.sort((p1,p2)->p2.getName().compareTo(p1.getName()));
        }
        return produkt;
    }

}
