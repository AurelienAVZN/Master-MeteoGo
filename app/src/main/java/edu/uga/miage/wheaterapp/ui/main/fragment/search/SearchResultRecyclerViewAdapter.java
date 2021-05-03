package edu.uga.miage.wheaterapp.ui.main.fragment.search;

import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import edu.uga.miage.wheaterapp.R;
import edu.uga.miage.wheaterapp.back.weather.enumeration.CountryEnum;
import edu.uga.miage.wheaterapp.back.weather.profilManager.Ville;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class SearchResultRecyclerViewAdapter extends RecyclerView.Adapter<SearchResultRecyclerViewAdapter.ViewHolder> {

    private final List<Ville> mValues;
    private List<Ville> oldList;

    public SearchResultRecyclerViewAdapter(List<Ville> items) {
        mValues = items;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.fragment_search_result, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(final ViewHolder holder, int position) {
        CountryEnum country = CountryEnum.getCountryFromValue(getCityCountry(position));
        holder.mItem = mValues.get(position);
        holder.mContentView.setText(mValues.get(position).getName());
        if(country.getCode().equals("UKN")) holder.mIdView.setText(getCityCountry(position));
        else holder.mIdView.setText(country.getLibelle());
        holder.flagView.setImageResource(country.getFlag());
    }

    @Override
    public int getItemCount() {
        return mValues.size();
    }

    private String getCityCountry(int position){ return mValues.get(position).getCountry(); }

    public void filter(String charText) {
        charText = charText.toLowerCase(Locale.getDefault());
        List<Ville> filteredList = new ArrayList<>();
        if(mValues.size() != 0){
            for(Ville v: mValues){
                if(v.getName().startsWith(charText) || v.getName().contains(charText)){
                    filteredList.add(v);
                    //TODO
                }
            }
            notifyDataSetChanged();
        }
    }


    public class ViewHolder extends RecyclerView.ViewHolder {
        public final View mView;
        public final TextView mIdView;
        public final TextView mContentView;
        public final ImageView flagView;
        public Ville mItem;

        public ViewHolder(View view) {
            super(view);
            mView = view;
            mIdView = (TextView) view.findViewById(R.id.cityNameHisto);
            mContentView = (TextView) view.findViewById(R.id.cityDetailsHisto);
            flagView = (ImageView) view.findViewById(R.id.FlagHisto);
        }

        @Override
        public String toString() {
            return super.toString() + " '" + mContentView.getText() + "'";
        }
    }
}