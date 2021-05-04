package edu.uga.miage.wheaterapp.back.weather.enumeration;

import edu.uga.miage.wheaterapp.R;

public enum CountryEnum {
    FRANCE("FR", "France", R.drawable.france),
    ESPAGNE("ES", "Espagne", R.drawable.espagne),
    TCHEQUE("CZ", "République Tchèque", R.drawable.unknow),
    ANGLETERRE("EN", "Angleterre", R.drawable.angleterre),
    CROATIE("HR", "Croatie", R.drawable.unknow),
    JAPAN("JA", "Japon", R.drawable.unknow),
    PORTUGAL("PT", "Portugal", R.drawable.unknow),
    UNKNOW("UKN", "Unknow", R.drawable.unknow);

    private String code;
    private String libelle;
    private int flag;

    private CountryEnum(String code, String libelle, int flag){
        this.code = code;
        this.libelle = libelle;
        this.flag = flag;
    }

    public static CountryEnum getCountryFromValue(String code){
        for (CountryEnum ch: CountryEnum.values()){ if(code.equals(ch.getCode())){ return ch;} }
        return CountryEnum.UNKNOW;
    }

    public String getCode(){ return code; }

    public String getLibelle(){ return libelle; }

    public int getFlag(){ return flag;}
}
