package com.appzilla.autokartz.Cartz;


import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.appzilla.autokartz.R;

import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 */
public class CartzFragment extends Fragment {
    private Context context;
    private View view;
    private RecyclerView recyclerView_cartz;
    private ArrayList<CartzModel> arrayList=new ArrayList<>();


    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context=context;
    }

    public CartzFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
       view= inflater.inflate(R.layout.fragment_cartz, container, false);
       initializeViews();

       cartzList();



        return view;
    }


    private void initializeViews() {
        recyclerView_cartz=view.findViewById(R.id.recyclerView_cartz);
    }

    private void cartzList() {
        for (int i=1;i<=10;i++){
            arrayList.add(new CartzModel("Toyota Fortuner Lexus Design Body Kit","₹ 92,620",R.drawable.bearing));
        }


        recyclerView_cartz.setLayoutManager(new LinearLayoutManager(context,LinearLayoutManager.VERTICAL,false));
        CartzAdapter cartzAdapter=new CartzAdapter(context,arrayList);
        recyclerView_cartz.setAdapter(cartzAdapter);

    }


}
