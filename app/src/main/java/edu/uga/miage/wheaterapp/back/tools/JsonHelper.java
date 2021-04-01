package edu.uga.miage.wheaterapp.back.tools;

import com.google.gson.*;

public class JsonHelper {
    private static volatile JsonHelper instance = null;
    private static JsonParser parser;
    private static GsonBuilder builder = new GsonBuilder();

    private JsonHelper() {
        builder.serializeNulls(); builder.disableHtmlEscaping();
        builder.setPrettyPrinting();
    }

    public static JsonObject parseString(String parsableText){
        JsonElement fdp = JsonParser.parseString(parsableText);
        return fdp.getAsJsonObject();
    }
}
