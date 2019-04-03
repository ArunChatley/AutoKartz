package com.appzilla.autokartz.Profile;


import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.appzilla.autokartz.Profile.AppFeedback.AppFeedbackFragment;
import com.appzilla.autokartz.Profile.BasicInformation.BasicInfoFragment;
import com.appzilla.autokartz.Profile.ChangePassword.ChangePassFragment;
import com.appzilla.autokartz.Profile.CustomerService.CustomerServiceFragment;
import com.appzilla.autokartz.Profile.FAQs.FaqsFragment;
import com.appzilla.autokartz.Profile.ManageAddress.ManageAddressFragment;
import com.appzilla.autokartz.Profile.MyGarage.MyGarageFragment;
import com.appzilla.autokartz.Profile.MyOrders.MyOrdersFragment;
import com.appzilla.autokartz.Profile.MyWallet.MyWalletFragment;
import com.appzilla.autokartz.Profile.RegisteredGarage.RegisteredGarageFragment;
import com.appzilla.autokartz.Profile.ReviewRating.ReviewRatingFragment;
import com.appzilla.autokartz.R;

/**
 * A simple {@link Fragment} subclass.
 */
public class ProfileFragment extends Fragment {
    private Context context;
    private View view;
    private LinearLayout profile_basicInfo, profile_manageAddress, profile_changePass,
            profile_myReview, profile_registeredGarage,
            profile_myGarage, profile_myOrders,
            profile_myWallet, profile_customerService, profile_faqs, profile_feedBack;

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        this.context = context;
    }

    public ProfileFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_profile, container, false);

        initializeViews();


        profile_basicInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                /* startActivity(new Intent(context, BasicInfoActivity.class));*/
                Fragment fragment = new BasicInfoFragment();
                FragmentManager fragmentManager = getFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.container_parts, fragment).addToBackStack("").commit();
            }
        });

        profile_manageAddress.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Fragment fragment = new ManageAddressFragment();
                FragmentManager fragmentManager = getFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.container_parts, fragment).addToBackStack("").commit();
            }
        });

        profile_changePass.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Fragment fragment = new ChangePassFragment();
                FragmentManager fragmentManager = getFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.container_parts, fragment).addToBackStack("").commit();
            }
        });

        profile_myReview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Fragment fragment = new ReviewRatingFragment();
                FragmentManager fragmentManager = getFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.container_parts, fragment).addToBackStack("").commit();
            }
        });

        profile_registeredGarage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Fragment fragment = new RegisteredGarageFragment();
                FragmentManager fragmentManager = getFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.container_parts, fragment).addToBackStack("").commit();
            }
        });


        profile_myGarage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Fragment fragment = new MyGarageFragment();
                FragmentManager fragmentManager = getFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.container_parts, fragment).addToBackStack("").commit();
            }
        });

        profile_myOrders.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Fragment fragment = new MyOrdersFragment();
                FragmentManager fragmentManager = getFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.container_parts, fragment).addToBackStack("").commit();
            }
        });

        profile_myWallet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Fragment fragment = new MyWalletFragment();
                FragmentManager fragmentManager = getFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.container_parts, fragment).addToBackStack("").commit();
            }
        });

        profile_customerService.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Fragment fragment = new CustomerServiceFragment();
                FragmentManager fragmentManager = getFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.container_parts, fragment).addToBackStack("").commit();
            }
        });

        profile_faqs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Fragment fragment = new FaqsFragment();
                FragmentManager fragmentManager = getFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.container_parts, fragment).addToBackStack("").commit();
            }
        });

        profile_feedBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Fragment fragment = new AppFeedbackFragment();
                FragmentManager fragmentManager = getFragmentManager();
                fragmentManager.beginTransaction().replace(R.id.container_parts, fragment).addToBackStack("").commit();
            }
        });


        return view;
    }

    private void initializeViews() {


        profile_basicInfo = view.findViewById(R.id.profile_basicInfo);
        profile_manageAddress = view.findViewById(R.id.profile_manageAddress);
        profile_changePass = view.findViewById(R.id.profile_changePass);
        profile_myReview = view.findViewById(R.id.profile_myReview);
        profile_registeredGarage = view.findViewById(R.id.profile_registeredGarage);
        profile_myGarage = view.findViewById(R.id.profile_myGarage);
        profile_myOrders = view.findViewById(R.id.profile_myOrders);
        profile_myWallet = view.findViewById(R.id.profile_myWallet);
        profile_customerService = view.findViewById(R.id.profile_customerService);
        profile_faqs = view.findViewById(R.id.profile_faqs);
        profile_feedBack = view.findViewById(R.id.profile_feedBack);


    }

}
