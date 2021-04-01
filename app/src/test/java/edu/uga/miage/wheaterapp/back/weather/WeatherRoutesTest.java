package edu.uga.miage.wheaterapp.back.weather;

import com.google.gson.JsonObject;

import org.junit.Test;

public class WeatherRoutesTest {

    @Test
    public void testDefaultCityWeather() throws Exception{
        JsonObject test = WeatherRoutes.cuCityWeather(null);
        System.out.println(test.toString());
    }
}
