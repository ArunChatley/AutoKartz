package com.appzilla.autokartz.FindParts;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.appzilla.autokartz.API.Api;
import com.appzilla.autokartz.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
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
    private ArrayList<CategoriesModel> arrayList=new ArrayList<CategoriesModel>();
    private ArrayList<HotDealsModel>hotDealList=new ArrayList<HotDealsModel>();
    private String nameObject;
    private RecyclerView recyclerView_Category,recyclerView_hotdeals;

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

        intializeViews();


        actionViewPager();


        HotDeals();
        categoriesList();

        return view;
    }

    private void intializeViews() {
        viewPager =view.findViewById(R.id.viewPager_parts);
        recyclerView_Category =view.findViewById(R.id.recyclerView_Category);
        recyclerView_hotdeals =view.findViewById(R.id.recyclerView_hotdeals);
    }

    private void HotDeals() {

        AndroidNetworking.get(Api.Hot_DEALS)
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {

                        try {
                           JSONArray hotdealArray=response.getJSONArray("hotdeals");
                           for (int i=0;i<=hotdealArray.length()-1;i++){

                               String image_name=hotdealArray.getJSONObject(i).optString("image");

                               Log.i("image_name ",""+image_name);

    recyclerView_hotdeals.setLayoutManager(new LinearLayoutManager(context,LinearLayoutManager.HORIZONTAL,false));
                              hotDealList.add(new HotDealsModel(image_name));

                              HotDealsAdpater hotDealsAdpater=new HotDealsAdpater(context,hotDealList);


                               recyclerView_hotdeals.setAdapter(hotDealsAdpater);
//                               Toast.makeText(context, ""+hotdealArray.toString(), Toast.LENGTH_SHORT).show();

                           }
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(context, "Exception "+e.toString(), Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onError(ANError anError) {
                        Toast.makeText(context, "Error "+anError, Toast.LENGTH_SHORT).show();

                    }
                });
    }

    private void categoriesList() {

        AndroidNetworking.get(Api.CATEGORIES)
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            JSONArray categoriesJson=response.getJSONArray("categories");

                            for (int i=0;i<=categoriesJson.length()-1;i++) {
                              nameObject = categoriesJson.getJSONObject(i).optString("name");

                              for (int j=0;j<=nameObject.length()-1;j++){

          String subcategoryNAme=categoriesJson.getJSONObject(i).getJSONArray("subcategory").optString(j);
                                Log.i("subcategoryNAme ",""+subcategoryNAme);

                              }

                                Log.i("Categories ", "" + nameObject);

                                final LinearLayoutManager layoutManager = new LinearLayoutManager(context);
                                layoutManager.setOrientation(LinearLayoutManager.VERTICAL);
                                recyclerView_Category.setLayoutManager(layoutManager);

                                CategoriesAdapter calcAdapter = new CategoriesAdapter(ItemList(), context);
                                recyclerView_Category.setAdapter(calcAdapter);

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


    public ArrayList<CategoriesModel> ItemList(){
            CategoriesModel obj1 = new CategoriesModel(R.drawable.ic_launcher_background, R.drawable.ic_launcher_background, nameObject, "My Items");

            arrayList.add(obj1);

        return arrayList;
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
        }, 4000, 4000);

    }
}
