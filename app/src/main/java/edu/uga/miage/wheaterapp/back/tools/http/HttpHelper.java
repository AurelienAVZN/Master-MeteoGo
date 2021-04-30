package edu.uga.miage.wheaterapp.back.tools.http;

import com.google.gson.JsonObject;
import java.net.HttpURLConnection;
import java.net.URL;
import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;
import edu.uga.miage.wheaterapp.back.tools.support.JsonHelper;
import edu.uga.miage.wheaterapp.back.weather.api.response.ForecastResponse;
import edu.uga.miage.wheaterapp.back.weather.api.response.WeatherResponse;

/**
 * @author Avanzino Aurélien - Gourdon Stéphanie
 * @since 02/04/2021
 * @version 1.0
 */
public class HttpHelper {

    public static WeatherResponse treatWeatherRequest(HttpURLConnection http){
        JsonObject tmp = treatRequest(http);
        return JsonHelper.JsonToWeather(tmp);
    }

    public static ForecastResponse treatForecastRequest(HttpURLConnection http){ //TODO A voir ajouter fonction dans jsonhelper
        JsonObject tmp = treatRequest(http);
        return (ForecastResponse)JsonHelper.JsonToObject(tmp, ForecastResponse.class);
    }

    public static HttpURLConnection httpRequest(String url){
        HttpURLConnection request = null;
        try{
            LogHelper.Info("Etablissement de la connexion HTTP...");
            LogHelper.Info("Adresse de connexion => " + url);
            request = (HttpURLConnection)(new URL(url).openConnection());
        }
        catch (Exception e){ LogHelper.Error("Erreur lors de l'ouverture de la connexion !", e); }
        return request;
    }

    public static JsonObject treatRequest(HttpURLConnection http) {
        JsonObject result = null;
        try{
            if(http != null){
                if(HttpCode.getHttpCode(http.getResponseCode()) == HttpCode.OK){
                    LogHelper.Info("Requete HTTP reussi ! Récupération des données...");
                    result = JsonHelper.parseStream(http.getInputStream());
                }
                else if (http.getResponseCode() >= 400){
                    HttpCode codeError = HttpCode.getHttpCode(http.getResponseCode());
                    LogHelper.Error("La requete HTTP a renvoye une erreur ! =>" + codeError.getCodeNumber() + " : " + codeError.getCode());
                    //TODO Faire des traitements en fonction du code reponse de la requete HTTP
                }
                http.disconnect(); //TODO Ajouter log mais avant optimiser l'utilisation de l'instance
            }
        }
        catch (Exception e){
            //LogHelper.Error("Erreur lors du traitement de la requete http !", e);
            LogHelper.Error("Erreur lors du traitement de la requete http !");
            e.printStackTrace();
        }
        return result;
    }
}
