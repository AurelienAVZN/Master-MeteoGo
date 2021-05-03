package edu.uga.miage.wheaterapp.back;

import android.content.Context;

import java.io.InputStream;
import java.util.List;

import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;
import edu.uga.miage.wheaterapp.back.weather.profilManager.Profil;
import edu.uga.miage.wheaterapp.back.weather.profilManager.Ville;
import edu.uga.miage.wheaterapp.back.weather.profilManager.VilleFavoris;

public class Initializer {
    public static void initialize(InputStream favoris, Context context){
        LogHelper.Info("Lancement de l'initialisation...");
        favorisThread(favoris, context);
    }

    private static void favorisThread(InputStream favoris, Context context){
        //VilleFavoris.build(favoris);  ancienne méthode chargement
        Thread favorisThread = new Thread(() -> {
            LogHelper.Info("Chargement des favoris...");
            Profil.load(context);
            LogHelper.Info("Chargement des favoris reussi !");

        });
        favorisThread.setDaemon(true);
        favorisThread.start();
    }
}
