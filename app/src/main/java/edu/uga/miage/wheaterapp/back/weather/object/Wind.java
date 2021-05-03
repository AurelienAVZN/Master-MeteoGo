package edu.uga.miage.wheaterapp.back.weather.object;

import java.io.Serializable;

public class Wind implements Serializable {
    private float deg;
    private float speed;

    public Wind(float deg, float speed){ this.deg = deg; this.speed = speed; }

    public float getDeg(){ return deg; }

    public float getSpeed(){ return speed; }

    public void setDeg(float deg){ this.deg = deg; }

    public void setSpeed(float speed){ this.speed = speed; }
}
