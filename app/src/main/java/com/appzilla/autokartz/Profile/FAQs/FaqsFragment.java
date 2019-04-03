package com.appzilla.autokartz.Profile.FAQs;


import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.appzilla.autokartz.R;

import java.util.ArrayList;

/**
 * A simple {@link Fragment} subclass.
 */
public class FaqsFragment extends Fragment {
    private Context context;
    private View view;

    private RecyclerView recyclerView_FAQs;
    private ArrayList<FaqsModel> arrayList=new ArrayList<FaqsModel>();

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context=context;
    }

    public FaqsFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view=inflater.inflate(R.layout.fragment_faqs, container, false);
        initializeViews();

        faqsList();


        return view;
    }

    private void faqsList() {

        arrayList.add(new FaqsModel(getResources().getString(R.string.ques1),getResources().getString(R.string.ans1)));
        arrayList.add(new FaqsModel(getResources().getString(R.string.ques2),getResources().getString(R.string.ans2)));
        arrayList.add(new FaqsModel(getResources().getString(R.string.ques3),getResources().getString(R.string.ans3)));
        arrayList.add(new FaqsModel(getResources().getString(R.string.ques4),getResources().getString(R.string.ans4)));
        arrayList.add(new FaqsModel(getResources().getString(R.string.ques5),getResources().getString(R.string.ans5)));
        arrayList.add(new FaqsModel(getResources().getString(R.string.ques6),getResources().getString(R.string.ans6)));
        arrayList.add(new FaqsModel(getResources().getString(R.string.ques7),getResources().getString(R.string.ans7)));


        arrayList.add(new FaqsModel(getResources().getString(R.string.ques8),getResources().getString(R.string.ans8)));
        arrayList.add(new FaqsModel(getResources().getString(R.string.ques9),getResources().getString(R.string.ans9)));
        arrayList.add(new FaqsModel(getResources().getString(R.string.ques10),getResources().getString(R.string.ans10)));
        arrayList.add(new FaqsModel(getResources().getString(R.string.ques11),getResources().getString(R.string.ans11)));
        arrayList.add(new FaqsModel(getResources().getString(R.string.ques12),getResources().getString(R.string.ans12)));
        arrayList.add(new FaqsModel(getResources().getString(R.string.ques13),getResources().getString(R.string.ans13)));
        arrayList.add(new FaqsModel(getResources().getString(R.string.ques14),getResources().getString(R.string.ans14)));


        recyclerView_FAQs.setLayoutManager(new LinearLayoutManager(context,LinearLayoutManager.VERTICAL,false));
        FaqsAdapter adapter=new FaqsAdapter(context,arrayList);
        recyclerView_FAQs.setAdapter(adapter);

    }

    private void initializeViews() {
        recyclerView_FAQs=view.findViewById(R.id.recyclerView_FAQs);
    }

}
