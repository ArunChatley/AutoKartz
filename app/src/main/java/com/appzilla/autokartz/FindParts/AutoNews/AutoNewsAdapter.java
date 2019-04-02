package com.appzilla.autokartz.FindParts.AutoNews;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.appzilla.autokartz.FindGarage.ServiceGuide.ServiceGuideModel;
import com.appzilla.autokartz.R;

import java.util.ArrayList;

public class AutoNewsAdapter extends RecyclerView.Adapter<AutoNewsAdapter.NewsHolder> {

    private Context context;
    private ArrayList<AutoNewsModel> arrayList;
    private LayoutInflater inflater;
    private View view;

    public AutoNewsAdapter() {
    }

    public AutoNewsAdapter(Context context, ArrayList<AutoNewsModel> arrayList) {
        this.context = context;
        this.arrayList = arrayList;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public NewsHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        view=inflater.inflate(R.layout.service_guide_view,null,false);
        AutoNewsAdapter.NewsHolder newsHolder=new AutoNewsAdapter.NewsHolder(view);
        return newsHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull NewsHolder newsHolder, int i) {

        newsHolder.autoNews_image.setImageResource(arrayList.get(i).getImage());
        newsHolder.autoNews_textHeader.setText(arrayList.get(i).getAutoNewsText_header());
        newsHolder.autoNews_textSecond.setText(arrayList.get(i).getAutoNewsText());

    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    class NewsHolder extends RecyclerView.ViewHolder{

        ImageView autoNews_image;
        TextView autoNews_textHeader,autoNews_textSecond;

        public NewsHolder(@NonNull View itemView) {
            super(itemView);

            autoNews_image=itemView.findViewById(R.id.serviceView_image);
            autoNews_textHeader=itemView.findViewById(R.id.serviceView_textHeader);
            autoNews_textSecond=itemView.findViewById(R.id.serviceView_textSecond);
        }
    }
}
