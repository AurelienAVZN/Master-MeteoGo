package edu.uga.miage.wheaterapp.ui.main.fragment;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import edu.uga.miage.wheaterapp.R;

public class CityForecastFragment extends Fragment {

    public CityForecastFragment() {   }

    public static CityForecastFragment newInstance() { return new CityForecastFragment(); }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @SuppressLint("ClickableViewAccessibility")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_city_forecast, container, false);
        view.setOnTouchListener((v, event) -> {
            int action = event.getAction();
            if (action==MotionEvent.ACTION_MOVE) v.setBackgroundColor(Color.BLUE);
            if (action==MotionEvent.ACTION_UP) v.setBackgroundColor(Color.RED);
            if (action==MotionEvent.ACTION_DOWN) v.setBackgroundColor(Color.YELLOW);
            return true;
        });
        return view;
    }
}