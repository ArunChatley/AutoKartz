package com.appzilla.autokartz;

import android.support.annotation.NonNull;
import android.support.design.widget.BottomNavigationView;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.appzilla.autokartz.Cartz.CartzFragment;
import com.appzilla.autokartz.FindGarage.FindGarageFragment;
import com.appzilla.autokartz.FindParts.FindPartsFragment;
import com.appzilla.autokartz.Navigation.NavigationFragment;
import com.appzilla.autokartz.Profile.BasicInformation.BasicInfoFragment;
import com.appzilla.autokartz.Profile.ProfileFragment;
import com.appzilla.autokartz.Search.SearchFragment;

public class MainActivity extends AppCompatActivity {

    private TextView text_finddParts, text_findGarage;
    private FrameLayout container_parts, container_garage;
    private LinearLayout layout_findText;
    private BottomNavigationView bottomNav_autoKartz;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();

        container_parts.setVisibility(View.VISIBLE);
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.add(R.id.container_parts, new FindPartsFragment());
        ft.commit();


        text_finddParts.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                container_parts.setVisibility(View.VISIBLE);
                container_garage.setVisibility(View.GONE);
                text_finddParts.setBackgroundColor(getResources().getColor(R.color.orange));
                text_findGarage.setBackgroundColor(getResources().getColor(R.color.md_blue_grey_900));

                FragmentManager fm = getSupportFragmentManager();
                FragmentTransaction ft = fm.beginTransaction();
                ft.replace(R.id.container_parts, new FindPartsFragment());
                ft.commit();
            }
        });

        text_findGarage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                container_garage.setVisibility(View.VISIBLE);
                container_parts.setVisibility(View.GONE);
                text_findGarage.setBackgroundColor(getResources().getColor(R.color.orange));
                text_finddParts.setBackgroundColor(getResources().getColor(R.color.md_blue_grey_900));

                FragmentManager fm = getSupportFragmentManager();
                FragmentTransaction ft = fm.beginTransaction();
                ft.replace(R.id.container_garage, new FindGarageFragment());
                ft.commit();
            }
        });


        BottomNavigationView.OnNavigationItemSelectedListener itemSelectedListener=new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {

                container_garage.setVisibility(View.GONE);

                switch (menuItem.getItemId()){

                    case R.id.bottom_nav_home:
                        container_parts.setVisibility(View.VISIBLE);
                        layout_findText.setVisibility(View.VISIBLE);
                        text_finddParts.setBackgroundColor(getResources().getColor(R.color.orange));
                        text_findGarage.setBackgroundColor(getResources().getColor(R.color.md_blue_grey_900));
                        FragmentManager fm = getSupportFragmentManager();
                        FragmentTransaction ft = fm.beginTransaction();
                        ft.replace(R.id.container_parts, new FindPartsFragment());
                        ft.commit();
                        break;

                    case R.id.bottom_nav_search:
                        container_parts.setVisibility(View.VISIBLE);
                        layout_findText.setVisibility(View.GONE);
                        FragmentManager fm2 = getSupportFragmentManager();
                        FragmentTransaction ft2 = fm2.beginTransaction();
                        ft2.replace(R.id.container_parts, new SearchFragment());
                        ft2.commit();
                        break;

                    case R.id.bottom_nav_cartz:
                        container_parts.setVisibility(View.VISIBLE);
                        layout_findText.setVisibility(View.GONE);
                        FragmentManager fm3 = getSupportFragmentManager();
                        FragmentTransaction ft3 = fm3.beginTransaction();
                        ft3.replace(R.id.container_parts, new CartzFragment());
                        ft3.commit();
                        break;


                    case R.id.bottom_nav_profile:
                        container_parts.setVisibility(View.VISIBLE);
                        layout_findText.setVisibility(View.GONE);
                        FragmentManager fm4 = getSupportFragmentManager();
                        FragmentTransaction ft4 = fm4.beginTransaction();
                        ft4.replace(R.id.container_parts, new ProfileFragment());
                        ft4.commit();
                        break;


                    case R.id.bottom_nav_navigation:
                        container_parts.setVisibility(View.VISIBLE);
                        layout_findText.setVisibility(View.GONE);
                        FragmentManager fm5 = getSupportFragmentManager();
                        FragmentTransaction ft5 = fm5.beginTransaction();
                        ft5.replace(R.id.container_parts, new NavigationFragment());
                        ft5.commit();
                        break;

                }


                return false;
            }
        };


        bottomNav_autoKartz.setOnNavigationItemSelectedListener(itemSelectedListener);


//        FragmentManager fm=getSupportFragmentManager();
//        FragmentTransaction ft=fm.beginTransaction();
//        ft.replace(R.id.container_corporate,new UserFragment());
//        ft.commit();

      //  loadFragment(new BasicInfoFragment());


    }

    private void loadFragment(Fragment fragment) {

        FragmentManager fragmentManager = getSupportFragmentManager();
        fragmentManager.beginTransaction().replace(R.id.container_parts, fragment).addToBackStack("").commit();
    }

    private void initializeViews() {

        text_finddParts = findViewById(R.id.text_finddParts);
        text_findGarage = findViewById(R.id.text_findGarage);
        container_parts = findViewById(R.id.container_parts);
        container_garage = findViewById(R.id.container_garage);
        layout_findText = findViewById(R.id.layout_findText);
        bottomNav_autoKartz = findViewById(R.id.bottomNav_autoKartz);


    }




}
