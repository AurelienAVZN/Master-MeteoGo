package edu.uga.miage.wheaterapp.back.weather;

import com.google.gson.JsonObject;
import java.net.HttpURLConnection;
import edu.uga.miage.wheaterapp.back.Interfaces.IQuery;
import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;
import edu.uga.miage.wheaterapp.back.tools.support.JsonHelper;
import edu.uga.miage.wheaterapp.back.tools.support.StringHelper;
import edu.uga.miage.wheaterapp.back.tools.http.HttpHelper;
import edu.uga.miage.wheaterapp.back.weather.api.query.CommonQuery;
import edu.uga.miage.wheaterapp.back.weather.api.response.ForecastResponse;
import edu.uga.miage.wheaterapp.back.weather.api.response.WeatherResponse;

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
    private static final String WEATHER_API_ID = "c03eaf8d897dda83b4b78f0eba552ea2";
    private static final String DEFAULT_CITY = "Grenoble";
    private static final String DEFAULT_COUNTRY = "fr";

    private static JsonObject GETAPI(CommonQuery query){
        HttpURLConnection http = null;
        if(!query.isEmpty()) http = HttpHelper.httpRequest(query.toStringQuery() + WEATHER_API_ID + "&units=" + query.getUnitString());
        else if(query.haveId()) http = HttpHelper.httpRequest(query.toStringIdQuery() + WEATHER_API_ID + "&units=" + query.getUnitString());
        else LogHelper.Warning("Query null ou vide... Annulation de la requête Http !");
        return HttpHelper.treatRequest(http);
    }

    public static WeatherResponse GETCityCurrentWeather(CommonQuery query) {
        JsonObject response = GETAPI(query);
        return (WeatherResponse) JsonHelper.JsonToObject(response, WeatherResponse.class);
    }

    public static ForecastResponse GETCityForecast(CommonQuery query){
        JsonObject response = GETAPI(query);
        return (ForecastResponse)JsonHelper.JsonToObject(response, ForecastResponse.class);
    }

    @Deprecated
    public static JsonObject GETCityCurrentWeather(String town) {
        HttpURLConnection http = null;
        if(StringHelper.isNullOrWhiteSpace(town)){
            LogHelper.Info("Champ town vide ! Chargement de la ville par defaut...");
            http = HttpHelper.httpRequest(apiBase + DEFAULT_CITY + "," + DEFAULT_COUNTRY + "&appid=" + WEATHER_API_ID);
        }
        else{ http = HttpHelper.httpRequest(apiBase + town + "&appid=" + WEATHER_API_ID); }
        return HttpHelper.treatRequest(http);
    }
}
