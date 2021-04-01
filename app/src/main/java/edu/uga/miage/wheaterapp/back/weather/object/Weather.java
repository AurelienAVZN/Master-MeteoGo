package edu.uga.miage.wheaterapp.back.weather.object;

public class Weather {
    private String id;
    private String main;
    private String description;
    private String icon;

    public Weather(String id, String main, String description, String icon){
        this.id = id; this.description = description;
        this.icon = icon; this.main = main;
    }
}
