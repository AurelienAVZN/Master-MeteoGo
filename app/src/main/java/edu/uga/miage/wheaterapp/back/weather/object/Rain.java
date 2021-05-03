package edu.uga.miage.wheaterapp.back.weather.object;

import java.io.Serializable;

public class Rain implements Serializable {
    private float threeHours;

    public Rain(float threeHours){ this.threeHours = threeHours; }

    public float getThreeHours(){ return threeHours; }

    public void setThreeHours(float threeHours){ this.threeHours = threeHours; }
}
