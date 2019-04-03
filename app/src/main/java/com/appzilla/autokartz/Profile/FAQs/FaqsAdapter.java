package com.appzilla.autokartz.Profile.FAQs;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.appzilla.autokartz.R;

import java.util.ArrayList;

public class FaqsAdapter  extends RecyclerView.Adapter<FaqsAdapter.FaqsHolder> {

    private Context context;
    private ArrayList<FaqsModel> arrayList;
    private LayoutInflater inflater;
    private View view;

    public FaqsAdapter() {
    }

    public FaqsAdapter(Context context, ArrayList<FaqsModel> arrayList) {
        this.context = context;
        this.arrayList = arrayList;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public FaqsHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        view=inflater.inflate(R.layout.faqs_view,null,false);
        FaqsAdapter.FaqsHolder faqsHolder=new FaqsAdapter.FaqsHolder(view);
        return faqsHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull FaqsHolder faqsHolder, int i) {

        faqsHolder.faqs_header.setText(arrayList.get(i).getFaqs_header());
        faqsHolder.faqs_text.setText(arrayList.get(i).getFaqs_answer());

    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    class FaqsHolder extends RecyclerView.ViewHolder{
        TextView faqs_header,faqs_text;

        public FaqsHolder(@NonNull View itemView) {
            super(itemView);
            faqs_header=itemView.findViewById(R.id.faqs_header);
            faqs_text=itemView.findViewById(R.id.faqs_text);
        }
    }
}
