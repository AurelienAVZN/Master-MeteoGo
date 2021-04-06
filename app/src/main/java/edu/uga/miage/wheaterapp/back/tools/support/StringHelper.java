package edu.uga.miage.wheaterapp.back.tools.support;

import java.io.BufferedReader;
import java.io.IOException;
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
        catch (Exception e){ LogHelper.Error("", e); }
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

    //TODO Ajouter le test unitaire de la fonction dans la classe test associée
    public static String exceptionToString(Exception e){
        String result = e.getMessage() + "\n";
        for(StackTraceElement trace: e.getStackTrace()){ result += trace + "\n"; }
        return result;
    }
}