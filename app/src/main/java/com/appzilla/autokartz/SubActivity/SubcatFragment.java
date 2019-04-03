package com.appzilla.autokartz.SubActivity;


import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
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
public class SubcatFragment extends Fragment {
    private Context context;
    private View view;
    private RecyclerView recyclerView_subCategoried;
    private ArrayList<HotDealsModel> hotDealList = new ArrayList<HotDealsModel>();

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context=context;
    }

    public SubcatFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view=inflater.inflate(R.layout.fragment_subcat, container, false);

        recyclerView_subCategoried=view.findViewById(R.id.recyclerView_subCategoried);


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

                                recyclerView_subCategoried.setLayoutManager(new StaggeredGridLayoutManager(2,1));
                                hotDealList.add(new HotDealsModel(image_name));

                                HotDealsAdpater hotDealsAdpater = new HotDealsAdpater(context, hotDealList);


                                recyclerView_subCategoried.setAdapter(hotDealsAdpater);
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




        return view;
    }

}
