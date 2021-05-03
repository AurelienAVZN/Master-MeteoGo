package edu.uga.miage.wheaterapp.ui.main.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;

import edu.uga.miage.wheaterapp.R;
import edu.uga.miage.wheaterapp.ui.main.fragment.favoris.FavoriteFragment;

public class FavorisActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favoris);
        initFragment();
        ImageView returnFavoris = findViewById(R.id.returnFavoris);
        returnFavoris.setOnClickListener(v -> {
            returnFavoris.setColorFilter(0x44000000);
            goToHome();
        });
    }

    @Override
    public void onBackPressed(){ goToHome(); }

    private void goToHome(){
        final Handler handler = new Handler();
        handler.postDelayed(() -> {
            Intent intent = new Intent(FavorisActivity.this, HomeActivity.class);
            intent.putExtra("activityName", "FavorisActivity");
            startActivity(intent);
        }, 50L);
    }

    private void initFragment(){
        FavoriteFragment favoriteFragment = new FavoriteFragment();
        changedFragment(favoriteFragment, false);
    }

    private void changedFragment(Fragment fragment, boolean addToBackStack){
        FragmentTransaction fragmentTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransaction.replace(R.id.fragmentFavorisContainer, fragment); //
        if(addToBackStack)fragmentTransaction.addToBackStack(null);
        fragmentTransaction.commit();
    }
}