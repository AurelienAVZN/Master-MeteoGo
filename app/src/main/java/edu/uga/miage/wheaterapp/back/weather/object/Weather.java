package edu.uga.miage.wheaterapp.back.weather.object;

import java.io.Serializable;

public class Weather implements Serializable {
    private int id;
    private String main;
    private String description;
    private String icon;

    public Weather(int id, String main, String description, String icon){
        this.id = id; this.description = description;
        this.icon = icon; this.main = main;
    }

    public int getId(){ return id; }

    public String getMain(){ return main; }

    public String getDescription(){ return description; }

    public String getIcon(){ return icon; }

    public void setId(int id){ this.id = id; }

    public void setMain(String main){ this.main = main; }

    public void setDescription(String description){ this.description = description; }

    public void setIcon(String icon){ this.icon = icon; }
}
