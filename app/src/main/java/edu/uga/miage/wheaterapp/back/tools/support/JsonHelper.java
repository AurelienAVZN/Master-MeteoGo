package edu.uga.miage.wheaterapp.back.tools.support;

import com.google.gson.*;
import java.io.InputStream;
import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;
import edu.uga.miage.wheaterapp.back.weather.api.query.WeatherQuery;
import edu.uga.miage.wheaterapp.back.weather.api.response.WeatherResponse;

/**
 * This class is an helper class for the Json format and their uses.
 * This class can do serialization and transform some type of object into
 * a json object.
 * @implSpec This class must stay a static class
 * @author Avanzino Aurélien - Gourdon Stéphanie
 * @since 01/04/2021
 * @version 1.0
 * @see JsonObject
 */
public class JsonHelper {

    public static WeatherResponse JsonToWeather(JsonObject json){ return (WeatherResponse)JsonToObject(json, WeatherResponse.class); }

    public static JsonObject parseStream(InputStream stream) { return parseString(StringHelper.streamToString(stream)); }

    public static JsonObject objectToJson(Object object){
        JsonElement result = new Gson().toJsonTree(object);
        return result.getAsJsonObject();
    }

    public static JsonObject objectToJson(Object object, Class typeOfObject){
        JsonElement result = new Gson().toJsonTree(object, typeOfObject);
        return result.getAsJsonObject();
    }

    public static JsonObject parseString(String parsableText) {
        JsonObject result = null;
        try{
            JsonElement element = JsonParser.parseString(parsableText);
            result = element.getAsJsonObject();
        }
        catch (JsonParseException jpe){ LogHelper.Error("Erreur lors du parsage du string json !", jpe); }
        return result;
    }

    public static Object JsonToObject(JsonObject json, Class typeObject){
        Object result = null;
        try{ result = new Gson().fromJson(json, typeObject); }
        catch (JsonSyntaxException jse){ LogHelper.Error("Erreur lors de la serialisation du Json !", jse); }
        return result;
    }

    public static String objectToJsonString(Object object){
        Gson gson = new Gson();
        return gson.toJson(object);
    }

    public static Object JsonStringToObject(String jsonString, Class typeObject){
        Object result = null;
        JsonObject json = parseString(jsonString);
        if(json != null){ result = JsonToObject(json, typeObject);}
        return result;
    }
}
