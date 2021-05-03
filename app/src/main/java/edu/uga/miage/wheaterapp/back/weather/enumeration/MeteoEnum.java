package edu.uga.miage.wheaterapp.back.weather.enumeration;

import edu.uga.miage.wheaterapp.R;

public enum MeteoEnum {
    NEIGE("Snow", R.drawable.neige),
    SOLEIL("Clear", R.drawable.sun),
    NUAGEUX("Clouds", R.drawable.nuageux),
    ORAGE("Extreme", R.drawable.orage),
    PLUIE("Rain", R.drawable.pluie),
    SOLNUPLUIE("ClearRain", R.drawable.soleilnuagepluie),
    SOLNUAGEUX("", R.drawable.soleilnuageux),
    UNKNOW("UKN", R.drawable.soleil);

    private String libelle;
    private int picture;

    MeteoEnum(String libelle, int picture){
        this.libelle = libelle;
        this.picture = picture;
    }

    public String getLibelle(){ return libelle; }

    public int getPicture(){ return picture; }

    public static MeteoEnum getCountryFromValue(String code){
        for (MeteoEnum ch: MeteoEnum.values()){ if(code.equals(ch.getLibelle())){ return ch;} }
        return MeteoEnum.UNKNOW;
    }
}
