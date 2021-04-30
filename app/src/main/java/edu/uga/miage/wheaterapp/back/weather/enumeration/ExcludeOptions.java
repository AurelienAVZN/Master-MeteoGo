package edu.uga.miage.wheaterapp.back.weather.enumeration;

/**
 * This enumeration is for to get in memeory all the
 * options possible for the optional data exclude which
 * can be used for some routes of the Weather API
 * @author Avanzino Aurélien
 * @since 31/03/2021
 * @version 1.0
 */
public enum ExcludeOptions {
    CURRENT("current"),
    MINUTELY("minutely"),
    HOURLY("hourly"),
    DAILY("daily"),
    ALERTS("alerts"),
    NONE("none");

    private String code;

    ExcludeOptions(String code){this.code = code;}
}
