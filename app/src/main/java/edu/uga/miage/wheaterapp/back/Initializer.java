package edu.uga.miage.wheaterapp.back;

import java.io.InputStream;
import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;
import edu.uga.miage.wheaterapp.back.weather.villeManager.VilleFavoris;
import edu.uga.miage.wheaterapp.back.weather.villeManager.VilleSearch;

public class Initializer {
    public static void initialize(InputStream favoris){
        LogHelper.Info("Lancement de l'initialisation...");
        favorisThread(favoris); searchVilleThread();
    }

    private static void favorisThread(InputStream favoris){
        Thread favorisThread = new Thread(() -> {
            LogHelper.Info("Chargement des favoris...");
            VilleFavoris.build(favoris);
            LogHelper.Info("Chargement des favoris reussi !");
        });
        favorisThread.setDaemon(true);
        favorisThread.start();
    }

    private static void searchVilleThread(){
        Thread searchVilleThread = new Thread(() -> {
            LogHelper.Info("Chargement des villes de recherches...");
            VilleSearch.build();
            LogHelper.Info("Chargement des villes de recherches reussi !");
        });
        searchVilleThread.setDaemon(true);
        searchVilleThread.start();
    }

}
