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
    @GET("/data/2.5/weather?q={name}&appid="+WEATHER_API_ID)
    Call<WeatherResponse> getWeatherByName(@Path("name") String name);

    @GET("/data/2.5/weather?q={name},{stateCode}&appid="+WEATHER_API_ID)
    Call<WeatherResponse> getWeatherByName(@Path("name") String name, @Path("stateCode") String stateCode);

    @GET("/data/2.5/weather?q={name},{stateCode},{countryCode}&appid="+WEATHER_API_ID)
    Call<WeatherResponse> getWeatherByName(@Path("name") String name, @Path("stateCode") String stateCode, @Path("countryCode") String countryCode);

    @GET("/data/2.5/weather")
    Call<WeatherResponse> getWeatherById(@Query("id") int id, @Query("appid") String appid);

    @GET("/data/2.5/weather?lat={lat}&lon={lon}&appid="+WEATHER_API_ID)
    Call<WeatherResponse> getWeatherByCoord(@Path("lat") double lat, @Path("lon") double lon);

    @GET("/data/2.5/weather?zip={zip}&appid="+WEATHER_API_ID)
    Call<WeatherResponse> getWeatherByZipCode(@Query("zip") int zip);

    @GET("/data/2.5/weather?zip={zip},{countryCode}&appid="+WEATHER_API_ID)
    Call<WeatherResponse> getWeatherByZipCode(@Path("zip") int zip, @Path("countryCode") int countryCode);

    @GET("/data/2.5/forecast")
    Call<ForecastResponse> getForecastById(@Query("id") int id, @Query("appid") String appid);

    //APPEL A L'API 5 DAY WEATHER FORECAST
    @GET("/data/2.5/forecast?q={name}&appid="+WEATHER_API_ID)
    Call<ForecastResponse> getForecastByName(@Path("name") String name);

    @GET("/data/2.5/forecast?q={name},{stateCode}&appid="+WEATHER_API_ID)
    Call<ForecastResponse> getForecastByName(@Path("name") String name, @Path("stateCode") String stateCode);

    @GET("/data/2.5/forecast?q={name},{stateCode},{countryCode}&appid="+WEATHER_API_ID)
    Call<ForecastResponse> getForecastByName(@Path("name") String name, @Path("stateCode") String stateCode, @Path("countryCode") String countryCode);

    @GET("/data/2.5/forecast?lat={lat}&lon={lon}&appid="+WEATHER_API_ID)
    Call<ForecastResponse> getForecastByName(@Path("lat") double lat, @Path("lon") double lon);

    @GET("/data/2.5/forecast?zip={zip}&appid="+WEATHER_API_ID)
    Call<ForecastResponse> getForecastByZipCode(@Path("zip") int zip);

    @GET("/data/2.5/forecast?zip={zip},{countryCode}&appid="+WEATHER_API_ID)
    Call<ForecastResponse> getForecastByZipCode(@Path("zip") int zip, @Path("countryCode") int countryCode);
}
