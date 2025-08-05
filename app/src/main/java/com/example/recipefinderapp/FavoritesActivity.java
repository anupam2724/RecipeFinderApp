package com.example.recipefinderapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Map;

public class FavoritesActivity extends AppCompatActivity {

    LinearLayout favoritesContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        favoritesContainer = new LinearLayout(this);
        favoritesContainer.setOrientation(LinearLayout.VERTICAL);
        favoritesContainer.setPadding(30, 30, 30, 30);
        setContentView(favoritesContainer);

        SharedPreferences prefs = getSharedPreferences("favorites", MODE_PRIVATE);
        Map<String, ?> allFavorites = prefs.getAll();

        if (allFavorites.isEmpty()) {
            TextView emptyText = new TextView(this);
            emptyText.setText("No favorites yet.");
            emptyText.setTextSize(18f);
            favoritesContainer.addView(emptyText);
            return;
        }

        for (Map.Entry<String, ?> entry : allFavorites.entrySet()) {
            String title = entry.getKey();
            String url = entry.getValue().toString();

            TextView recipeLink = new TextView(this);
            recipeLink.setText("• " + title);
            recipeLink.setTextSize(16f);
            recipeLink.setPadding(0, 20, 0, 20);
            recipeLink.setLayoutParams(new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            ));

            recipeLink.setOnClickListener(v -> {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                startActivity(intent);
            });

            favoritesContainer.addView(recipeLink);
        }
    }
}