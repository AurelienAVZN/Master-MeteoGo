package edu.uga.miage.wheaterapp.back.weather.api.query;

import com.google.gson.JsonObject;
import edu.uga.miage.wheaterapp.back.tools.support.JsonHelper;
import edu.uga.miage.wheaterapp.back.weather.enumeration.UnitOptions;

public class WeatherQuery extends CommonQuery {
    private final String API_URL = "http://api.openweathermap.org/data/2.5/weather?q=";

    public WeatherQuery(String town, String stateCode, String cityCode){ super(town, stateCode, cityCode); }

    public WeatherQuery(String town, String stateCode, String cityCode, UnitOptions units){ super(town, stateCode, cityCode, units); }

    public WeatherQuery(double longitude, double latitude, UnitOptions units){ super(longitude, latitude, units); }

    /**{@inheritDoc}**/
    @Override
    public JsonObject toJson(){
        return JsonHelper.objectToJson(this, WeatherQuery.class);
    }

    /**
     * {@inheritDoc}
     * @implSpec on rajoute l'URL pour invoquer l'api correspondante
     **/
    public String toStringQuery(){ return API_URL + super.toStringQuery(); }

    /**{@inheritDoc}**/
    @Override
    public String getUrlBase(){ return API_URL; }
}
