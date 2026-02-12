package com.example.materialdesigntask2v2;



import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.materialdesigntask2v2.Meal;
import com.example.materialdesigntask2v2.MealAdapter;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private RecyclerView recyclerView;
    private MealAdapter mealAdapter;
    private List<Meal> mealList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.gridMeals);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));


        initializeMealList();

        mealAdapter = new MealAdapter(mealList);


        mealAdapter.setOnItemClickListener(meal -> {

            HomeFragmentDirections.ActionHomeFragmentToDetailsFragment action =
                    HomeFragmentDirections.actionHomeFragmentToDetailsFragment(meal);
            Navigation.findNavController(view).navigate(action);
        });

        recyclerView.setAdapter(mealAdapter);
    }

    private void initializeMealList() {
        mealList = new ArrayList<>();

        mealList.add(new Meal(
                "Beef Burger",
                4200.00,
                R.drawable.meal1,
                "Delicious beef burger with fresh ingredients",
                "15-20 min"
        ));
        mealList.add(new Meal(
                "Chicken Pizza",
                5500.00,
                R.drawable.meal2,
                "Italian style chicken pizza",
                "25-30 min"
        ));
        mealList.add(new Meal(
                "Chicken Pizza",
                5500.00,
                R.drawable.meal3,
                "Italian style chicken pizza",
                "25-30 min"
        ));

    }
}