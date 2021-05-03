package edu.uga.miage.wheaterapp.ui.main.fragment.favoris;

import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import edu.uga.miage.wheaterapp.R;
import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;
import edu.uga.miage.wheaterapp.back.weather.enumeration.CountryEnum;
import edu.uga.miage.wheaterapp.back.weather.profilManager.Profil;
import edu.uga.miage.wheaterapp.back.weather.profilManager.Ville;

import java.util.List;

public class MyItemRecyclerViewAdapter extends RecyclerView.Adapter<MyItemRecyclerViewAdapter.ViewHolder> {
    private final List<Ville> mValues;

    public MyItemRecyclerViewAdapter(List<Ville> items) {
        mValues = items;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.fragment_favorite, parent, false);
         return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, int position) {
        CountryEnum country = CountryEnum.getCountryFromValue(getCityCountry(position));
        holder.mItem = mValues.get(position);
        holder.mIdView.setText(getCityName(position));
        if(country.getCode().equals("UKN")) holder.mContentView.setText(getCityCountry(position));
        else holder.mContentView.setText(country.getLibelle());
        holder.flagView.setImageResource(country.getFlag());
        holder.mView.findViewById(R.id.favorisiconclick).setOnClickListener(v -> {
            this.notifyItemRemoved(position);
            Profil.getInstance().deleteFavoris(holder.mItem);
            Toast.makeText(holder.mView.getContext(), "Favoris supprimé !", Toast.LENGTH_SHORT);
            LogHelper.Info("Suppression d'un favoris !");
        });
    }

    @Override
    public int getItemCount() {
        return mValues.size();
    }

    private CountryEnum getCountry(String code){return CountryEnum.getCountryFromValue(code);}

    private String getCityName(int position){ return mValues.get(position).getName(); }

    private String getCityCountry(int position){ return mValues.get(position).getCountry(); }

    public class ViewHolder extends RecyclerView.ViewHolder {
        public final View mView;
        public final TextView mIdView;
        public final TextView mContentView;
        public final ImageView flagView;
        public Ville mItem;

        public ViewHolder(View view) {
            super(view);
            mView = view;
            mIdView = view.findViewById(R.id.cityDetails);
            mContentView = view.findViewById(R.id.cityName);
            flagView = view.findViewById(R.id.Flag);
        }

        @Override
        public String toString() {
            return super.toString() + " '" + mContentView.getText() + "'";
        }
    }
}