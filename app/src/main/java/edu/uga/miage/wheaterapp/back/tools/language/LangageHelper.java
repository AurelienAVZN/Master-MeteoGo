package edu.uga.miage.wheaterapp.back.tools.language;

/**
 * @author Avanzino Aurélien - Gourdon Stéphanie
 * @since 31/03/2021
 * @version 1.0
 */
public class LangageHelper {
    private static String appLanguage = "Fr";

    public static String getLanguage(){return appLanguage;}

    public static String getMachineLanguage(){return System.getProperty("user.language");}

    public static void setLanguage(String language){appLanguage = language;}
}
