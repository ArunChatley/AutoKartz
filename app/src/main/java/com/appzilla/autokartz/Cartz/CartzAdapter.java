package com.appzilla.autokartz.Cartz;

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

public class CartzAdapter extends RecyclerView.Adapter<CartzAdapter.CartzViewHolder> {
    private Context context;
    private ArrayList<CartzModel> arrayList;
    private LayoutInflater inflater;
    private View view;
    private int count=0;

    public CartzAdapter() {
    }

    public CartzAdapter(Context context, ArrayList<CartzModel> arrayList) {
        this.context = context;
        this.arrayList = arrayList;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public CartzViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        view=inflater.inflate(R.layout.cartz_view,null,false);
        CartzAdapter.CartzViewHolder cartzViewHolder=new CartzAdapter.CartzViewHolder(view);
        return cartzViewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull final CartzViewHolder cartzViewHolder, int i) {

        cartzViewHolder.cartz_image.setImageResource(arrayList.get(i).getCartz_itemImage());
        cartzViewHolder.cartz_textHeader.setText(arrayList.get(i).getCartz_itemName());
        cartzViewHolder.cartz_textquantity.setText(arrayList.get(i).getCartz_itemQuantity());

        cartzViewHolder.plus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                count++;
                cartzViewHolder.textvalue.setText(String.valueOf(count));


            }
        });

        cartzViewHolder.minus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                count--;
                cartzViewHolder.textvalue.setText(String.valueOf(count));


            }
        });


    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    class CartzViewHolder extends RecyclerView.ViewHolder{

        TextView cartz_textHeader,cartz_textquantity,plus,minus,textvalue;
        ImageView cartz_image;

        public CartzViewHolder(@NonNull View itemView) {
            super(itemView);

            cartz_image=itemView.findViewById(R.id.cartz_image);
            cartz_textHeader=itemView.findViewById(R.id.cartz_textHeader);
            cartz_textquantity=itemView.findViewById(R.id.cartz_textquantity);
            plus=itemView.findViewById(R.id.plus);
            minus=itemView.findViewById(R.id.minus);
            textvalue=itemView.findViewById(R.id.textvalue);

        }
    }
}
