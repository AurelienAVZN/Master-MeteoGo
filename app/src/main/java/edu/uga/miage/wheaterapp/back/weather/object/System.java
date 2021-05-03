package edu.uga.miage.wheaterapp.back.weather.object;

import java.io.Serializable;

public class System implements Serializable {
    private int type; private int id;
    private float message; private String country;
    private int sunrise; private int sunset;
    private String pod;

    public System(String pod){this.pod = pod;}

    public System(int type, int id, float message, String country, int sunrise, int sunset){
        this.type = type; this.id = id;
        this.message = message; this.country = country;
        this.sunrise = sunrise; this.sunset = sunset;
    }

    public String getPod(){ return pod; }

    public int getType(){ return type; }

    public int getId(){ return type; }

    public float getMessage(){ return message; }

    public String getCountry(){ return country; }

    public int getSunrise(){ return sunrise; }

    public int getSunset(){ return sunset; }

    public void setType(int type){ this.type = type; }

    public void setId(int id){ this.id = id; }

    public void setMessage(float message){ this.message = message; }

    public void setCountry(String country){ this.country = country; }

    public void setSunrise(int sunrise){ this.sunrise = sunrise; }

    public void setSunset(int sunset){ this.sunset = sunset; }

    public void setPod(String pod){ this.pod = pod; }
}
