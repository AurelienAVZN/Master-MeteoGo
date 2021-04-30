package edu.uga.miage.wheaterapp.back.weather.villeManager;

import java.util.ArrayList;
import java.util.List;

public class VilleList{
    private Ville[] favoris;

    public VilleList(Ville[] favoris){ this.favoris = favoris; }

    public Ville[] getFavoris(){ return favoris; }

    public List<Ville> toList(){
        ArrayList<Ville> list = new ArrayList<Ville>();
        for(Ville v: favoris){ list.add(v); }
        return list;
    }
}
