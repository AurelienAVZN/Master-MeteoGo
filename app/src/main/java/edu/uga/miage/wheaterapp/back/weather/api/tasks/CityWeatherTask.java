package edu.uga.miage.wheaterapp.back.weather.api.tasks;

import android.os.AsyncTask;
import androidx.appcompat.app.AppCompatActivity;
import java.net.HttpURLConnection;
import edu.uga.miage.wheaterapp.back.Interfaces.IQuery;
import edu.uga.miage.wheaterapp.back.tools.http.HttpHelper;
import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;
import edu.uga.miage.wheaterapp.back.weather.api.response.WeatherResponse;

@Deprecated
public class CityWeatherTask extends AsyncTask<IQuery, Void, WeatherResponse> {
    private static final String WEATHER_API_ID = "c03eaf8d897dda83b4b78f0eba552ea2";
    private AppCompatActivity activity;

    public CityWeatherTask(AppCompatActivity activity){ this.activity = activity; }

    @Override
    protected void onPreExecute(){

    }

    @Override
    protected WeatherResponse doInBackground(IQuery... iQueries) {
        HttpURLConnection http = null;
        if(!iQueries[0].isEmpty()) http = HttpHelper.httpRequest(iQueries[0].toStringQuery() + WEATHER_API_ID);
        else LogHelper.Warning("Query null ou vide... Annulation de la requête Http !");
        return HttpHelper.treatWeatherRequest(http);
    }

    @Override
    protected void onPostExecute(WeatherResponse response){

    }
}
