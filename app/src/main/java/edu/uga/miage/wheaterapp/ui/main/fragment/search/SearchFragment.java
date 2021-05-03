package edu.uga.miage.wheaterapp.ui.main.fragment.search;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SearchView;
import edu.uga.miage.wheaterapp.R;
import edu.uga.miage.wheaterapp.back.tools.logger.LogHelper;
import edu.uga.miage.wheaterapp.ui.main.activity.HomeActivity;

public class SearchFragment extends Fragment {
    ImageView returnIcon; SearchView searchBar;
    SearchResult searchResultFragment;

    public SearchFragment() {    }

    public static SearchFragment newInstance() {
        SearchFragment fragment = new SearchFragment();
        return fragment;
    }

    private void initFragment(){
        searchResultFragment = new SearchResult();
        changedFragment(searchResultFragment);
    }

    private void changedFragment(Fragment fragment){
        FragmentTransaction fragmentTransaction = getActivity().getSupportFragmentManager().beginTransaction();
        fragmentTransaction.replace(R.id.searchRecycler, fragment);
        fragmentTransaction.commit();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_search, container, false);
        returnIcon = view.findViewById(R.id.returnSearch);
        searchBar = view.findViewById(R.id.SearchView);
        initFragment(); initButtons();
        return view;
    }

    private void initButtons(){
        returnIcon.setOnClickListener(v -> { getActivity().getSupportFragmentManager().popBackStack(); });
        searchBar.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                LogHelper.Info("Requête pour la recherche => " + query);
                ((HomeActivity)getActivity()).searchWeather(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                searchResultFragment.refreshAdapter(newText);
                return false;
            }
        });
    }
}