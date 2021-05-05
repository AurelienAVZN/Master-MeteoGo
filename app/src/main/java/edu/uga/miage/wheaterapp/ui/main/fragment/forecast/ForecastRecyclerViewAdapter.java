package edu.uga.miage.wheaterapp.ui.main.fragment.forecast;

import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import org.jetbrains.annotations.NotNull;

import edu.uga.miage.wheaterapp.back.weather.enumeration.MeteoEnum;
import edu.uga.miage.wheaterapp.back.weather.object.List;
import edu.uga.miage.wheaterapp.R;

public class ForecastRecyclerViewAdapter extends RecyclerView.Adapter<ForecastRecyclerViewAdapter.ViewHolder> {

    private final java.util.List<List> mValues;

    public ForecastRecyclerViewAdapter(java.util.List<List> items) {
        mValues = items;
    }

    @Override @NotNull
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.fragment_forecast, parent, false);
        return new ViewHolder(view);
    }

    @Override @SuppressLint("SetTextI18n")
    public void onBindViewHolder(final ViewHolder holder, int position) {
        holder.mItem = mValues.get(position);
        holder.mDateJour.setText(cutDate(1, holder.mItem.getDtTxt()));
        holder.mHoraireJour.setText(cutDate(2, holder.mItem.getDtTxt()));
        holder.mTempHoraire.setText(holder.mItem.getMain().getTemp() + "°C");
        holder.mWindForecastSpeed.setText(""+holder.mItem.getWind().getSpeed() + " m/s");
        holder.mVolPluie.setText(getAmountRain(holder.mItem));
        MeteoEnum meteo = MeteoEnum.getCountryFromValue(holder.mItem.getWeather()[0].getMain());
        holder.mTempImage.setImageResource(meteo.getPicture());
    }

    @Override
    public int getItemCount() {
        return mValues.size();
    }

    private String getAmountRain(List item){
        String result = "0.0";
        if(item.getRain() != null) result = ""+item.getRain().getThreeHours();
        return result;
    }

    private String cutDate(int code, String date){
        String result = null;
        switch (code){
            case 1: result = date.substring(0, 10); break;
            case 2: result = date.substring(11,16); break;
            default: break;
        }
        return result;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public final View mView;
        public final TextView mDateJour;
        public final TextView mHoraireJour;
        public final TextView mTempHoraire;
        public final TextView mVolPluie;
        public final TextView mWindForecastSpeed;
        public final ImageView mTempImage;

        public List mItem;

        public ViewHolder(View view) {
            super(view); mView = view;
            mDateJour = view.findViewById(R.id.dateJour);
            mHoraireJour = view.findViewById(R.id.horaireJour);
            mTempHoraire = view.findViewById(R.id.tempHoraire);
            mVolPluie = view.findViewById(R.id.volPluie);
            mWindForecastSpeed = view.findViewById(R.id.windForecastSpeed);
            mTempImage = view.findViewById(R.id.tempImage);
        }

        @Override @NotNull
        public String toString() { return super.toString(); }
    }
}