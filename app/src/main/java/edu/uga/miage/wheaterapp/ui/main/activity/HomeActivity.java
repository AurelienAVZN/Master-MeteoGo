package edu.uga.miage.wheaterapp.ui.main.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.Button;
import edu.uga.miage.wheaterapp.R;
import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;
import edu.uga.miage.wheaterapp.ui.main.fragment.CityForecastFragment;
import edu.uga.miage.wheaterapp.ui.main.fragment.CityWeatherFragment;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        initButton();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.main_menu, menu);
        initFragment();
        return true;
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onOptionsItemSelected(MenuItem item){
        switch(item.getItemId()){
            case R.id.favoriteButton: goToActivty(FavorisActivity.class); break;
            case R.id.searchButton: goToActivty(SearchActivity.class); break;
            default: break;
        }
        return true;
    }

    @Override
    public void onBackPressed(){
        int count = getSupportFragmentManager().getBackStackEntryCount();
        if(count != 0) getSupportFragmentManager().popBackStack();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        LogHelper.Info("Enregistrement des favoris...");

        LogHelper.Info("Enregistrement des favoris...");
    }

    private void initFragment(){
        CityWeatherFragment cityWeatherFragment = CityWeatherFragment.newInstance(null);
        changedFragment(cityWeatherFragment);
    }

    private void changedFragment(Fragment fragment){
        FragmentTransaction fragmentTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransaction.replace(R.id.fragmentMainContainer, fragment);
        fragmentTransaction.addToBackStack(null);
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
            changedFragment(currentWeather);
        });
        forecastButton.setOnClickListener(v -> {
            CityForecastFragment forecastWeather = new CityForecastFragment();
            changedFragment(forecastWeather);
        });
    }
}