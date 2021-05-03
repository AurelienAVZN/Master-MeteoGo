package edu.uga.miage.wheaterapp.back.weather.api.query;

import com.google.gson.JsonObject;
import edu.uga.miage.wheaterapp.back.tools.support.JsonHelper;
import edu.uga.miage.wheaterapp.back.weather.enumeration.UnitOptions;

public class ForecastQuery extends CommonQuery {
    private final String API_URL = "http://api.openweathermap.org/data/2.5/forecast?";

    public ForecastQuery(int id){super(id);}

    public ForecastQuery(double longitude, double latitude){ super(longitude, latitude); }

    public ForecastQuery(String town, String stateCode, String cityCode){ super(town, stateCode, cityCode); }

    public ForecastQuery(String town, String stateCode, String cityCode, UnitOptions units){ super(town, stateCode, cityCode, units); }

    /**{@inheritDoc}**/
    @Override
    public JsonObject toJson(){
        return JsonHelper.objectToJson(this, ForecastQuery.class);
    }

    /**
     * {@inheritDoc}
     * @implSpec La recherche par le nom et ou code ville est prioritaire à la recherche
     * par les coordonées longitude et lattitude
     **/
    @Override
    public String toStringQuery(){ return API_URL + super.toStringQuery(); }

    public String toStringIdQuery(){return API_URL + super.toStringIdQuery(); }

    /**{@inheritDoc}**/
    @Override
    public String getUrlBase(){ return API_URL; }
}
