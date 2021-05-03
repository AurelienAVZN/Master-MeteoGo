package edu.uga.miage.wheaterapp.back;

import android.content.Context;

import java.util.concurrent.atomic.AtomicReference;

import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;
import edu.uga.miage.wheaterapp.back.weather.WeatherRoutes;
import edu.uga.miage.wheaterapp.back.weather.api.query.CommonQuery;
import edu.uga.miage.wheaterapp.back.weather.api.query.ForecastQuery;
import edu.uga.miage.wheaterapp.back.weather.api.query.WeatherQuery;
import edu.uga.miage.wheaterapp.back.weather.api.response.ForecastResponse;
import edu.uga.miage.wheaterapp.back.weather.api.response.WeatherResponse;
import edu.uga.miage.wheaterapp.back.weather.profilManager.Profil;

public class Initializer {
    public static void initialize(Context context, WeatherResponse weatherResponse, ForecastResponse forecastResponse){
        LogHelper.Info("Lancement de l'initialisation...");
        loadingFavoris(context);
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

    public static WeatherResponse loadingCurrentWeather(){
        AtomicReference<WeatherResponse> weatherResponse = new AtomicReference<>();
        getWeatherData(() -> {
            CommonQuery query = new WeatherQuery(3014728);
            weatherResponse.set(WeatherRoutes.GETCityCurrentWeather(query));
        });
       return weatherResponse.get();
    }

    public static ForecastResponse loadingForecastWeather(){
        AtomicReference<ForecastResponse> forecastResponse = new AtomicReference<>();
        getWeatherData(() -> {
            CommonQuery query = new ForecastQuery(3014728);
            forecastResponse.set(WeatherRoutes.GETCityForecast(query));
        });
        return forecastResponse.get();
    }

    private static void getWeatherData(Runnable runnable){
        Thread thread = new Thread(runnable);
        thread.setDaemon(true); thread.start();
        try{
            //ONLY FOR DEBUG
            thread.join();
            //thread.join(1000);
        }
        catch (InterruptedException e) { LogHelper.Error("Erreur lors de l'attente du Thread" + thread.getName(), e);}
    }
}
