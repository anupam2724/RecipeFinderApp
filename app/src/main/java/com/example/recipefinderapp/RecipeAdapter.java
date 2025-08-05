package com.example.recipefinderapp;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class RecipeAdapter extends RecyclerView.Adapter<RecipeAdapter.RecipeViewHolder> {

    Context context;
    List<Recipe> recipeList;

    public RecipeAdapter(Context context, List<Recipe> recipeList) {
        this.context = context;
        this.recipeList = recipeList;
    }

    @NonNull
    @Override
    public RecipeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.recipe_item, parent, false);
        return new RecipeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecipeViewHolder holder, int position) {
        Recipe recipe = recipeList.get(position);

        holder.title.setText(recipe.getTitle());
        Glide.with(context).load(recipe.getImage()).into(holder.image);

        String recipeUrl = "https://spoonacular.com/recipes/" +
                recipe.getTitle().replace(" ", "-") + "-" + recipe.getId();


        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(recipeUrl));
            context.startActivity(intent);
        });


        holder.favoriteButton.setOnClickListener(v -> {
            SharedPreferences prefs = context.getSharedPreferences("favorites", Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString(recipe.getTitle(), recipeUrl);
            editor.apply();

            Toast.makeText(context, "Added to Favorites", Toast.LENGTH_SHORT).show();
        });


        holder.shareButton.setOnClickListener(v -> {
            String shareText = "Check out this recipe: " + recipe.getTitle() +
                    "\nLink: " + recipeUrl;

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);
            context.startActivity(Intent.createChooser(shareIntent, "Share recipe via"));
        });
    }

    @Override
    public int getItemCount() {
        return recipeList.size();
    }

    public static class RecipeViewHolder extends RecyclerView.ViewHolder {
        ImageView image, favoriteButton, shareButton;
        TextView title;

        public RecipeViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.recipeImage);
            title = itemView.findViewById(R.id.recipeTitle);
            favoriteButton = itemView.findViewById(R.id.favoriteButton);
            shareButton = itemView.findViewById(R.id.shareButton); // NEW: Share button
        }
    }
}