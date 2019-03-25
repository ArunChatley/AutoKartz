package com.appzilla.autokartz;

import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.appzilla.autokartz.FindGarage.FindGarageFragment;
import com.appzilla.autokartz.FindParts.FindPartsFragment;

public class MainActivity extends AppCompatActivity {

    private TextView text_finddParts, text_findGarage;
    private FrameLayout container_parts, container_garage;
    private LinearLayout layout_findText;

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

                FragmentManager fm = getSupportFragmentManager();
                FragmentTransaction ft = fm.beginTransaction();
                ft.replace(R.id.container_garage, new FindGarageFragment());
                ft.commit();

            }
        });


//        FragmentManager fm=getSupportFragmentManager();
//        FragmentTransaction ft=fm.beginTransaction();
//        ft.replace(R.id.container_corporate,new UserFragment());
//        ft.commit();


    }

    private void initializeViews() {

        text_finddParts = findViewById(R.id.text_finddParts);
        text_findGarage = findViewById(R.id.text_findGarage);
        container_parts = findViewById(R.id.container_parts);
        container_garage = findViewById(R.id.container_garage);
        layout_findText = findViewById(R.id.layout_findText);
    }


}
