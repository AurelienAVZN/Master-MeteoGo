package edu.uga.miage.wheaterapp.back.weather.api.retrofit;

import edu.uga.miage.wheaterapp.back.weather.api.response.ForecastResponse;
import edu.uga.miage.wheaterapp.back.weather.api.response.WeatherResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface WeatherService {
    String WEATHER_API_ID = "c03eaf8d897dda83b4b78f0eba552ea2";

    //APPEL A L'API CURRENT WEATHER DATA
    @GET("/data/2.5/weather")
    Call<WeatherResponse> getWeatherByName(@Query("q") String q, @Query("appid") String appid, @Query("units") String units);

    @GET("/data/2.5/weather")
    Call<WeatherResponse> getWeatherById(@Query("id") int id, @Query("appid") String appid, @Query("units") String units);

    @GET("/data/2.5/weather?lat={lat}&lon={lon}&appid="+WEATHER_API_ID)
    Call<WeatherResponse> getWeatherByCoord(@Path("lat") double lat, @Path("lon") double lon);

    //APPEL A L'API 5 DAY WEATHER FORECAST
    @GET("/data/2.5/forecast")
    Call<ForecastResponse> getForecastById(@Query("id") int id, @Query("appid") String appid, @Query("units") String units);

    @GET("/data/2.5/forecast")
    Call<ForecastResponse> getForecastByName(@Query("q") String q, @Query("appid") String appid, @Query("units") String units);

    @GET("/data/2.5/forecast?lat={lat}&lon={lon}&appid="+WEATHER_API_ID)
    Call<ForecastResponse> getForecastByName(@Path("lat") double lat, @Path("lon") double lon);
}
