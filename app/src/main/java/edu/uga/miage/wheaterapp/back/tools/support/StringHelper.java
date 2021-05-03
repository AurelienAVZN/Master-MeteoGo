package edu.uga.miage.wheaterapp.back.tools.support;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;

/**
 * @author Avanzino Aurélien - Gourdon Stéphanie
 * @since 31/03/2021
 * @version 1.0
 */
public class StringHelper {

    //TODO Modifier les tests unitaires associées
    public static String streamToString(InputStream stream) {
        String result = ""; String line = "";
        try{
            BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
            while ((line = reader.readLine()) != null) { result += line; }
        }
        catch (Exception e){ LogHelper.Error("Erreur lors du parsage du stream !", e); }
        return result;
    }

    public static boolean isNullOrEmpty(String text){ return text == null || text.isEmpty(); }

    public static boolean isNullOrWhiteSpace(String text){
        boolean result = true;
        if(!(result = isNullOrEmpty(text))){
            String[] splitedText = text.split(" ");
            result = splitedText.length == 0;
        }
        return result;
    }

    /**
     * Return true is all the list is null or empty
     * @param texts
     * @return
     */
    public static boolean listIsNullOrEmpty(String... texts){
        boolean result = true;
        for(String text: texts){
            if(result){ result = isNullOrEmpty(text); }
        }
        return result;
    }

    public static boolean listIsNullOrWhiteSpace(String... texts){
        boolean result = true;
        for(String text: texts){
            if(result){ result = isNullOrWhiteSpace(text); }
        }
        return result;
    }

    public static String exceptionToString(Exception e){
        String result = e + "\n";
        int length = e.getStackTrace().length < 15 ? e.getStackTrace().length : 15;
        for(int i = 0; i < length ; i++){ result += "at. " + e.getStackTrace()[i] + "\n"; }
        return result;
    }

    public static String throwableToString(Throwable t){
        String result = "";
        for(int i = 0; i < 15 ; i++){ result += "at. " + t.getStackTrace()[i] + "\n"; }
        return result;
    }
}