package edu.uga.miage.wheaterapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import org.jetbrains.annotations.NotNull;

import edu.uga.miage.wheaterapp.back.Initializer;
import edu.uga.miage.wheaterapp.back.Interfaces.IQuery;
import edu.uga.miage.wheaterapp.back.weather.WeatherRoutes;
import edu.uga.miage.wheaterapp.back.weather.api.query.WeatherQuery;
import edu.uga.miage.wheaterapp.back.weather.villeManager.VilleFavoris;
import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;
import edu.uga.miage.wheaterapp.back.tools.support.StringHelper;
import edu.uga.miage.wheaterapp.back.weather.api.response.*;
import edu.uga.miage.wheaterapp.back.weather.api.retrofit.*;
import edu.uga.miage.wheaterapp.back.weather.villeManager.VilleSearch;
import edu.uga.miage.wheaterapp.ui.main.activity.HomeActivity;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {
    private WeatherResponse weatherResponse;
    private ForecastResponse forecastResponse;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        final Handler handler = new Handler();
        handler.postDelayed(changeActivity(), 2000L);
    }

    private void init(){
        Initializer.initialize(getResources().openRawResource(R.raw.favoris));
        LogHelper.Info("Chargement de la ville intiale...");
        getInitialTownForecast(); getInitialTownWeather();
    }

    private Runnable changeActivity(){
        return () -> {
            init();
            Intent intent = new Intent(MainActivity.this, HomeActivity.class);
            //Bundle bundle = new Bundle();

            startActivity(intent);
        };
    }

    private void getInitialTownWeather(){
        /*Thread thread = new Thread(() -> {
            IQuery query = new WeatherQuery("Grenoble", null, null);
            WeatherResponse response = WeatherRoutes.GETCityCurrentWeather(query);
        });
        thread.start();*/
        WeatherService weatherService = WeatherClient.getInstance().create(WeatherService.class);
        weatherService.getWeatherById(3014728, "c03eaf8d897dda83b4b78f0eba552ea2").enqueue(new Callback<WeatherResponse>() {
            @Override
            public void onResponse(Call<WeatherResponse> call, Response<WeatherResponse> response) {
                if(response.isSuccessful() && response.body() != null){
                    LogHelper.Info("(CurrentWeather) Recuperation des donnees reussies !");
                    weatherResponse = response.body();
                }
                else LogHelper.Warning("(CurrentWeather) Oops something wrong !");
            }

            @Override
            public void onFailure(Call<WeatherResponse> call, Throwable t) {
                LogHelper.Error("(CurrentWeather) Impossible de charger les donnees de la ville !");
                System.out.print(StringHelper.throwableToString(t));
            }
        });
    }

    private void getInitialTownForecast(){
        WeatherService weatherService = WeatherClient.getInstance().create(WeatherService.class);
        weatherService.getForecastById(3014728, "c03eaf8d897dda83b4b78f0eba552ea2").enqueue(new Callback<ForecastResponse>() {
            @Override
            public void onResponse(Call<ForecastResponse> call, Response<ForecastResponse> response) {
                if(response.isSuccessful() && response.body() != null){
                    LogHelper.Info("(ForecastWeather) Recuperation des donnees reussies !");
                    forecastResponse = response.body();
                }
                else LogHelper.Warning("(ForecastWeather) Oops something wrong !");
            }

            @Override
            public void onFailure(Call<ForecastResponse> call, Throwable t) {
                LogHelper.Error("(ForecastWeather) Impossible de charger les donnees de la ville !");
                LogHelper.Error(StringHelper.throwableToString(t));
            }
        });
    }

}