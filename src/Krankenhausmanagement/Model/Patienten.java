package Krankenhausmanagement.Model;

import java.util.List;

/**
 * Represents a client in the sport artikel system.
 */
public class Patienten {
    private int id;
    private String name;

    private int alter;
    private String diagnose;
    private List<Medikamente> medikamenteList;

    /**
     * Constructs a new object with the specified details.
     *
     * @param id           The unique identifier for the object.
     * @param name          The name of the object.
     * @param diagnose           The diagnostic of the object.
     * @param medikamenteList  List of Medikamente.
     *
     */
    public Patienten(int id, String name, int alter,String diagnose, List<Medikamente> medikamenteList) {
        this.id = id;
        this.name = name;
        this.alter = alter;
        this.diagnose = diagnose;
        this.medikamenteList = medikamenteList;
    }

    public int getAlter() {
        return alter;
    }

    public void setAlter(int alter) {
        this.alter = alter;
    }

    /**
     * Gets the unique identifier of the object.
     *
     * @return The id of the object.
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the unique identifier for the object.
     *
     * @param id The unique identifier to set.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Gets the name of the client.
     *
     * @return The name of the client.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the client.
     *
     * @param name The name of the client to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the city of the object.
     * @return  The city of the object.
     */
    public String getDiagnose() {
        return diagnose;
    }

    /**
     * Sets the city for the object.
     *
     * @param diagnose The city to set.
     */
    public void setDiagnose(String diagnose) {
        this.diagnose = diagnose;
    }

    /**
     * Gets the list of products from the client.
     * @return  Te elist of products from the client.
     */
    public List<Medikamente> getMedikamenteList() {
        return medikamenteList;
    }

    /**
     * Sets the list of products of the client.
     * @param medikamenteList   The product list to set.
     */
    public void setMedikamenteList(List<Medikamente> medikamenteList) {
        this.medikamenteList = medikamenteList;
    }

    /**
     * Returns a string representation of the object.
     *
     * @return A string representation.
     */
    @Override
    public String toString() {
        return "Patienten{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", diagnose='" + diagnose + '\'' +
                ", medikamenteList=" + medikamenteList +
                '}';
    }
}
