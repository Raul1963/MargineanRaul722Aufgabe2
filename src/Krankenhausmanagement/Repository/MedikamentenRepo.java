package Krankenhausmanagement.Repository;

import Krankenhausmanagement.Model.Medikamente;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MedikamentenRepo {
    Map<String, Medikamente> data= new HashMap<>();

    /**
     * Creates a new object in the repository.
     *
     * @param obj The object to create.
     */
    public void add(Medikamente obj) {
        data.put(obj.getName(), obj);
    }

    /**
     * Deletes an object from the repository by its ID.
     *
     * @param name The unique identifier of the object to delete.
     */
    public void remove(String name) {
        data.remove(name);
    }

    /**
     * Updates an existing object in the repository.
     *
     * @param obj The object to update.
     */
    public void update(Medikamente obj) {
        data.replace(obj.getName(), obj);
    }

    /**
     * Retrieves an object from the repository by its ID.
     *
     * @param name The unique identifier of the object to retrieve.
     * @return The object with the specified ID, or null if not found.
     */
    public Medikamente get(String name) {
        return data.get(name);
    }

    /**
     * Retrieves all objects from the repository.
     *
     * @return A list of all objects in the repository.
     */
    public List<Medikamente> getAll(){
        return data.values().stream().toList();
    }
}
