package com.appzilla.autokartz.FindParts.Categories;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.view.ViewPager;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.appzilla.autokartz.FindParts.CategoriesPagerAdapter;
import com.appzilla.autokartz.R;
import com.appzilla.autokartz.SubActivity.SubcatFragment;

import java.util.ArrayList;

public class CategoriesAdapter extends RecyclerView.Adapter<CategoriesAdapter.MyViewHolder> {

    private ArrayList<CategoriesModel> arrayList;
    private LayoutInflater inflater;
    private Context context;
    private View view;


    public CategoriesAdapter() {
    }

    public CategoriesAdapter(ArrayList<CategoriesModel> arrayList, Context context) {
        this.arrayList = arrayList;
        this.context = context;
        this.inflater = LayoutInflater.from(context);

    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        view = inflater.inflate(R.layout.categories_view, null, false);
        CategoriesAdapter.MyViewHolder myViewHolder = new CategoriesAdapter.MyViewHolder(view);

        return myViewHolder;

    }

    @Override
    public void onBindViewHolder(@NonNull final MyViewHolder holder, int position) {

//        holder.categories_images.setImageResource(arrayList.get(position).getImage());

        CategoriesModel categoriesModel=arrayList.get(position);


        holder.categories_header.setText(categoriesModel.getCategoriesHeader());

        holder.categories_images.setImageResource(arrayList.get(position).getImage());

//        holder.categories_header.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                Fragment fragment = new SubcatFragment();
//                FragmentManager fragmentManager = ((AppCompatActivity)context).getSupportFragmentManager();
//                fragmentManager.beginTransaction().replace(R.id.container_parts, fragment).addToBackStack("").commit();
//
////                context.startActivity(new Intent(context, SubActivity.class));
//            }
//        });
        // String image_url= Api.HOT_DEALS_PRODUCTS_IMAGE_ROUTE+arrayList.get(position).getBannerName();

       /* for (int i=0;i<arrayImages.length;i++){

        }
       */
        // Glide.with(context).load(image_url).into(holder.categories_images);
        Log.i("CategoryModel ",""+categoriesModel.getImgArray());

        holder.categories_ViewPager.setAdapter(new CategoriesPagerAdapter(context, categoriesModel.getImgArray()));

    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }

    class MyViewHolder extends RecyclerView.ViewHolder {

        ImageView categories_images;
        ViewPager categories_ViewPager;
        TextView categories_header;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            categories_images = itemView.findViewById(R.id.categories_images);
            categories_ViewPager = itemView.findViewById(R.id.categories_ViewPager);
            categories_header = itemView.findViewById(R.id.categories_header);

        }
    }


}
