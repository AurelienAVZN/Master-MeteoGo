package edu.uga.miage.wheaterapp.back.weather.api.response;

import java.io.Serializable;

import edu.uga.miage.wheaterapp.back.weather.object.Point;
import edu.uga.miage.wheaterapp.back.weather.object.*;
import edu.uga.miage.wheaterapp.back.weather.object.System;

/**
 * @author Avanzino Aurélien - Stéphanie Gourdon
 */
public class WeatherResponse implements Serializable {
    private Point coord; private Weather[] weather;
    private String base; private Main main;
    private int visibility; private Wind wind;
    private Cloud clouds; private int dt;
    private System sys; private int timezone;
    private int id; private String name;
    private int cod;

    private WeatherResponse(Point coord, Weather[] weather, String base, Main main, int visibility, Wind wind, Cloud clouds,
    int dt, System sys, int timezone, int id, String name, int cod){
        this.coord = coord; this.weather = weather;
        this.base = base; this.main = main;
        this.visibility = visibility;
        this.wind = wind; this.clouds = clouds;
        this.dt = dt; this.sys = sys;
        this.timezone = timezone; this.id = id;
        this.name = name; this.cod = cod;
    }

    public Point getCoord(){ return coord; }

    public Weather[] getWeather(){ return weather; }

    public String getBase(){ return base; }

    public Main getMain(){ return main; }

    public int getVisibility(){ return visibility; }

    public Wind getWind(){ return wind; }

    public Cloud getClouds(){ return clouds; }

    public int getDt(){ return dt; }

    public System getSys(){ return sys; }

    public int getTimezone(){ return timezone; }

    public int getId(){ return id; }

    public String getName(){ return name; }

    public int getCod(){ return cod;}

    public void setCod(int cod){ this.cod = cod; }

    public void setName(String name){ this.name = name; }

    public void setId(int id){ this.id = id;}

    public void setTimezone(int timezone){ this.timezone = timezone; }

    public void setSys(System sys){ this.sys = sys; }

    public void setDt(int dt){ this.dt = dt; }

    public void setClouds(Cloud clouds){ this.clouds = clouds; }

    public void setWind(Wind wind){ this.wind = wind; }

    public void setVisibility(int visibility){ this.visibility = visibility; }

    public void setBase(String base){ this.base = base; }

    public void setMain(Main main){ this.main = main; }

    public void setWeather(Weather[] weather){ this.weather = weather; }

    public void setCoord(Point coord){ this.coord = coord; }
}
