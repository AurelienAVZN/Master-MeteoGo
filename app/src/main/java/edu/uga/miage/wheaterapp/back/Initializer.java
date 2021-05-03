package edu.uga.miage.wheaterapp.back;

import android.content.Context;
import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;
import edu.uga.miage.wheaterapp.back.weather.api.response.ForecastResponse;
import edu.uga.miage.wheaterapp.back.weather.api.response.WeatherResponse;
import edu.uga.miage.wheaterapp.back.weather.profilManager.Profil;

public class Initializer {
    public static void initialize(Context context){
        LogHelper.Info("Lancement de l'initialisation...");
        loadingFavoris(context);
        loadingCurrentWeather();
        loadingForecastWeather();
    }

    private static void loadingFavoris(Context context){
        Thread favorisThread = new Thread(() -> {
            LogHelper.Info("Chargement des favoris...");
            Profil.load(context);
            LogHelper.Info("Chargement des favoris reussi !");
        });
        favorisThread.setDaemon(true);
        favorisThread.start();
    }

    private static WeatherResponse loadingCurrentWeather(){
        return null;
    }

    private static ForecastResponse loadingForecastWeather(){
        return null;
    }
}
