package com.appzilla.autokartz.FindParts.HotDeals;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.appzilla.autokartz.API.Api;
import com.appzilla.autokartz.R;
import com.bumptech.glide.Glide;

import java.util.ArrayList;

public class HotDealsAdpater extends RecyclerView.Adapter<HotDealsAdpater.HotDealViewHolder> {

    private Context context;
    private ArrayList<HotDealsModel> arrayList;
    private LayoutInflater inflater;
    private View view;

    public HotDealsAdpater() {
    }

    public HotDealsAdpater(Context context, ArrayList<HotDealsModel> arrayList) {
        this.context = context;
        this.arrayList = arrayList;
        this.inflater = LayoutInflater.from(context);

    }

    @NonNull
    @Override
    public HotDealViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        view=inflater.inflate(R.layout.hotdeal_view,null,false);
        HotDealsAdpater.HotDealViewHolder viewHolder=new HotDealsAdpater.HotDealViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull HotDealViewHolder hotDealViewHolder, int i) {

        HotDealsModel hotDealsModel=arrayList.get(i);

        Glide.with(context).load(Api.HOT_DEALS_PRODUCTS_IMAGE_ROUTE
                +hotDealsModel.getHotdeal_imageName()).into(hotDealViewHolder.image_hotdeal);

        hotDealViewHolder.hotDeal_product.setText(hotDealsModel.getProductName());
        hotDealViewHolder.hotDeal_price.setText("₹"+hotDealsModel.getPrice());



    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    class HotDealViewHolder extends RecyclerView.ViewHolder{
        ImageView image_hotdeal;
        TextView hotDeal_product,hotDeal_price;

        public HotDealViewHolder(@NonNull View itemView) {
            super(itemView);

            image_hotdeal=itemView.findViewById(R.id.image_hotdeal);
            hotDeal_product=itemView.findViewById(R.id.hotDeal_product);
            hotDeal_price=itemView.findViewById(R.id.hotDeal_price);
        }
    }
}
