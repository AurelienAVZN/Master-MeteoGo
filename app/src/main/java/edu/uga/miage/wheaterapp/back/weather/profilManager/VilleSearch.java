package edu.uga.miage.wheaterapp.back.weather.profilManager;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.List;

public class VilleSearch {
    private static volatile VilleSearch instance = null;
    @SerializedName("villes")
    private List<Ville> villes;
    private int lastCityId;

    private VilleSearch(){
        this.villes = new ArrayList<>();
        this.lastCityId = -1;
    }

    private VilleSearch(List<Ville> favoris){ this.villes = favoris; }

    public static void build(){
        if(VilleSearch.instance == null){
            synchronized (VilleSearch.class){
                if(VilleSearch.instance == null){
                    VilleSearch.instance = new VilleSearch();
                }
            }
        }
    }

    public static VilleSearch getInstance(){ return VilleSearch.instance; }

    public int getLastCityId(){ return lastCityId; }

    public List<Ville> getList(){ return villes; }

    public void setLastCityId(int id){ lastCityId = id; }
}
