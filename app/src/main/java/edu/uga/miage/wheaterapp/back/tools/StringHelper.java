package edu.uga.miage.wheaterapp.back.tools;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

/**
 * @author Avanzino Aurélien - Gourdon Stéphanie
 * @since 31/03/2021
 * @version 1.0
 */
public class StringHelper {

    public static String streamToString(InputStream stream) throws Exception{
        String result = ""; String line = "";
        BufferedReader reader = new BufferedReader(new InputStreamReader(stream));
        while ((line = reader.readLine()) != null) { result += line; }
        return result;
    }

    public static String fileToString(){
        //TODO
        return null;
    }

    public static boolean isNullOrEmpty(){
        return false;
    }

    public static boolean isNullOrWhiteSpace(String text){
        return false;
    }
}