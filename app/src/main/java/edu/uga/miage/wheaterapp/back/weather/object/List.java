package edu.uga.miage.wheaterapp.back.weather.object;

import java.io.Serializable;

public class List implements Serializable {
    private long dt; private Main main; private Weather[] weather;
    private Cloud clouds; private Wind wind; private int visibility;
    private float pop; private Rain rain; private System sys;
    private String dt_txt;

    public List(long dt, Main main, Weather[] weather, Cloud clouds, Wind wind, int visibility, float pop, Rain rain, System sys, String dt_txt){
        this.dt = dt; this.main = main; this.clouds = clouds;
        this.wind = wind; this.visibility = visibility; this.pop = pop;
        this.rain = rain; this.sys = sys; this.dt_txt = dt_txt;
    }

    public long getDt(){ return dt; }

    public Main getMain(){ return main; }

    public Weather[] getWeather(){ return weather; }

    public Cloud getClouds(){ return clouds; }

    public Wind getWind(){ return wind; }

    public int getVisibility(){ return visibility; }

    public float getPop(){ return pop; }

    public Rain getRain(){ return rain; }

    public System getSys(){ return sys; }

    public String getDtTxt(){ return dt_txt; }

    public void setDt(long dt){ this.dt = dt; }

    public void setMain(Main main){ this.main = main; }

    public void setWeather(){ this.weather = weather; }

    public void setClouds(Cloud clouds){ this.clouds = clouds; }

    public void setWind(Wind wind){ this.wind = wind; }

    public void getVisibility(int visibility){ this.visibility = visibility; }

    public void getPop(float pop){ this.pop = pop; }

    public void getRain(Rain rain){ this.rain = rain; }

    public void getSys(System sys){ this.sys = sys; }

    public void getDtTxt(String dt_txt){ this.dt_txt = dt_txt; }
}
