package edu.uga.miage.wheaterapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import edu.uga.miage.wheaterapp.back.Initializer;
import edu.uga.miage.wheaterapp.back.Interfaces.IQuery;
import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;
import edu.uga.miage.wheaterapp.back.weather.WeatherRoutes;
import edu.uga.miage.wheaterapp.back.weather.api.query.CommonQuery;
import edu.uga.miage.wheaterapp.back.weather.api.query.ForecastQuery;
import edu.uga.miage.wheaterapp.back.weather.api.query.WeatherQuery;
import edu.uga.miage.wheaterapp.back.weather.api.response.*;
import edu.uga.miage.wheaterapp.ui.main.activity.HomeActivity;
import edu.uga.miage.wheaterapp.ui.main.helper.ActivityHelper;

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
        Initializer.initialize(this, weatherResponse, forecastResponse);
        LogHelper.Info("Chargement de la ville intiale...");
        weatherResponse = Initializer.loadingCurrentWeather();
        forecastResponse = Initializer.loadingForecastWeather();
        /*getWeatherData(() -> {
            CommonQuery query = new WeatherQuery(3014728);
            weatherResponse = WeatherRoutes.GETCityCurrentWeather(query);
        });
        getWeatherData(() -> {
            CommonQuery query = new ForecastQuery(3014728);
            forecastResponse = WeatherRoutes.GETCityForecast(query);
        });*/
    }

    private Runnable changeActivity(){
        return () -> {
            init();
            Intent intent = new Intent(MainActivity.this, HomeActivity.class);
            intent.putExtra("activityName", "MainActivity");
            intent.putExtra("defaultCurrentWeather", weatherResponse);
            intent.putExtra("defaultForecastWeather", forecastResponse);
            startActivity(intent);
        };
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finishAffinity();
        System.exit(0);
    }

    private void getWeatherData(Runnable runnable){
        Thread thread = new Thread(runnable);
        thread.setDaemon(true); thread.start();
        try{
            //ONLY FOR DEBUG
            //thread.join();
            thread.join(1000);
        }
        catch (InterruptedException e) { LogHelper.Error("Erreur lors de l'attente du Thread" + thread.getName(), e);}
    }
}
