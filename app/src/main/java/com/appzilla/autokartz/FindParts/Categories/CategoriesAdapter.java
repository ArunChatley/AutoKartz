package com.appzilla.autokartz.FindParts.Categories;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.appzilla.autokartz.API.Api;
import com.appzilla.autokartz.FindParts.CategoriesPagerAdapter;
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
        holder.categories_header.setText(arrayList.get(position).getCategoriesHeader());


        String image_url= Api.BANNER_IMAGE_ROUTE+arrayList.get(position).getBannerName();



        holder.categories_ViewPager.setAdapter(new CategoriesPagerAdapter(context,arrayList));

    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    class MyViewHolder extends RecyclerView.ViewHolder{

        ImageView categories_images;
        ViewPager categories_ViewPager;
        TextView categories_header;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            categories_images=itemView.findViewById(R.id.categories_images);
            categories_ViewPager=itemView.findViewById(R.id.categories_ViewPager);
            categories_header=itemView.findViewById(R.id.categories_header);

        }
    }



}
