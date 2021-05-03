package edu.uga.miage.wheaterapp.ui.main.fragment.forecast;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

import edu.uga.miage.wheaterapp.R;
import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;
import edu.uga.miage.wheaterapp.back.tools.support.StringHelper;
import edu.uga.miage.wheaterapp.back.weather.api.response.ForecastResponse;
import edu.uga.miage.wheaterapp.back.weather.api.retrofit.WeatherClient;
import edu.uga.miage.wheaterapp.back.weather.api.retrofit.WeatherService;
import edu.uga.miage.wheaterapp.back.weather.object.List;
import edu.uga.miage.wheaterapp.back.weather.profilManager.Profil;
import edu.uga.miage.wheaterapp.back.weather.profilManager.Ville;
import edu.uga.miage.wheaterapp.ui.main.activity.HomeActivity;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CityForecastFragment extends Fragment {
    ImageView favorisIcon; ImageView refreshIcon;
    TextView cityName; ForecastFragment forecastFragment;

    public CityForecastFragment() {   }

    public static CityForecastFragment newInstance() { return new CityForecastFragment(); }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @SuppressLint("ClickableViewAccessibility")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_city_forecast, container, false);
        //RECUPERATION DES ELEMENTS DANS LA VUE
        favorisIcon = view.findViewById(R.id.favorisForecast);
        refreshIcon = view.findViewById(R.id.refreshForecast);
        cityName = view.findViewById(R.id.cityForecast);
        //TRAITEMENT SUR LES ELEMENTS
        setData(); setClickListeners(); initFragment();
        return view;
    }

    private void initFragment(){
        forecastFragment = new ForecastFragment();
        changedFragment(forecastFragment);
    }

    private void changedFragment(Fragment fragment){
        FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
        fragmentTransaction.replace(R.id.recyclerForecast, fragment);
        fragmentTransaction.commit();
    }

    private void setData(){
        cityName.setText(getCityName());
        if(Profil.getInstance().inFavoris(forecastResponseToVille())){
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
                    Profil.getInstance().deleteFavorisById(forecastResponseToVille());
                    break;
                case R.drawable.starempty:
                    favorisIcon.setTag(R.drawable.star);
                    favorisIcon.setImageResource(R.drawable.star);
                    Profil.getInstance().addFavoris(forecastResponseToVille());
                    break;
                default: break;
            }
        });
        refreshIcon.setOnClickListener(v -> { refresh(); });
    }

    private String getCityName(){return ((HomeActivity)getActivity()).getForecastWeather().getCity().getName(); }

    private int getCityId(){ return (int)((HomeActivity)getActivity()).getForecastWeather().getCity().getId(); }

    private Ville forecastResponseToVille(){
        ForecastResponse cityWeather = ((HomeActivity)getActivity()).getForecastWeather();
        Ville result = new Ville((int)cityWeather.getCity().getId(), cityWeather.getCity().getName(), cityWeather.getCity().getCountry());
        return result;
    }

    private java.util.List<List> getWeatherList(){
        List[] weathers = ((HomeActivity)getActivity()).getForecastWeather().getList();
        ArrayList<List> result = new ArrayList<>();
        for (List l: weathers){ result.add(l); }
        return result;
    }

    private void refresh(){
        LogHelper.Info("Rafrachissement de la page...");
        WeatherService weatherService = WeatherClient.getInstance().create(WeatherService.class);
        weatherService.getForecastById(getCityId(), "c03eaf8d897dda83b4b78f0eba552ea2", "metric").enqueue(new Callback<ForecastResponse>() {
            @Override
            public void onResponse(Call<ForecastResponse> call, Response<ForecastResponse> response) {
                if(response.isSuccessful() && response.body() != null){
                    ((HomeActivity)getActivity()).setForecastWeather(response.body());
                    setData(); forecastFragment.refreshAdatper();
                    //TODO
                }
                else LogHelper.Warning("(CurrentWeather) Oops something wrong !");
            }

            @Override
            public void onFailure(Call<ForecastResponse> call, Throwable t) {
                LogHelper.Error("(CurrentWeather) Impossible de charger les donnees de la ville !");
                System.out.print(StringHelper.throwableToString(t));
            }
        });
    }
}