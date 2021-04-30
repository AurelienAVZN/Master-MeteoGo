package edu.uga.miage.wheaterapp.back.Interfaces;

import com.google.gson.JsonObject;

/**
 * This interface gives the structure of the different method to
 * transform a java object into different format XML, JSON, ect...
 * @author Avanzino Aurélien - Stéphanie Gourdon
 * @since 09/04/2021
 * @version 1.0
 * @see JsonObject
 */
public interface IFormat {

    /**
     * Transform the current object to Json version
     * @return The Json object of the java object
     * @see JsonObject
     */
    JsonObject toJson();

    //TODO Rajouter version XML
    //TODO Rajouter JsonString format
}
