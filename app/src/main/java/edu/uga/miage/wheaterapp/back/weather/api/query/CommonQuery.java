package edu.uga.miage.wheaterapp.back.weather.api.query;

import com.google.gson.JsonObject;

import edu.uga.miage.wheaterapp.back.Interfaces.IQuery;
import edu.uga.miage.wheaterapp.back.tools.support.StringHelper;
import edu.uga.miage.wheaterapp.back.weather.enumeration.ExcludeOptions;
import edu.uga.miage.wheaterapp.back.weather.enumeration.UnitOptions;

public abstract class CommonQuery implements IQuery {
    private int id;
    private String town = null; private String stateCode = null; private String cityCode = null;
    private double longitude = 0.0d; private double latitude = 0.0d;
    private UnitOptions units = UnitOptions.METRIC;

    public CommonQuery(int id){this.id = id;}

    public CommonQuery(double longitude, double latitude){ this.longitude = longitude; this.latitude = latitude; }

    public CommonQuery(String town, String stateCode, String cityCode){
        this.town = town; this.stateCode = stateCode; this.cityCode = cityCode;
    }

    public CommonQuery(String town, String stateCode, String cityCode, UnitOptions units){
        this.town = town;this.stateCode = stateCode; this.cityCode = cityCode;
    }

    public CommonQuery(double longitude, double latitude, UnitOptions units){
        this.longitude = longitude; this.latitude = latitude;
    }

    public String concatCityData(){
        String result = "";
        if(!StringHelper.isNullOrWhiteSpace(town)) result += town+",";
        if(!StringHelper.isNullOrWhiteSpace(cityCode)) result += cityCode+",";
        if(!StringHelper.isNullOrWhiteSpace(stateCode)) result += stateCode+",";
        return result;
    }

    @Override
    public String toStringQuery(){
        String result = null;
        if(!isEmpty()){
            if(!StringHelper.listIsNullOrWhiteSpace(cityCode, stateCode, town)) result = "q=" + concatCityData() + "&appid=";
            else result = "q=" + longitude + "," + latitude + "&appid=";
        }
        return result;
    }

    @Override
    public String toStringIdQuery(){return "id=" + id + "&appId=";}

    @Override
    public boolean isEmpty() {
        boolean result = false;
        if(StringHelper.listIsNullOrWhiteSpace(cityCode, stateCode, town)) result = (longitude == 0.0d && latitude == 0.0d);
        return result;
    }

    @Override
    public boolean haveId(){ return id != 0;}

    public String getUnitString(){ return units.getCode();}

    public abstract JsonObject toJson();

    public abstract String getUrlBase();
}
