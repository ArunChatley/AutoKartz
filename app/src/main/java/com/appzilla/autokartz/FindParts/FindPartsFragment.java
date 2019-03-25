package com.appzilla.autokartz.FindParts;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.appzilla.autokartz.R;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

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

        hotDealList();

        return view;
    }

    private void hotDealList() {

        AndroidNetworking.get("http://phpstack-166169-785087.cloudwaysapps.com/api/v1/categories/home?expand=subcategory,adbanner,products")
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            JSONArray categoriesJson=response.getJSONArray("categories");

                            for (int i=0;i<=categoriesJson.length()-1;i++) {
                                String nameObject = categoriesJson.getJSONObject(i).optString("name");

                                Log.i("Categories ", "" + nameObject);
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();

                            Toast.makeText(context, "Exception "+e.toString(), Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onError(ANError anError) {

                        Log.i("Error ",""+anError);
                        Toast.makeText(context, "Error "+anError.toString(), Toast.LENGTH_SHORT).show();

                    }
                });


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
