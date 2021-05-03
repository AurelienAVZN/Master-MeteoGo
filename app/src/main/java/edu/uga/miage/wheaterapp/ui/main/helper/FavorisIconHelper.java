package edu.uga.miage.wheaterapp.ui.main.helper;

import android.content.Context;
import android.widget.ImageView;

import androidx.core.content.ContextCompat;

import edu.uga.miage.wheaterapp.back.weather.profilManager.Profil;
import edu.uga.miage.wheaterapp.back.weather.profilManager.Ville;

public final class FavorisIconHelper {
    public static void initIcon(Context context, ImageView imageView, Ville ville){
        imageView.setTag(false);
        int img = android.R.drawable.btn_star_big_off;
        if(Profil.getInstance().inFavoris(ville)){ imageView.setTag(true);img = android.R.drawable.btn_star_big_on; }
        imageView.setImageDrawable(ContextCompat.getDrawable(context, img));
    }

    public static void changeIcon(Context context, ImageView imageView, Ville ville){
        int drawable = android.R.drawable.btn_star_big_off;
        boolean imfOff = (boolean)imageView.getTag();
        if(!imfOff){
            drawable = android.R.drawable.btn_star_big_on;
            Profil.getInstance().addFavoris(ville);
        }
        else Profil.getInstance().deleteFavorisById(ville);
        imageView.setTag(!imfOff);
        imageView.setImageDrawable(ContextCompat.getDrawable(context, drawable));
    }
}
