package com.appzilla.autokartz.FindGarage.Bookings;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.appzilla.autokartz.R;

import java.util.ArrayList;

public class BookingsAdapter extends RecyclerView.Adapter<BookingsAdapter.BookingsHolder> {
    private Context context;
    private ArrayList<BookingsModel> arrayList;
    private LayoutInflater inflater;
    private View view;


    public BookingsAdapter() {
    }

    public BookingsAdapter(Context context, ArrayList<BookingsModel> arrayList) {
        this.context = context;
        this.arrayList = arrayList;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public BookingsHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        view=inflater.inflate(R.layout.garage_bookings_view,null,false);
        BookingsAdapter.BookingsHolder bookingsHolder=new BookingsAdapter.BookingsHolder(view);
        return bookingsHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull BookingsHolder bookingsHolder, int i) {

        bookingsHolder.text_bookingsName.setText(arrayList.get(i).getText_bookingsName());
        bookingsHolder.text_bookingsDate.setText(arrayList.get(i).getText_bookingsDate());

    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    class BookingsHolder extends RecyclerView.ViewHolder{
        TextView text_bookingsName,text_bookingsDate;

        public BookingsHolder(@NonNull View itemView) {
            super(itemView);

            text_bookingsName=itemView.findViewById(R.id.text_bookingsName);
            text_bookingsDate=itemView.findViewById(R.id.text_bookingsDate);
        }
    }
 }
