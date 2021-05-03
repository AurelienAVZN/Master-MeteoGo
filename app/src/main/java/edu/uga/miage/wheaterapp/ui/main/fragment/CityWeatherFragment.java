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
import edu.uga.miage.wheaterapp.back.weather.object.Main;
import edu.uga.miage.wheaterapp.back.weather.object.Wind;
import edu.uga.miage.wheaterapp.back.weather.profilManager.Profil;
import edu.uga.miage.wheaterapp.back.weather.profilManager.Ville;
import edu.uga.miage.wheaterapp.ui.main.activity.HomeActivity;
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
        setData(); setClickListeners();
        return view;
    }

    @SuppressLint("SetTextI18n")
    private void setData(){
        cityName.setText(getCityName());
        tempActuel.setText(getMain().getTemp() + "°C");
        tempMinMax.setText(getMain().getTempMin() + "°C / " + getMain().getTempMax() + "°C");
        tempRessentie.setText(getMain().getFeelsLike()+"°C");
        humidity.setText(""+getMain().getHumidity()+"%");
        windSpeed.setText(getWind().getSpeed() + " m/s");
        airPressure.setText(""+getMain().getPressure());
        visibility.setText(""+getVisibility());
        if(Profil.getInstance().inFavoris(WeatherResponseToVille())){
            favorisIcon.setTag(R.drawable.star);
            favorisIcon.setImageResource(R.drawable.star);
        }
        else {
            favorisIcon.setTag(R.drawable.starempty);
            favorisIcon.setImageResource(R.drawable.starempty);
        }
    }

    private void setClickListeners(){
        favorisIcon.setOnClickListener(v -> {
            Integer integer = (Integer)favorisIcon.getTag();
            integer = integer == null ? 0 : integer;
            switch (integer){
                case R.drawable.star:
                    favorisIcon.setTag(R.drawable.starempty);
                    favorisIcon.setImageResource(R.drawable.starempty);
                    Profil.getInstance().deleteFavorisById(WeatherResponseToVille());
                    break;
                case R.drawable.starempty:
                    favorisIcon.setTag(R.drawable.star);
                    favorisIcon.setImageResource(R.drawable.star);
                    Profil.getInstance().addFavoris(WeatherResponseToVille());
                    break;
                default: break;
            }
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

    private void refresh(){
        LogHelper.Info("Rafrachissement de la page...");
        WeatherService weatherService = WeatherClient.getInstance().create(WeatherService.class);
        weatherService.getWeatherById(getCityId(), "c03eaf8d897dda83b4b78f0eba552ea2", "metric").enqueue(new Callback<WeatherResponse>() {
            @Override
            public void onResponse(Call<WeatherResponse> call, Response<WeatherResponse> response) {
                if(response.isSuccessful() && response.body() != null){
                    ((HomeActivity)getActivity()).setCurrentWeather(response.body()); setData();
                    Toast.makeText(getActivity().getApplicationContext(), "Rafraichissement réussi !", Toast.LENGTH_LONG); //Fonctionne pas ????
                }
                else {
                    LogHelper.Warning("(CurrentWeather) Oops something wrong !");
                    Toast.makeText(getActivity().getApplicationContext(), "Erreur Rafraichissement !", Toast.LENGTH_LONG); //Fonctionne pas ????
                }
            }

            @Override
            public void onFailure(Call<WeatherResponse> call, Throwable t) {
                LogHelper.Error("(CurrentWeather) Impossible de charger les donnees de la ville !");
                System.out.print(StringHelper.throwableToString(t));
                Toast.makeText(getActivity().getApplicationContext(), "Erreur Rafraichissement !", Toast.LENGTH_LONG); //Fonctionne pas ????
            }
        });
    }
}