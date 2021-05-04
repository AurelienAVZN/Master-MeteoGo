package edu.uga.miage.wheaterapp.ui.main.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.Toast;
import edu.uga.miage.wheaterapp.R;
import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;
import edu.uga.miage.wheaterapp.back.tools.support.FileHelper;
import edu.uga.miage.wheaterapp.back.tools.support.StringHelper;
import edu.uga.miage.wheaterapp.back.weather.api.response.*;
import edu.uga.miage.wheaterapp.back.weather.api.retrofit.*;
import edu.uga.miage.wheaterapp.back.weather.profilManager.Profil;
import edu.uga.miage.wheaterapp.back.weather.profilManager.Ville;
import edu.uga.miage.wheaterapp.ui.main.fragment.forecast.CityForecastFragment;
import edu.uga.miage.wheaterapp.ui.main.fragment.CityWeatherFragment;
import edu.uga.miage.wheaterapp.ui.main.fragment.search.SearchFragment;
import edu.uga.miage.wheaterapp.ui.main.helper.ActivityHelper;
import edu.uga.miage.wheaterapp.ui.main.service.SaveService;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeActivity extends AppCompatActivity {
    WeatherResponse currentWeather = null;
    ForecastResponse forecastWeather = null;

    @SuppressLint("ClickableViewAccessibility")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String activityCaller = getIntent().getExtras().getString("activityName");
        if(activityCaller.equals("MainActivity")){
            currentWeather = (WeatherResponse)getIntent().getExtras().get("defaultCurrentWeather");
            forecastWeather = (ForecastResponse)getIntent().getExtras().get("defaultForecastWeather");
        }
        setContentView(R.layout.activity_home);
        initButton();
    }

    @Override
    protected void onResume() {

        if(currentWeather == null || forecastWeather == null){
            currentWeather = (WeatherResponse)FileHelper.deserialize("currentWeather", this);
            forecastWeather = (ForecastResponse)FileHelper.deserialize("forecastWeather", this);
        }
        if(!isMyServiceRunning(SaveService.class)){
            startService(new Intent(getBaseContext(), SaveService.class));
        }
        initFragment();
        super.onResume();
    }

    @Override
    protected void onPause() {
        FileHelper.serialize("currentWeather", currentWeather, this);
        FileHelper.serialize("forecastWeather", forecastWeather, this);
        int countBackStack = getSupportFragmentManager().getBackStackEntryCount();
        if(countBackStack > 0){
            String lastBackStack = getSupportFragmentManager().getBackStackEntryAt((countBackStack-1)).getName();
            if(lastBackStack != null){
                if(lastBackStack.equals("searchresult") || lastBackStack.equals("currentWeather") || lastBackStack.equals("init")) {
                    getSupportFragmentManager().popBackStack();
                }
            }
        }
        super.onPause();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.main_menu, menu);
        return true;
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onOptionsItemSelected(MenuItem item){
        switch(item.getItemId()){
            case R.id.favoriteButton: goToActivty(FavorisActivity.class); break;
            case R.id.searchButton: changedFragment(new SearchFragment(), true); break;
            case R.id.optionsbutton: Toast.makeText(this, "Non disponible actullement", Toast.LENGTH_LONG);break;
            case R.id.profilButton: Toast.makeText(this, "Non disponible actullement", Toast.LENGTH_LONG);break;
            case R.id.exitButton : ActivityHelper.exitApp(this, HomeActivity.this); break;
            default: break;
        }
        return true;
    }

    @Override
    public void onBackPressed(){
        int count = getSupportFragmentManager().getBackStackEntryCount();
        if(count != 0) getSupportFragmentManager().popBackStack();
        else ActivityHelper.exitApp(this, HomeActivity.this);
    }

    @Override
    protected void onDestroy() {
        FileHelper.serialize("currentWeather", currentWeather, this);
        FileHelper.serialize("forecastWeather", forecastWeather, this);
        getIntent().putExtra("activityName", "HomeActivity");
        super.onDestroy();
        //TODO Enregistrement des favoris ?
    }

    public WeatherResponse getCurrentWeather(){ return currentWeather; }

    public ForecastResponse getForecastWeather(){ return forecastWeather; }

    public void setCurrentWeather(WeatherResponse currentWeather){
        this.currentWeather = currentWeather;
        Profil.getInstance().addHistoVille(
                new Ville(currentWeather.getId(), currentWeather.getName(), currentWeather.getSys().getCountry())
        );
    }

    public void setForecastWeather(ForecastResponse forecastWeather){ this.forecastWeather = forecastWeather;}

    private void initFragment(){
        FragmentTransaction fragmentTransaction = getSupportFragmentManager().beginTransaction();
        CityWeatherFragment cityWeatherFragment = CityWeatherFragment.newInstance();
        fragmentTransaction.replace(R.id.fragmentMainContainer, cityWeatherFragment);
        if(getSupportFragmentManager().getBackStackEntryCount() > 0) fragmentTransaction.addToBackStack("init");
        fragmentTransaction.commit();
    }

    private void changedFragment(Fragment fragment, boolean addToBackStack){
        changedFragment(fragment, addToBackStack, null);
    }

    private void changedFragment(Fragment fragment, boolean addToBackStack, String title){
        FragmentTransaction fragmentTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransaction.replace(R.id.fragmentMainContainer, fragment);
        if(addToBackStack)fragmentTransaction.addToBackStack(title);
        fragmentTransaction.commit();
    }

    private void goToActivty(Class<?> activite){
        final Handler handler = new Handler();
        handler.postDelayed(() -> {
            Intent intent = new Intent(HomeActivity.this, activite);
            startActivity(intent);
        }, 50L);
    }

    private void initButton(){
        Button currentButton = findViewById(R.id.currentButton);
        Button forecastButton = findViewById(R.id.forecastButton);
        currentButton.setOnClickListener(v -> {
            CityWeatherFragment currentWeather = new CityWeatherFragment();
            changedFragment(currentWeather, true, "currentWeather");
        });
        forecastButton.setOnClickListener(v -> {
            CityForecastFragment forecastWeather = new CityForecastFragment();
            changedFragment(forecastWeather, true);
        });
    }

    public void searchWeather(String name){
        searchForecastWeather(name);
        searchCurrentWeather(name);
    }

    private void searchCurrentWeather(String name){
        WeatherService weatherService = WeatherClient.getInstance().create(WeatherService.class);
        weatherService.getWeatherByName(name, "c03eaf8d897dda83b4b78f0eba552ea2", "metric").enqueue(new Callback<WeatherResponse>() {
            @Override
            public void onResponse(Call<WeatherResponse> call, Response<WeatherResponse> response) {
                if(response.isSuccessful() && response.body() != null){
                    setCurrentWeather(response.body());
                    CityWeatherFragment currentWeather = new CityWeatherFragment();
                    changedFragment(currentWeather, true, "searchresult");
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

    private void searchForecastWeather(String name){
        LogHelper.Info("Lancement de la requête...");
        WeatherService weatherService = WeatherClient.getInstance().create(WeatherService.class);
        weatherService.getForecastByName(name, "c03eaf8d897dda83b4b78f0eba552ea2", "metric").enqueue(new Callback<ForecastResponse>() {
            @Override
            public void onResponse(Call<ForecastResponse> call, Response<ForecastResponse> response) {
                if(response.isSuccessful() && response.body() != null) setForecastWeather(response.body());
                else LogHelper.Warning("(CurrentWeather) Oops something wrong !");
            }

            @Override
            public void onFailure(Call<ForecastResponse> call, Throwable t) {
                LogHelper.Error("(CurrentWeather) Impossible de charger les donnees de la ville !");
                System.out.print(StringHelper.throwableToString(t));
            }
        });
    }

    private boolean isMyServiceRunning(Class<?> serviceClass) {
        ActivityManager manager = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
        for (ActivityManager.RunningServiceInfo service : manager.getRunningServices(Integer.MAX_VALUE)) {
            if (serviceClass.getName().equals(service.service.getClassName())) {
                return true;
            }
        }
        return false;
    }
}