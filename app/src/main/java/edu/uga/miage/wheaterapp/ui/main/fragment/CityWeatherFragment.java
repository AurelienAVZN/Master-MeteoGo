package edu.uga.miage.wheaterapp.ui.main.fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import edu.uga.miage.wheaterapp.R;
import edu.uga.miage.wheaterapp.back.weather.api.response.WeatherResponse;

public class CityWeatherFragment extends Fragment {
    private static WeatherResponse currentWeather;

    public CityWeatherFragment() {   }

    public static CityWeatherFragment newInstance(WeatherResponse weather) {
        CityWeatherFragment fragment = new CityWeatherFragment();
        currentWeather = weather; //TODO A voir si utilie ou pas
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) { super.onCreate(savedInstanceState); }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_city_weather, container, false);
    }
}