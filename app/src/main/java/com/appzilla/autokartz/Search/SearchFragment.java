package com.appzilla.autokartz.Search;


import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import com.androidnetworking.AndroidNetworking;
import com.androidnetworking.error.ANError;
import com.androidnetworking.interfaces.JSONObjectRequestListener;
import com.appzilla.autokartz.API.Api;
import com.appzilla.autokartz.FindParts.HotDeals.HotDealsAdpater;
import com.appzilla.autokartz.FindParts.HotDeals.HotDealsModel;
import com.appzilla.autokartz.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 */
public class SearchFragment extends Fragment {
    private Context context;
    private View view;
    private RecyclerView recyclerView_searchfrag;
    private ArrayList<HotDealsModel> hotDealList=new ArrayList<HotDealsModel>();


    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context=context;
    }

    public SearchFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view=inflater.inflate(R.layout.fragment_search, container, false);

        recyclerView_searchfrag=view.findViewById(R.id.recyclerView_searchfrag);


        HotDeals();

        return view;
    }

    private void HotDeals() {

        AndroidNetworking.get(Api.Hot_DEALS)
                .build()
                .getAsJSONObject(new JSONObjectRequestListener() {
                    @Override
                    public void onResponse(JSONObject response) {
                        if ((response.optString("success")).equals("true")) {
                            try {
                                JSONArray data = response.getJSONObject("data").getJSONArray("hotdeals");

                                for (int i = 0; i <= data.length() - 1; i++) {

                                    String hotdealImage = data.getJSONObject(i).optString("image");

                                    String name = data.getJSONObject(i).optString("name");
                                    String price = data.getJSONObject(i).optString("price");

                                    HotDealsModel hotDealsModel = new HotDealsModel();
                                    hotDealsModel.setHotdeal_imageName(hotdealImage);
                                    hotDealsModel.setProductName(name);
                                    hotDealsModel.setPrice(price);

                                    hotDealList.add(hotDealsModel);
                                    recyclerView_searchfrag.setLayoutManager(new StaggeredGridLayoutManager(2,1));
                                    HotDealsAdpater hotDealsAdpater=new HotDealsAdpater(context,hotDealList);
                                    recyclerView_searchfrag.setAdapter(hotDealsAdpater);


                                }

                            } catch (JSONException e) {
                                e.printStackTrace();
                                Toast.makeText(context, "Something Went Wrong", Toast.LENGTH_SHORT).show();

                            }
                        }
                    }

                    @Override
                    public void onError(ANError anError) {
                        Toast.makeText(context, "Error find" + anError.getErrorBody(), Toast.LENGTH_SHORT).show();
                        Toast.makeText(context, "Something went wrong" + anError.getErrorBody(), Toast.LENGTH_SHORT).show();
                        Log.i("Error find parts ", "" + anError.getErrorBody());

                    }
                });

    }
}
