package com.example.materialdesigntask2v2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class MealAdapter extends RecyclerView.Adapter<MealAdapter.MealViewHolder> {

    private List<Meal> mealList;
    private OnItemClickListener listener;


    public interface OnItemClickListener {
        void onItemClick(Meal meal);
    }

    public MealAdapter(List<Meal> mealList) {
        this.mealList = mealList;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public MealViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.grid_item, parent, false);
        return new MealViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MealViewHolder holder, int position) {
        Meal meal = mealList.get(position);

        holder.imageViewMeal.setImageResource(meal.getImageRes());
        holder.tvMealName.setText(meal.getName());


        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("en", "NG"));
        String priceFormatted = formatter.format(meal.getPrice());
        holder.tvPrice.setText(priceFormatted);


        holder.imageViewFavorite.setOnClickListener(v -> {
            meal.setFavorite(!meal.isFavorite());
            notifyItemChanged(position);
        });

        // Handle item click
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(meal);
            }
        });
    }

    @Override
    public int getItemCount() {
        return mealList.size();
    }

    static class MealViewHolder extends RecyclerView.ViewHolder {

        ImageView imageViewMeal, imageViewFavorite;
        TextView tvMealName, tvPrice;

        public MealViewHolder(@NonNull View itemView) {
            super(itemView);

            imageViewMeal = itemView.findViewById(R.id.imageViewMeal);
            imageViewFavorite = itemView.findViewById(R.id.imageView15);
            tvMealName = itemView.findViewById(R.id.textView11);
            tvPrice = itemView.findViewById(R.id.textView12);
        }
    }
}