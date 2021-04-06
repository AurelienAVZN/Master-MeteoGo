package edu.uga.miage.wheaterapp.back.tools.enumeration;

/**
 * This enumeration is used to list the different Enconding
 * available in the mobile App
 * @author Avanzino Aurélien - Gourdon Stéphanie
 * @since 31/03/2021
 * @version 1.0
 */
public enum Encoding {
    BASE64("base64"),
    HEXA("hex"),
    PERSO("perso");

    private String code;

    Encoding(String code){this.code = code;}

    public String getCode(){return code;}
}
