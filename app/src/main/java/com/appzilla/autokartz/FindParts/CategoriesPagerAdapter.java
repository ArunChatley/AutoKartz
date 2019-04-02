package com.appzilla.autokartz.FindParts;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v4.view.PagerAdapter;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.appzilla.autokartz.API.Api;
import com.appzilla.autokartz.FindParts.Categories.CategoriesModel;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class CategoriesPagerAdapter extends PagerAdapter {
    private Context context;
    private String[] banner_imageUrls;
    private ArrayList<CategoriesModel> arrayList=new ArrayList<>();
    private LayoutInflater layoutInflater;


    public CategoriesPagerAdapter(Context context, ArrayList<CategoriesModel> arrayList) {
        this.context = context;
        this.arrayList = arrayList;
    }

    public CategoriesPagerAdapter(Context context, String[] banner_imageUrls) {
        this.context = context;
        this.banner_imageUrls = banner_imageUrls;
    }



    @Override
    public int getCount() {
        return arrayList.size();
    }

    @Override
    public boolean isViewFromObject(@NonNull View view, @NonNull Object object) {

        return view == (object);
    }


    @NonNull
    @Override
    public Object instantiateItem(@NonNull ViewGroup container, int position) {
        ImageView imageView=new ImageView(context);

        Picasso.get()
                .load( Api.BANNER_IMAGE_ROUTE+arrayList.get(position).getBannerName())
                .fit()
                .centerCrop()
                .into(imageView);
        container.addView(imageView);

        Log.i("HamARI iMAGES KA uRL ",""+Api.BANNER_IMAGE_ROUTE+arrayList.get(position).getBannerName());
        return imageView;

    }

    @Override
    public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        container.removeView((View) object);
    }
}
