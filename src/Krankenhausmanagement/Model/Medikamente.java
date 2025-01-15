package Krankenhausmanagement.Model;

/**
 * Represents a product in the sport artikel system.
 */
public class Medikamente {
    private String name;
    private int preis;
    private String krankheit;

    /**
     * Creates a new object with the specified details.
     * @param name          The unique name of the product.
     * @param preis         The price of the product.
     * @param krankheit    The season for which the product is designed.
     */
    public Medikamente(String name, int preis, String krankheit) {
        this.name = name;
        this.preis = preis;
        this.krankheit = krankheit;
    }

    /**
     * Gets the unique name of the object.
     *
     * @return The name of the object.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the unique name for the object.
     *
     * @param name The unique name to set.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the price of the object.
     *
     * @return The price of the object.
     */
    public int getPreis() {
        return preis;
    }

    /**
     * Sets the price for the object.
     *
     * @param preis The price to set.
     */
    public void setPreis(int preis) {
        this.preis = preis;
    }

    /**
     * Gets the season of the object.
     *
     * @return The season of the object.
     */
    public String getKrankheit() {
        return krankheit;
    }

    /**
     * Sets the season for the object.
     *
     * @param krankheit The season to set.
     */
    public void setKrankheit(String krankheit) {
        this.krankheit = krankheit;
    }

    /**
     * Returns a string representation of the object.
     *
     * @return A string representation.
     */
    @Override
    public String toString() {
        return "Medikamente{" +
                "name='" + name + '\'' +
                ", preis=" + preis +
                ", krankheit='" + krankheit + '\'' +
                '}';
    }
}
