package edu.uga.miage.wheaterapp.back.weather.profilManager;

import android.content.Context;
import android.widget.Toast;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;
import edu.uga.miage.wheaterapp.back.tools.support.FileHelper;
import edu.uga.miage.wheaterapp.back.weather.api.response.WeatherResponse;

/**
 * Classe permettant la gestion des profils dans l'application
 * @implSpec Actuellement le profil ne gère que les favoris
 * @implNote On créer la classe Profil en tant que classe Singleton pour l'instant le temps
 * de finir les fonctionnalités primaires.
 */
public class Profil implements Serializable {
    private static final int NBHISTOMAX = 50;
    private static final String FILENAME = "favoris";
    private static volatile Profil instance = null;
    private Favoris favoris;
    private List<Ville> histoVilles;

    private Profil(){ this.favoris = new Favoris(); this.histoVilles = new ArrayList<>();}

    private Profil(Favoris favoris){ this.favoris = favoris; this.histoVilles = new ArrayList<>();}

    private Profil(Favoris favoris, List<Ville> histoVilles){ this.favoris = favoris; this.histoVilles = histoVilles;}

    public static Profil getInstance(){
        if(Profil.instance == null){
            synchronized (Profil.class){
                if(Profil.instance == null){
                    LogHelper.Info("Creation d'une instance vide des favoris...");
                    instance = new Profil();
                }
            }
        }
        return instance;
    }

    public Favoris getFavoris(){ return favoris; }

    public List<Ville> getHistoVilles(){ return histoVilles; }

    public void addHistoVille(Ville ville){
        //Si la ville est déjà present dans la liste ou la supprimer pour la mettre à la fin (mise à jour)
        if(histoVilles.contains(ville)) histoVilles.remove(ville);
        histoVilles.add(ville);
    }

    public boolean histoVillePleine(){ return histoVilles.size() == NBHISTOMAX; }

    public void cleanHistoVille(){ histoVilles.clear(); }

    public void cleanAutoHistoVille(){
        LogHelper.Info("Nettoyage de l'historique de recherche...");

    }

    public List<Ville> getFavorisToList(){ return favoris.getList(); }

    public void addFavoris(Ville ville){ favoris.addFavoris(ville);}

    public boolean inFavoris(Ville ville){
        for(Ville v: favoris.getList()){
            if(v.getId() == ville.getId()) return true;
        }
        return false;
    }

    public boolean deleteFavoris(Ville ville){ return favoris.deleteFavoris(ville);}

    public boolean deleteFavorisById(Ville ville){return favoris.deleteFavorisById(ville);}

    public static Profil load(Context context){
        Favoris favoris = (Favoris)FileHelper.deserialize("favoris", context);
        if(favoris == null) instance = new Profil();
        else instance = new Profil(favoris);
        return instance;
    }

    public boolean save(Context context){ return FileHelper.serialize("favoris", favoris, context); }

    public class Favoris implements Serializable {

        private List<Ville> villes;

        public Favoris(){this.villes = new ArrayList<>(); }

        public List<Ville> getList(){ return villes; }

        public void addFavoris(Ville ville){ villes.add(ville); }

        public boolean deleteFavoris(Ville ville){ return villes.remove(ville); }

        public boolean deleteFavorisById(Ville ville){
            int i = 0;
            for(Ville v : villes){
                if(v.getId() == ville.getId()){ return villes.remove(i) != null; }
                i++;
            }
            return false;
        }

        public Ville getFavoris(int index){ return villes.get(index); }

        public boolean inFavoris(Ville ville){ return villes.contains(ville);}

        public boolean inFavoris(WeatherResponse cityWeather){
            //TODO
            return false;
        }

    }
}
