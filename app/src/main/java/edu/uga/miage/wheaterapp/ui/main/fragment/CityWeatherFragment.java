package edu.uga.miage.wheaterapp.ui.main.fragment;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import edu.uga.miage.wheaterapp.R;
import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;
import edu.uga.miage.wheaterapp.back.tools.support.StringHelper;
import edu.uga.miage.wheaterapp.back.weather.api.response.WeatherResponse;
import edu.uga.miage.wheaterapp.back.weather.api.retrofit.WeatherClient;
import edu.uga.miage.wheaterapp.back.weather.api.retrofit.WeatherService;
import edu.uga.miage.wheaterapp.back.weather.enumeration.MeteoEnum;
import edu.uga.miage.wheaterapp.back.weather.object.Main;
import edu.uga.miage.wheaterapp.back.weather.object.Weather;
import edu.uga.miage.wheaterapp.back.weather.object.Wind;
import edu.uga.miage.wheaterapp.back.weather.profilManager.Ville;
import edu.uga.miage.wheaterapp.ui.main.activity.HomeActivity;
import edu.uga.miage.wheaterapp.ui.main.helper.FavorisIconHelper;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CityWeatherFragment extends Fragment {
    ImageView favorisIcon; TextView cityName;
    TextView tempMinMax; TextView tempActuel;
    ImageView imgMeteo; ImageView refreshIcon;
    TextView humidity; TextView airPressure;
    TextView visibility; TextView windSpeed;
    TextView tempRessentie;

    public CityWeatherFragment() {  }

    public static CityWeatherFragment newInstance() { return new CityWeatherFragment(); }

    @Override
    public void onCreate(Bundle savedInstanceState) { super.onCreate(savedInstanceState); }

    @SuppressLint("SetTextI18n")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_city_weather, container, false);
        //RECUPERATION DES ELEMENTS DANS LA VUE
        favorisIcon = view.findViewById(R.id.addToFavoris);
        cityName = view.findViewById(R.id.villename);
        tempMinMax = view.findViewById(R.id.tempminmax);
        tempActuel = view.findViewById(R.id.temp_actuel);
        imgMeteo = view.findViewById(R.id.imgMeteo);
        refreshIcon = view.findViewById(R.id.refreshIcon);
        tempRessentie = view.findViewById(R.id.tempRessentie);
        humidity = view.findViewById(R.id.humidity);
        windSpeed = view.findViewById(R.id.windSpeed);
        visibility = view.findViewById(R.id.visibilty);
        airPressure = view.findViewById(R.id.airPressure);

        //TRAITEMENT SUR LES ELEMENTS
        if(((HomeActivity)getActivity()).getCurrentWeather() != null) setData();
        setClickListeners();
        return view;
    }

    @SuppressLint("SetTextI18n")
    private void setData(){
        MeteoEnum meteo = MeteoEnum.getCountryFromValue(getWeather().getMain());
        cityName.setText(getCityName());
        tempActuel.setText(getMain().getTemp() + "°C");
        tempMinMax.setText(getMain().getTempMin() + "°C / " + getMain().getTempMax() + "°C");
        tempRessentie.setText(getMain().getFeelsLike()+"°C");
        humidity.setText(""+getMain().getHumidity()+"%");
        windSpeed.setText(getWind().getSpeed() + " m/s");
        airPressure.setText(""+getMain().getPressure());
        visibility.setText(""+getVisibility());
        imgMeteo.setImageResource(meteo.getPicture());
        FavorisIconHelper.initIcon(getActivity().getApplicationContext(), favorisIcon, WeatherResponseToVille());
    }

    private void setClickListeners(){
        favorisIcon.setOnClickListener(v -> {
            FavorisIconHelper.changeIcon(getActivity().getApplicationContext(), favorisIcon, WeatherResponseToVille());
        });
        refreshIcon.setOnClickListener(v -> { refresh(); });
    }

    private Ville WeatherResponseToVille(){
        WeatherResponse cityWeather = ((HomeActivity)getActivity()).getCurrentWeather();
        Ville result = new Ville(cityWeather.getId(), cityWeather.getName(), cityWeather.getSys().getCountry());
        return result;
    }

    private Main getMain(){ return ((HomeActivity)getActivity()).getCurrentWeather().getMain(); }

    private Wind getWind(){ return ((HomeActivity)getActivity()).getCurrentWeather().getWind(); }

    private int getVisibility(){ return ((HomeActivity)getActivity()).getCurrentWeather().getVisibility(); }

    private String getCityName(){ return ((HomeActivity)getActivity()).getCurrentWeather().getName(); }

    private int getCityId(){ return ((HomeActivity)getActivity()).getCurrentWeather().getId(); }

    private Weather getWeather(){ return ((HomeActivity)getActivity()).getCurrentWeather().getWeather()[0] ;}

    private void refresh(){
        LogHelper.Info("Rafrachissement de la page...");
        WeatherService weatherService = WeatherClient.getInstance().create(WeatherService.class);
        weatherService.getWeatherById(getCityId(), "c03eaf8d897dda83b4b78f0eba552ea2", "metric").enqueue(new Callback<WeatherResponse>() {
            @Override
            public void onResponse(Call<WeatherResponse> call, Response<WeatherResponse> response) {
                if(response.isSuccessful() && response.body() != null){
                    ((HomeActivity)getActivity()).setCurrentWeather(response.body()); setData();
                    Toast.makeText(getContext(), "Rafraichissement réussi !", Toast.LENGTH_LONG); //Fonctionne pas ????
                }
                else {
                    LogHelper.Warning("(CurrentWeather) Oops something wrong !");
                    Toast.makeText(getContext(), "Erreur Rafraichissement !", Toast.LENGTH_LONG); //Fonctionne pas ????
                }
            }

            @Override
            public void onFailure(Call<WeatherResponse> call, Throwable t) {
                LogHelper.Error("(CurrentWeather) Impossible de charger les donnees de la ville !");
                System.out.print(StringHelper.throwableToString(t));
                Toast.makeText(getContext(), "Erreur Rafraichissement !", Toast.LENGTH_LONG); //Fonctionne pas ????
            }
        });
    }
}