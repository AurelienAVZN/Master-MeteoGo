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
import edu.uga.miage.wheaterapp.ui.main.service.SaveService;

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
        startService(new Intent(getBaseContext(), SaveService.class));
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
}