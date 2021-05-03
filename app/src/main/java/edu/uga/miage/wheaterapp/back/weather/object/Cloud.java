package edu.uga.miage.wheaterapp.back.weather.object;

import java.io.Serializable;

public class Cloud implements Serializable {
    private int all;

    public Cloud(int all){ this.all = all; }

    public int getAll(){ return all; }

    public void setAll(int all){ this.all = all; }
}
