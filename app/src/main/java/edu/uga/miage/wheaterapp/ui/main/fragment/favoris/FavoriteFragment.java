package edu.uga.miage.wheaterapp.ui.main.fragment.favoris;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import edu.uga.miage.wheaterapp.R;
import edu.uga.miage.wheaterapp.back.weather.profilManager.Profil;

public class FavoriteFragment extends Fragment {
    private static final String ARG_COLUMN_COUNT = "column-count";
    private int mColumnCount = 1;
    private ImageView flag;

    public FavoriteFragment() { }

    @SuppressWarnings("unused")
    public static FavoriteFragment newInstance(int columnCount) {
        FavoriteFragment fragment = new FavoriteFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_COLUMN_COUNT, columnCount);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) { mColumnCount = getArguments().getInt(ARG_COLUMN_COUNT); }

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_favorite_list, container, false);
        if (view instanceof RecyclerView) {
            Context context = view.getContext();
            RecyclerView recyclerView = (RecyclerView) view;
            if (mColumnCount <= 1) { recyclerView.setLayoutManager(new LinearLayoutManager(context)); }
            else { recyclerView.setLayoutManager(new GridLayoutManager(context, mColumnCount)); }
            Profil profil = Profil.getInstance();
            recyclerView.setAdapter(new MyItemRecyclerViewAdapter(profil.getFavoris().getList()));
        }
        return view;
    }
}