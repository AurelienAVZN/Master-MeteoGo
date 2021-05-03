package edu.uga.miage.wheaterapp.back.weather.object;

import java.io.Serializable;

public class Point implements Serializable {
    private double lon;
    private double lat;

    public Point(double lon, double lat){ this.lon = lon; this.lat = lat; }

    public double getLon(){ return lon; }

    public double getLat(){ return lat; }

    public void setLon(double lon){ this.lon = lon; }

    public void setLat(double lat){ this.lat = lat; }

    public void setPoint(Point p){ setLon(p.getLon()); setLat(p.getLat()); }
    
    @Override
    public String toString() {
        return super.toString();
    }
}
