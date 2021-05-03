package edu.uga.miage.wheaterapp.back.weather.object;

import java.io.Serializable;

public class Main implements Serializable {
    private float temp;
    private float feels_like;
    private float temp_max;
    private float temp_min;
    private int pressure;
    private int humidity;
    //Ajout spécifique à l'api Forecast
    private int grnd_level;
    private int sea_level;
    private double temp_kf;

    public Main(float temp, float feels_like, float temp_max, float temp_min, int pressure, int humidity, int sea_level, int grnd_level, double temp_kf){
        this.temp = temp; this.feels_like = feels_like;
        this.temp_max = temp_max; this.temp_min = temp_min;
        this.pressure = pressure; this.humidity = humidity;
        this.grnd_level = grnd_level; this.sea_level = sea_level;
        this.temp_kf = temp_kf;
    }

    public Main(float temp, float feels_like, float temp_max, float temp_min, int pressure, int humidity){
        this.temp = temp; this.feels_like = feels_like;
        this.temp_max = temp_max; this.temp_min = temp_min;
        this.pressure = pressure; this.humidity = humidity;
    }

    public float getTemp(){ return temp; }

    public float getFeelsLike(){ return feels_like; }

    public float getTempMax(){ return temp_max; }

    public float getTempMin(){ return temp_min; }

    public int getPressure(){ return pressure; }

    public int getHumidity(){ return humidity; }

    public int getGrndLevel(){ return grnd_level; }

    public int getSeaLevel(){ return sea_level; }

    public double getTempKf(){ return temp_kf; }

    public void setTemp(float temp){ this.temp = temp; }

    public void setFeelsLike(float feels_like){ this.feels_like = feels_like; }

    public void setTempMax(float temp_max){ this.temp_max = temp_max; }

    public void setTempMin(float temp_min){ this.temp_min = temp_min; }

    public void setPressure(int pressure){ this.pressure = pressure; }

    public void setHumidity(int humidity){ this.humidity = humidity; }

    public void setTempKf(double temp_kf){ this.temp_kf = temp_kf; }

    public void setGrndLevel(int grnd_level){ this.grnd_level = grnd_level; }

    public void setSeaLevel(int sea_level){this.sea_level = sea_level; }
}
