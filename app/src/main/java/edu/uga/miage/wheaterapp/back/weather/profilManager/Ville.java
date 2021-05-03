package edu.uga.miage.wheaterapp.back.weather.profilManager;

import java.io.Serializable;

public class Ville implements Serializable {
    private int id; private String name;
    private String country; private String state;

    public Ville(int id, String name, String country, String state){ this(name, country, state); this.id = id; }

    public Ville(String name, String country, String state){ this(name, country); this.state = state; }

    public Ville(String name, String country){ this.name = name; this.country = country; }

    public Ville(int id, String name, String country){ this(id, name, country, "");}

    public String getName(){ return name; }

    public String getCountry(){ return country; }

    public String getState(){ return state; }

    public int getId(){ return id; }

    public void setName(String name){ this.name = name; }

    public void setCountry(String country){ this.country = country; }

    public void setState(String state){ this.state = state; }

    public void setId(int id){ this.id = id; }

    @Override
    public String toString() { return name + " " + country; }
}
