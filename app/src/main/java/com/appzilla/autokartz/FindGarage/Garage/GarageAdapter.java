package com.appzilla.autokartz.FindGarage.Garage;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.appzilla.autokartz.R;

import java.util.ArrayList;

public class GarageAdapter extends RecyclerView.Adapter<GarageAdapter.GarageViewHolder> {

    private Context context;
    private ArrayList<GarageModel> arrayList;
    private LayoutInflater inflater;
    private View view;

    public GarageAdapter() {
    }

    public GarageAdapter(Context context, ArrayList<GarageModel> arrayList) {
        this.context = context;
        this.arrayList = arrayList;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public GarageViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        view=inflater.inflate(R.layout.garage_view,null,false);
        GarageAdapter.GarageViewHolder garageViewHolder=new GarageAdapter.GarageViewHolder(view);

        return garageViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull GarageViewHolder garageViewHolder, int i) {

        garageViewHolder.garage_images.setImageResource(arrayList.get(i).getImage());


    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    class GarageViewHolder extends RecyclerView.ViewHolder{

        ImageView garage_images;

        public GarageViewHolder(@NonNull View itemView) {
            super(itemView);

            garage_images=itemView.findViewById(R.id.garage_images);
        }
    }
}
