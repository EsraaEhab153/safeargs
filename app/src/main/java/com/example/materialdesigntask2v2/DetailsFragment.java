package com.example.materialdesigntask2v2;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import java.text.NumberFormat;
import java.util.Locale;

public class DetailsFragment extends Fragment {

    private Meal meal;

    private ImageView imageViewFood;
    private TextView tvMealName;
    private TextView tvPrice;
    private TextView tvDescription;
    private TextView tvTime;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        if (getArguments() != null) {
            DetailsFragmentArgs args = DetailsFragmentArgs.fromBundle(getArguments());
            meal = args.getMeal();
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_details, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);


        imageViewFood = view.findViewById(R.id.imageView19);
        tvMealName = view.findViewById(R.id.textView13);
        tvPrice = view.findViewById(R.id.textView19);
        tvDescription = view.findViewById(R.id.textView15);
        tvTime = view.findViewById(R.id.textView17);


        if (meal != null) {
            imageViewFood.setImageResource(meal.getImageRes());
            tvMealName.setText(meal.getName());


            NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("en", "NG"));
            tvPrice.setText(formatter.format(meal.getPrice()));

            tvDescription.setText(meal.getDescription());
            tvTime.setText(meal.getTime());
        }
    }
}