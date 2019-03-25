package com.appzilla.autokartz.FindParts;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.appzilla.autokartz.R;

import java.util.ArrayList;

public class HotDealsAdapter extends RecyclerView.Adapter<HotDealsAdapter.MyViewHolder> {

    private ArrayList<HotDealsModel> arrayList;
    private LayoutInflater inflater;
    private Context context;
    private  View view;


    public HotDealsAdapter() {
    }

    public HotDealsAdapter(ArrayList<HotDealsModel> arrayList,Context context) {
        this.arrayList = arrayList;
        this.context = context;
        this.inflater = LayoutInflater.from(context);

    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        view= inflater.inflate(R.layout.myhotdeal_view,null,false);
        HotDealsAdapter.MyViewHolder myViewHolder=new HotDealsAdapter.MyViewHolder(view);

        return myViewHolder;

    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        holder.hotdeal_images.setImageResource(arrayList.get(position).getImage());
        holder.hotdeal_items.setText(arrayList.get(position).getHotDealItems());
        holder.hotdeal_header.setText(arrayList.get(position).getHeaderItem());

    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    class MyViewHolder extends RecyclerView.ViewHolder{

        ImageView hotdeal_images;
        TextView hotdeal_items,hotdeal_header;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            hotdeal_images=itemView.findViewById(R.id.hotdeal_images);
            hotdeal_items=itemView.findViewById(R.id.hotdeal_items);
            hotdeal_header=itemView.findViewById(R.id.hotdeal_header);

        }
    }



}
