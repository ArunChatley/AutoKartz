package com.appzilla.autokartz.FindParts;

import android.app.ProgressDialog;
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
import com.appzilla.autokartz.FindGarage.ServiceGuide.ServiceGuideAdapter;
import com.appzilla.autokartz.FindGarage.ServiceGuide.ServiceGuideModel;
import com.appzilla.autokartz.FindParts.AutoNews.AutoNewsAdapter;
import com.appzilla.autokartz.FindParts.AutoNews.AutoNewsModel;
import com.appzilla.autokartz.FindParts.Categories.CategoriesAdapter;
import com.appzilla.autokartz.FindParts.Categories.CategoriesModel;
import com.appzilla.autokartz.FindParts.HotDeals.HotDealsAdpater;
import com.appzilla.autokartz.FindParts.HotDeals.HotDealsModel;
import com.appzilla.autokartz.R;
import com.google.gson.JsonObject;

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
    private ViewPager viewPager,viewPager_firstBanner;

    private int images[] = {R.drawable.autokartz, R.drawable.banner_auto,
            R.drawable.banner_kartz, R.drawable.bannerkar};

//    private int images[] = {R.drawable.ic_launcher_background, R.drawable.ic_launcher_background,
//            R.drawable.ic_launcher_background, R.drawable.ic_launcher_background};

    private MyCustomPagerAdapter myCustomPagerAdapter;
    private ArrayList<CategoriesModel> arrayList = new ArrayList<CategoriesModel>();
    private ArrayList<HotDealsModel> hotDealList = new ArrayList<HotDealsModel>();
    private ArrayList<AutoNewsModel> autoNewsList=new ArrayList<AutoNewsModel>();
    private String nameObject,imageProduct;
    private ArrayList<String> bannerName=new ArrayList<String>();
    private RecyclerView recyclerView_Category, recyclerView_hotdeals,recyclerView_autoNews;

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


        viewPagerFirstBanner();
        actionViewPager();

        HotDeals();

        categoriesList();

        autoNewsList();

        return view;
    }




    private void intializeViews() {
        viewPager = view.findViewById(R.id.viewPager_parts);
        viewPager_firstBanner = view.findViewById(R.id.viewPager_firstBanner);
        recyclerView_Category = view.findViewById(R.id.recyclerView_Category);
        recyclerView_hotdeals = view.findViewById(R.id.recyclerView_hotdeals);
        recyclerView_autoNews = view.findViewById(R.id.recyclerView_autoNews);
    }

    private void HotDeals() {

        AndroidNetworking.get(Api.Hot_DEALS)
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {

                        try {
                            JSONArray hotdealArray = response.getJSONArray("hotdeals");
                            for (int i = 0; i <= hotdealArray.length() - 1; i++) {

                                String image_name = hotdealArray.getJSONObject(i).optString("image");

                                Log.i("image_name ", "" + image_name);

                                recyclerView_hotdeals.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false));
                                hotDealList.add(new HotDealsModel(image_name));

                                HotDealsAdpater hotDealsAdpater = new HotDealsAdpater(context, hotDealList);


                                recyclerView_hotdeals.setAdapter(hotDealsAdpater);
//                               Toast.makeText(context, ""+hotdealArray.toString(), Toast.LENGTH_SHORT).show();

                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
//                            Toast.makeText(context, "Exception " + e.toString(), Toast.LENGTH_SHORT).show();
                            Toast.makeText(context, "Something went Wrong ", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onError(ANError anError) {
//                        Toast.makeText(context, "Error find" + anError.getErrorBody(), Toast.LENGTH_SHORT).show();
                        Toast.makeText(context, "Something went wrong" + anError.getErrorBody(), Toast.LENGTH_SHORT).show();
                        Log.i("Error find parts ",""+anError.getErrorBody());

                    }
                });
    }

    private void categoriesList() {

//        arrayList.add(new CategoriesModel(R.drawable.banner_kartz,"Accessories","Abc"));
//        recyclerView_Category.setLayoutManager(new LinearLayoutManager(context,LinearLayoutManager.VERTICAL,false));

        final ProgressDialog dialog = new ProgressDialog(context,R.style.MyProgressDialog);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setMessage("Loading ......");
        dialog.show();

        AndroidNetworking.get(Api.CATEGORIES)
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            JSONArray categoriesJson = response.getJSONArray("categories");

                            for (int i = 0; i <= categoriesJson.length() - 1; i++) {


                                nameObject = categoriesJson.getJSONObject(i).optString("name");

                                JSONArray adbannerArray=categoriesJson.getJSONObject(i).getJSONArray("adbanner");
                                JSONArray productsArray=categoriesJson.getJSONObject(i).getJSONArray("products");

                                for (int j=0;j<=adbannerArray.length()-1;j++){

                                    bannerName.add(adbannerArray.getJSONObject(j).optString("name"));

                                }

                                for (int j=0;j<=productsArray.length()-1;j++){
                                    imageProduct=adbannerArray.getJSONObject(j).optString("image");

                                }



                                arrayList.add(new CategoriesModel(R.drawable.bearing,nameObject,bannerName));

                            }


                            final LinearLayoutManager layoutManager = new LinearLayoutManager(context);
                            layoutManager.setOrientation(LinearLayoutManager.VERTICAL);
                            recyclerView_Category.setLayoutManager(layoutManager);

                            CategoriesAdapter calcAdapter = new CategoriesAdapter(arrayList, context);
                            recyclerView_Category.setAdapter(calcAdapter);

                            dialog.dismiss();

                        } catch (JSONException e) {
                            e.printStackTrace();

                            Toast.makeText(context, "Something Went Wrong", Toast.LENGTH_SHORT).show();
//                            Toast.makeText(context, "Exception " + e.toString(), Toast.LENGTH_SHORT).show();
                            dialog.dismiss();
                        }
                    }

                    @Override
                    public void onError(ANError anError) {
                        Toast.makeText(context, "Something Went Wrong", Toast.LENGTH_SHORT).show();

                        Log.i("Error ", "" + anError);
//                        Toast.makeText(context, "Error " + anError.toString(), Toast.LENGTH_SHORT).show();
                        dialog.dismiss();

                    }
                });
    }

    private void autoNewsList() {
        for (int i = 0; i <= 3; i++) {
            autoNewsList.add(new AutoNewsModel("Today News Headlines", "news summary here", R.mipmap.product_img));
        }
        recyclerView_autoNews.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false));
        AutoNewsAdapter adapter = new AutoNewsAdapter(context, autoNewsList);
        recyclerView_autoNews.setAdapter(adapter);
    }


//    public ArrayList<CategoriesModel> ItemList() {
//        CategoriesModel obj1 = new CategoriesModel(R.drawable.autokartz, nameObject,bannerName);
//
//        arrayList.add(obj1);
//
//        return arrayList;
//    }

    private void viewPagerFirstBanner() {
        myCustomPagerAdapter = new MyCustomPagerAdapter(context, images);
        viewPager_firstBanner.setAdapter(myCustomPagerAdapter);

        CircleIndicator indicator = view.findViewById(R.id.indicator_firstBanner);
        indicator.setViewPager(viewPager_firstBanner);

        final Handler handler = new Handler();
        final Runnable update = new Runnable() {
            public void run() {
                if (currentPage == images.length - 1) {
                    currentPage = 0;
                }
                viewPager_firstBanner.setCurrentItem(currentPage++, true);
            }
        };


        new Timer().schedule(new TimerTask() {

            @Override
            public void run() {
                handler.post(update);
            }
        }, 4000, 4000);


    }


    private void actionViewPager() {

        myCustomPagerAdapter = new MyCustomPagerAdapter(context, images);
        viewPager.setAdapter(myCustomPagerAdapter);

        CircleIndicator indicator = view.findViewById(R.id.indicator);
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
