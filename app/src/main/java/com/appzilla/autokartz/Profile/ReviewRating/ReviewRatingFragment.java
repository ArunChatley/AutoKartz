package com.appzilla.autokartz.Profile.ReviewRating;


import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.appzilla.autokartz.R;

/**
 * A simple {@link Fragment} subclass.
 */
public class ReviewRatingFragment extends Fragment {


    public ReviewRatingFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_review_rating, container, false);
    }

}
