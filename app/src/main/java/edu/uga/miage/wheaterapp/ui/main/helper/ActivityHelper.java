package edu.uga.miage.wheaterapp.ui.main.helper;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;

import edu.uga.miage.wheaterapp.R;
import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;
import edu.uga.miage.wheaterapp.back.weather.profilManager.Profil;
import edu.uga.miage.wheaterapp.ui.main.service.SaveService;

public final class ActivityHelper {
    public static void exitApp(Activity activity, Context context){
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(R.string.app_name);
        builder.setIcon(R.drawable.little_icon);
        builder.setMessage("Voulez-vous quitter l'application ?").setCancelable(true)
                .setPositiveButton("Oui", (dialog, which) -> {
                    Profil.getInstance().save(context);
                    activity.finishAffinity();
                    System.exit(0);
                })
                .setNegativeButton("Non", (dialog, which) -> { dialog.cancel(); });
        AlertDialog alert = builder.create();
        alert.show();
    }

    public static void changedFragment(FragmentActivity fragmentActivity, Fragment fragment, int containerView){
        FragmentTransaction fragmentTransaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
        fragmentTransaction.replace(containerView, fragment);
        fragmentTransaction.commit();
    }

    public static boolean startService(Activity activity, Class<?> serviceClass){
        boolean result = false;
        if(!ActivityHelper.isMyServiceRunning(activity, serviceClass)){
            activity.startService(new Intent(activity.getBaseContext(), serviceClass));
            result = true;
        }
        else LogHelper.Info("Le service " + serviceClass.getSimpleName() + "est deja lance.");
        return result;
    }

    public static boolean isMyServiceRunning(Activity activity, Class<?> serviceClass) {
        ActivityManager manager = (ActivityManager) activity.getSystemService(Context.ACTIVITY_SERVICE);
        boolean result = false;
        for (ActivityManager.RunningServiceInfo service : manager.getRunningServices(Integer.MAX_VALUE)) {
            if (serviceClass.getName().equals(service.service.getClassName())) result = true;
        }
        return result;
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
