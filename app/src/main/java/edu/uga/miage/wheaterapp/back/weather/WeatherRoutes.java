package edu.uga.miage.wheaterapp.back.weather;

import com.google.gson.JsonObject;

import org.json.JSONObject;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import edu.uga.miage.wheaterapp.back.tools.JsonHelper;
import edu.uga.miage.wheaterapp.back.tools.StringHelper;

/**
 * This class is here in order to allow the rest of the application
 * to call easily the OpenWeather API without taking in count all the
 * different parameters if we don't want.
 * @implSpec For now, the API returns only the response under JSON Format
 * @implNote Maybe after the main function develop try to add the XML/HTML Format
 * @author Avanzino Aurélien - Gourdon Stéphanie
 * @since 31/03/2021
 * @version 1.0
 */
public final class WeatherRoutes {
    private static String apiBase = "http://api.openweathermap.org/data/2.5/weather?q=";
    private static String apiForecast = "http://api.openweathermap.org/data/2.5/forecast?q=";
    private static final String WEATHER_API_ID = "c03eaf8d897dda83b4b78f0eba552ea2";
    private static final String DEFAULT_CITY = "Grenoble";
    private static final String DEFAULT_COUNTRY = "fr";

    /* *************************************************** */
    /* ALL THE ROUTES TO GET THE CURRENT WEATHER OF A CITY */
    /* **************************************************  */

    private static HttpURLConnection HttpRequest(String url){
        HttpURLConnection request = null;
        try{ request = (HttpURLConnection)(new URL(url).openConnection()); }
        catch (Exception e){ e.printStackTrace(); }
        return request;
    }

    /**
     * Call the route of OpenWeather API with the default value in order to
     * get the
     * @return The current weather of the default city chosen (Grenoble,fr)
     */
    private static JsonObject currentDefaultCityWeather() throws Exception{
        JsonObject response = null;
        HttpURLConnection request = HttpRequest(apiBase + DEFAULT_CITY + "," + DEFAULT_COUNTRY + "&appid=" + WEATHER_API_ID);
        if(request != null){ //Appel de temps par defaut
            if(request.getResponseCode() == 200){
                String JsonString = StringHelper.streamToString(request.getInputStream());
                response = JsonHelper.parseString(JsonString);
            }
            else{
                //TODO
            }
            request.disconnect();
        }
        return response;
    }

    public static JsonObject cuCityWeather(String town) throws Exception{
        JsonObject response = null;
        if(town == null){
            response = currentDefaultCityWeather();
        }
        else{
            //TODO
        }
        return response;
    }

    public static JSONObject cuCityWeather(String town, String countryCode){
        return null;
    }

    public static JSONObject cuCityWeather(String town, String countryCode, String stateCode){
        return null;
    }

    /* *************************************************** */
    /* ALL THE ROUTES TO GET THE CURRENT WEATHER OF A CITY */
    /* **************************************************  */
}
