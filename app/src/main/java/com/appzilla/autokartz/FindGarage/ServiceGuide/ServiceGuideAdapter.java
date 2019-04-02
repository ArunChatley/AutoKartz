package com.appzilla.autokartz.FindGarage.ServiceGuide;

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

public class ServiceGuideAdapter extends RecyclerView.Adapter<ServiceGuideAdapter.ServiceGuideHolder> {
    private Context context;
    private ArrayList<ServiceGuideModel> arrayList;
    private LayoutInflater inflater;
    private View view;

    public ServiceGuideAdapter() {
    }

    public ServiceGuideAdapter(Context context, ArrayList<ServiceGuideModel> arrayList) {
        this.context = context;
        this.arrayList = arrayList;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public ServiceGuideHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        view=inflater.inflate(R.layout.service_guide_view,null,false);
        ServiceGuideAdapter.ServiceGuideHolder serviceGuideHolder=new ServiceGuideAdapter.ServiceGuideHolder(view);
        return serviceGuideHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ServiceGuideHolder serviceGuideHolder, int i) {

        serviceGuideHolder.serviceView_image.setImageResource(arrayList.get(i).getImage());
        serviceGuideHolder.serviceView_textHeader.setText(arrayList.get(i).getServiceText_header());
        serviceGuideHolder.serviceView_textSecond.setText(arrayList.get(i).getServiceText());

    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    class ServiceGuideHolder extends RecyclerView.ViewHolder {

        ImageView serviceView_image;
        TextView serviceView_textHeader,serviceView_textSecond;

        public ServiceGuideHolder(@NonNull View itemView) {
            super(itemView);

            serviceView_image=itemView.findViewById(R.id.serviceView_image);
            serviceView_textHeader=itemView.findViewById(R.id.serviceView_textHeader);
            serviceView_textSecond=itemView.findViewById(R.id.serviceView_textSecond);


        }
    }

}
