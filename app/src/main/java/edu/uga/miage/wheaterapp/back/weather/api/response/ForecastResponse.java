package edu.uga.miage.wheaterapp.back.weather.api.response;

import java.io.Serializable;

import edu.uga.miage.wheaterapp.back.weather.object.City;
import edu.uga.miage.wheaterapp.back.weather.object.List;

public class ForecastResponse implements Serializable {
    private int cod; private int message; private int cnt;
    private List[] list; private City city;

    public ForecastResponse(int cod, int message, int cnt, List[] list, City city){
        this.cod = cod; this.city = city; this.message = message;
        this.list = list; this.cnt = cnt;
    }

    public int getCod(){ return cod; }

    public int getMessage(){ return message; }

    public List[] getList(){ return list; }

    public int getCnt(){ return cnt; }

    public City getCity(){ return city; }

    public void setCity(City city){ this.city = city; }

    public void setCod(int cod){ this.cod = cod; }

    public void setList(List[] list){ this.list = list; }

    public void setMessage(int message){ this.message = message; }

    public void setCnt(int cnt){ this.cnt = cnt; }

}
