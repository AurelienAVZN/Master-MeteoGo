package edu.uga.miage.wheaterapp.back.weather.object;

import java.io.Serializable;

public class City implements Serializable {
    private long id; private String name; private Point coord;
    private String country; private int timezone; private long sunrise;
    private long sunset;

    public City(long id, String name, Point coord, String country, int timezone, long sunrise, long sunset){
        this.id = id; this.name = name; this.coord = coord;
        this.country = country; this.timezone = timezone;
        this.sunrise = sunrise; this.sunset = sunset;
    }

    public long getId(){ return id; }

    public String getName(){ return name; }

    public Point getCoord(){ return coord; }

    public String getCountry(){ return country; }

    public int getTimezone(){ return timezone; }

    public long getSunrise(){ return sunrise; }

    public long getSunset(){ return sunset; }

    public void setId(long id){ this.id = id; }

    public void setName(String name){ this.name = name; }

    public void setCoord(Point coord){ this.coord = coord; }

    public void setCountry(String country){ this.country = country; }

    public void setTimezone(int timezone){ this.timezone = timezone; }

    public void setSunrise(long sunrise){ this.sunrise = sunrise; }

    public void setSunset(long sunset){ this.sunset = sunset; }
}
