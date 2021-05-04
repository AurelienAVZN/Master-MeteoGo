package edu.uga.miage.wheaterapp.ui.main.helper;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AlertDialog;
import edu.uga.miage.wheaterapp.R;
import edu.uga.miage.wheaterapp.back.weather.profilManager.Profil;

public final class ActivityHelper {
    public static void exitApp(Activity activity, Context context){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(R.string.app_name);
        builder.setIcon(R.drawable.little_icon);
        builder.setMessage("Voulez-vous quitter l'application ?").setCancelable(true)
                .setPositiveButton("Oui", (dialog, which) -> {
                    //TODO Faire sauvegarde favoris/profil
                    Profil.getInstance().save(context);
                    activity.finishAffinity();
                    System.exit(0);
                })
                .setNegativeButton("Non", (dialog, which) -> { dialog.cancel(); });
        AlertDialog alert = builder.create();
        alert.show();
    }

    public static void changeActivity(Activity begin, Context context, Class<?> end){
        changeActivity(begin, context, end, null, 50L);
    }

    public static void changeActivity(Activity begin, Context context, Class<?> end, Bundle bundle){
        changeActivity(begin, context, end, bundle, 50L);
    }

    public static void changeActivity(Activity begin, Context context, Class<?> end, long delai){
        changeActivity(begin, context, end, null, delai);
    }

    public static void changeActivity(Activity begin, Context context, Class<?> end, Bundle bundle, long delai){
        final Handler handler = new Handler();
        handler.postDelayed(() -> {
            Intent intent = new Intent(context, end);
            if(bundle != null) intent.putExtras(bundle);
            begin.startActivity(intent);
        }, delai);
    }
}
