package com.appzilla.autokartz.FindParts;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.appzilla.autokartz.R;

import java.util.Timer;
import java.util.TimerTask;

import me.relex.circleindicator.CircleIndicator;

/**
 * A simple {@link Fragment} subclass.
 */
public class FindPartsFragment extends Fragment {

    private View view;
    private Context context;
    private ViewPager viewPager;
    private int images[] = {R.drawable.ic_launcher_background, R.drawable.ic_launcher_background,
            R.drawable.ic_launcher_background, R.drawable.ic_launcher_background};
    private MyCustomPagerAdapter myCustomPagerAdapter;

    int currentPage = 0;
    Timer timer;
    final long DELAY_MS = 500;//delay in milliseconds before task is to be executed
    final long PERIOD_MS = 3000;


    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context = context;
    }

    public FindPartsFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_find_parts, container, false);

        viewPager =view.findViewById(R.id.viewPager_parts);

        actionViewPager();




        return view;
    }

    private void actionViewPager() {
        myCustomPagerAdapter = new MyCustomPagerAdapter(context,images);
        viewPager.setAdapter(myCustomPagerAdapter);

        CircleIndicator indicator=view.findViewById(R.id.indicator);
        indicator.setViewPager(viewPager);



       final Handler handler = new Handler();

       final Runnable update = new Runnable() {
            public void run() {
                if (currentPage == images.length - 1) {
                    currentPage = 0;
                }
                viewPager.setCurrentItem(currentPage++, true);
            }
        };


        new Timer().schedule(new TimerTask() {

            @Override
            public void run() {
                handler.post(update);
            }
        }, 3000, 3000);

    }


}
