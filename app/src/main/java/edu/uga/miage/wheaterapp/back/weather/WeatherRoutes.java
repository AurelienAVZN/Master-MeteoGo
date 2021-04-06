package edu.uga.miage.wheaterapp.back.weather;

import com.google.gson.JsonObject;
import org.json.JSONObject;
import java.net.HttpURLConnection;

import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;
import edu.uga.miage.wheaterapp.back.tools.support.StringHelper;
import edu.uga.miage.wheaterapp.back.tools.http.HttpHelper;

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
    public static JsonObject cuCityWeather(String town) throws Exception{
        HttpURLConnection http = null;
        if(StringHelper.isNullOrWhiteSpace(town)){
            LogHelper.Info("Champ town vide ! Chargement de la ville par defaut...");
            http = HttpHelper.httpRequest(apiBase + DEFAULT_CITY + "," + DEFAULT_COUNTRY + "&appid=" + WEATHER_API_ID);
        }
        else{ http = HttpHelper.httpRequest(apiBase + town + "&appid=" + WEATHER_API_ID); }
        return HttpHelper.treatRequest(http);
    }

    public static JsonObject cuCityWeather(String town, String countryCode) throws Exception{
        HttpURLConnection http = null;
        if(!StringHelper.isNullOrWhiteSpace(town)){
            String options = StringHelper.isNullOrWhiteSpace(countryCode) ? "" : ","+countryCode;
            http = HttpHelper.httpRequest(apiBase + town + countryCode + "&appid=" + WEATHER_API_ID);
        }
        else{ LogHelper.Warning("Le champ town n'est pas renseigne. Risque de resultat null !"); }
        return HttpHelper.treatRequest(http);
    }

    public static JsonObject cuCityWeather(String town, String countryCode, String stateCode) throws Exception{
        HttpURLConnection http = null;
        if(!StringHelper.isNullOrWhiteSpace(town)){

        }
        else{ LogHelper.Warning("Le champ town n'est pas renseigne. Risque de resultat null !"); }
        return HttpHelper.treatRequest(http);
    }
}
