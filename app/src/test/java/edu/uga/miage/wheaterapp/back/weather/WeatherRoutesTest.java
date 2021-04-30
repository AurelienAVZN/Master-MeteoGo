package edu.uga.miage.wheaterapp.back.weather;

import com.google.gson.JsonObject;

import org.junit.Test;

import edu.uga.miage.wheaterapp.back.Interfaces.IQuery;
import edu.uga.miage.wheaterapp.back.weather.api.query.ForecastQuery;
import edu.uga.miage.wheaterapp.back.weather.api.query.WeatherQuery;
import edu.uga.miage.wheaterapp.back.weather.api.response.ForecastResponse;
import edu.uga.miage.wheaterapp.back.weather.api.response.WeatherResponse;

public class WeatherRoutesTest {

    @Test
    public void testDefaultCityWeather(){
        JsonObject test = WeatherRoutes.GETCityCurrentWeather((String)null);
        System.out.println(test.toString());
    }

    @Test
    public void testCurrentCityWeather() throws Exception{
        IQuery query = new WeatherQuery("Grenoble", null, null);
        WeatherResponse response = WeatherRoutes.GETCityCurrentWeather(query);
        System.out.println(response.getId());
        System.out.println(response.getName());
    }

    @Test
    public void testGETCityForecast() throws Exception{
        IQuery query = new ForecastQuery("Grenoble", null, null);
        ForecastResponse response = WeatherRoutes.GETCityForecast(query);
        System.out.println(response.getCity().getName());
        System.out.println(response.getCity().getId());
        System.out.println(response.getList().length);
    }

}
