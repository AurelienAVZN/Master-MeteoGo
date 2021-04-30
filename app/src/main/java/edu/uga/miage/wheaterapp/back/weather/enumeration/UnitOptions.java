package edu.uga.miage.wheaterapp.back.weather.enumeration;

/**
 * This enumeration is here to get all the possible
 * options for the optional parameter units used in some
 * routes of the weather API.
 * By default, the API uses the code <code>standard</code>
 * if no value is set
 * @author Avanzino Aurélien - Gourdon Stéphanie
 * @since 31/03/2021
 * @version 1.0
 */
public enum UnitOptions {
    STANDARD("standard"),
    METRIC("metric"),
    IMPERIAL("imperial"),
    NONE("none");

    private String code;

    UnitOptions(String code){ this.code = code; }

    public String getCode(){return code;}
}
