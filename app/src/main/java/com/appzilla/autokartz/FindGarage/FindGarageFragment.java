package com.appzilla.autokartz.FindGarage;


import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.appzilla.autokartz.FindGarage.Bookings.BookingsAdapter;
import com.appzilla.autokartz.FindGarage.Bookings.BookingsModel;
import com.appzilla.autokartz.FindGarage.Garage.GarageAdapter;
import com.appzilla.autokartz.FindGarage.Garage.GarageModel;
import com.appzilla.autokartz.FindGarage.ServiceGuide.ServiceGuideAdapter;
import com.appzilla.autokartz.FindGarage.ServiceGuide.ServiceGuideModel;
import com.appzilla.autokartz.FindParts.MyCustomPagerAdapter;
import com.appzilla.autokartz.R;

import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

import me.relex.circleindicator.CircleIndicator;

/**
 * A simple {@link Fragment} subclass.
 */
public class FindGarageFragment extends Fragment {

    private Context context;
    private View view;
    private ViewPager garage_firstViewpager, garage_secondViewpager, garage_thirdViewpager;
    private MyCustomPagerAdapter myCustomPagerAdapter;
    private RecyclerView recyclerView_garage, recyclerView_serviceGuide, recyclerView_bookings;
    private ArrayList<GarageModel> arrayList = new ArrayList<>();
    private ArrayList<ServiceGuideModel> serviceGuideList = new ArrayList<>();
    private ArrayList<BookingsModel> bookingsList=new ArrayList<BookingsModel>();


    private int images[] = {R.drawable.autokartz, R.drawable.banner_auto,
            R.drawable.banner_kartz, R.drawable.bannerkar};

//    private int images[] = {R.drawable.ic_launcher_background, R.drawable.ic_launcher_background,
//            R.drawable.ic_launcher_background, R.drawable.ic_launcher_background};

    int currentPage = 0;
    Timer timer;
    final long DELAY_MS = 500;//delay in milliseconds before task is to be executed
    final long PERIOD_MS = 3000;


    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context = context;
    }

    public FindGarageFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_find_garage, container, false);

        intializeViews();
        viewPagerFirstBanner();
        garageList();
        viewPagerSecondBanner();
        serviceGuideList();
        viewPagerThirdBanner();
        bookingsList();


        return view;
    }



    private void intializeViews() {

        garage_firstViewpager = view.findViewById(R.id.garage_firstViewpager);
        garage_secondViewpager = view.findViewById(R.id.garage_secondViewpager);
        garage_thirdViewpager = view.findViewById(R.id.garage_thirdViewpager);
        recyclerView_garage = view.findViewById(R.id.recyclerView_garage);
        recyclerView_serviceGuide = view.findViewById(R.id.recyclerView_serviceGuide);
        recyclerView_bookings = view.findViewById(R.id.recyclerView_bookings);
    }


    private void garageList() {
        for (int i=0;i<=5;i++) {
            arrayList.add(new GarageModel(R.mipmap.product_img));
        }


        GarageAdapter garageAdapter = new GarageAdapter(context, arrayList);
        recyclerView_garage.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
        recyclerView_garage.setAdapter(garageAdapter);

    }

    private void serviceGuideList() {

        for (int i = 0; i <= 3; i++) {
            serviceGuideList.add(new ServiceGuideModel("My AutoKartz Services", "24 Hours Available", R.mipmap.product_img));
        }
        recyclerView_serviceGuide.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false));
        ServiceGuideAdapter adapter = new ServiceGuideAdapter(context, serviceGuideList);
        recyclerView_serviceGuide.setAdapter(adapter);


    }

    private void bookingsList() {


        bookingsList.add(new BookingsModel("Name","Date"));
        for (int i=0;i<=4;i++){
        bookingsList.add(new BookingsModel("Sahil Bansal","2019-01-30"));

        }
                recyclerView_bookings.setLayoutManager(new LinearLayoutManager(context,LinearLayoutManager.VERTICAL,false));
                BookingsAdapter adapter=new BookingsAdapter(context,bookingsList);
                recyclerView_bookings.setAdapter(adapter);



    }


    private void viewPagerFirstBanner() {
        myCustomPagerAdapter = new MyCustomPagerAdapter(context, images);
        garage_firstViewpager.setAdapter(myCustomPagerAdapter);

        CircleIndicator garage_indicator = view.findViewById(R.id.garage_indicator);
        garage_indicator.setViewPager(garage_firstViewpager);

        final Handler handler = new Handler();
        final Runnable update = new Runnable() {
            public void run() {
                if (currentPage == images.length - 1) {
                    currentPage = 0;
                }
                garage_firstViewpager.setCurrentItem(currentPage++, true);
            }
        };

        new Timer().schedule(new TimerTask() {

            @Override
            public void run() {
                handler.post(update);
            }
        }, 4000, 4000);


    }

    private void viewPagerSecondBanner() {
        myCustomPagerAdapter = new MyCustomPagerAdapter(context, images);
        garage_secondViewpager.setAdapter(myCustomPagerAdapter);

        CircleIndicator garage_indicator = view.findViewById(R.id.garage_secondIndicator);
        garage_indicator.setViewPager(garage_secondViewpager);

        final Handler handler = new Handler();
        final Runnable update = new Runnable() {
            public void run() {
                if (currentPage == images.length - 1) {
                    currentPage = 0;
                }
                garage_firstViewpager.setCurrentItem(currentPage++, true);
            }
        };

        new Timer().schedule(new TimerTask() {

            @Override
            public void run() {
                handler.post(update);
            }
        }, 4000, 4000);

    }

    private void viewPagerThirdBanner() {
        myCustomPagerAdapter = new MyCustomPagerAdapter(context, images);
        garage_thirdViewpager.setAdapter(myCustomPagerAdapter);

        CircleIndicator garage_indicator = view.findViewById(R.id.garage_thirdIndicator);
        garage_indicator.setViewPager(garage_thirdViewpager);

        final Handler handler = new Handler();
        final Runnable update = new Runnable() {
            public void run() {
                if (currentPage == images.length - 1) {
                    currentPage = 0;
                }
                garage_firstViewpager.setCurrentItem(currentPage++, true);
            }
        };

        new Timer().schedule(new TimerTask() {

            @Override
            public void run() {
                handler.post(update);
            }
        }, 4000, 4000);

    }


}
