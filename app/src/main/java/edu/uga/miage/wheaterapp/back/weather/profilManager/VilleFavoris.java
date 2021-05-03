package edu.uga.miage.wheaterapp.back.weather.profilManager;

import com.google.gson.annotations.SerializedName;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;
import edu.uga.miage.wheaterapp.back.tools.support.JsonHelper;
import edu.uga.miage.wheaterapp.back.tools.support.StringHelper;

@Deprecated
public class VilleFavoris implements Serializable {
    private static volatile VilleFavoris instance = null;
    @SerializedName("favoris")
    private List<Ville> favoris;

    private VilleFavoris(){ this.favoris = new ArrayList<>(); }

    private VilleFavoris(List<Ville> favoris){ this.favoris = favoris; }

    public static void build(InputStream stream){

        if(VilleFavoris.instance == null){
            synchronized (VilleFavoris.class){
                if(VilleFavoris.instance == null){
                    String content = StringHelper.streamToString(stream);
                    if(!StringHelper.isNullOrWhiteSpace(content))
                    {
                        VilleList List = (VilleList) JsonHelper.JsonStringToObject(content, VilleList.class);
                        VilleFavoris.instance = new VilleFavoris(List.toList());
                    }
                    else
                    {
                        LogHelper.Warning("Fichier des favoris non trouve ! Initlisation de l'instance a vide");
                        VilleFavoris.instance = new VilleFavoris();
                    }
                }
            }
        }
    }

    public static VilleFavoris getInstance(){ return VilleFavoris.instance; }

    public List<Ville> getList(){ return favoris; }

    public void add(Ville city){ favoris.add(city); }

    public Ville delete(int index){ return favoris.remove(index); }

    public boolean delete(Ville city){ return favoris.remove(city); }
}
