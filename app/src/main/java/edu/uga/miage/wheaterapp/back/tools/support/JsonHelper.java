package edu.uga.miage.wheaterapp.back.tools.support;

import com.google.gson.*;
import java.io.IOException;
import java.io.InputStream;

import edu.uga.miage.wheaterapp.back.tools.support.StringHelper;
import edu.uga.miage.wheaterapp.back.weather.object.Weather;

/**
 * @author Avanzino Aurélien - Gourdon Stéphanie
 * @since 01/04/2021
 * @version 1.0
 */
public class JsonHelper {
    /*private static volatile JsonHelper instance = null;
    private static JsonParser parser;
    private static GsonBuilder builder = new GsonBuilder();*/

    /*private JsonHelper() {
        builder.serializeNulls(); builder.disableHtmlEscaping();
        builder.setPrettyPrinting();
    }*/

    public static JsonObject parseString(String parsableText) throws IllegalStateException, JsonParseException{
        JsonElement fdp = JsonParser.parseString(parsableText);
        return fdp.getAsJsonObject();
    }

    public static JsonObject parseStream(InputStream stream) throws IOException, NullPointerException {
         return parseString(StringHelper.streamToString(stream));
    }

    public static Weather JsonToWeather(JsonObject json){
        return null; //TODO
    }
}
