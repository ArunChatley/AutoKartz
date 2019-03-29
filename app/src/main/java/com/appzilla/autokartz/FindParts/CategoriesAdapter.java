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

public class CategoriesAdapter extends RecyclerView.Adapter<CategoriesAdapter.MyViewHolder> {

    private ArrayList<CategoriesModel> arrayList;
    private LayoutInflater inflater;
    private Context context;
    private  View view;


    public CategoriesAdapter() {
    }

    public CategoriesAdapter(ArrayList<CategoriesModel> arrayList, Context context) {
        this.arrayList = arrayList;
        this.context = context;
        this.inflater = LayoutInflater.from(context);

    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        view= inflater.inflate(R.layout.categories_view,null,false);
        CategoriesAdapter.MyViewHolder myViewHolder=new CategoriesAdapter.MyViewHolder(view);

        return myViewHolder;

    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {

        holder.categories_images.setImageResource(arrayList.get(position).getImage());
        holder.categories_items.setText(arrayList.get(position).getCategoriesItem());
        holder.categories_header.setText(arrayList.get(position).getCategoriesHeader());
        holder.categories_img.setImageResource(arrayList.get(position).getImage_two());

    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    class MyViewHolder extends RecyclerView.ViewHolder{

        ImageView categories_images,categories_img;
        TextView categories_items,categories_header;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            categories_images=itemView.findViewById(R.id.categories_images);
            categories_img=itemView.findViewById(R.id.categories_img);
            categories_items=itemView.findViewById(R.id.categories_items);
            categories_header=itemView.findViewById(R.id.categories_header);

        }
    }



}
