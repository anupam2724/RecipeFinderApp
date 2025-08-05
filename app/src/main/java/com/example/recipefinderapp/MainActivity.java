package com.example.recipefinderapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText ingredientsInput;
    Button findRecipesButton, viewFavoritesButton, vegButton, nonVegButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ingredientsInput = findViewById(R.id.ingredientsInput);
        findRecipesButton = findViewById(R.id.findRecipesButton);
        viewFavoritesButton = findViewById(R.id.viewFavoritesButton);
        vegButton = findViewById(R.id.vegButton);
        nonVegButton = findViewById(R.id.nonVegButton);

        findRecipesButton.setOnClickListener(v -> {
            String ingredients = ingredientsInput.getText().toString().trim();
            if (ingredients.isEmpty()) {
                Toast.makeText(this, "Please enter some ingredients", Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(MainActivity.this, RecipeListActivity.class);
                intent.putExtra("ingredients", ingredients);
                startActivity(intent);
            }
        });

        vegButton.setOnClickListener(v -> {
            String ingredients = ingredientsInput.getText().toString().trim();
            if (ingredients.isEmpty()) {
                Toast.makeText(this, "Please enter ingredients first", Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(MainActivity.this, RecipeListActivity.class);
                intent.putExtra("ingredients", ingredients);
                intent.putExtra("filter", "vegetarian");
                startActivity(intent);
            }
        });

        nonVegButton.setOnClickListener(v -> {
            String ingredients = ingredientsInput.getText().toString().trim();
            if (ingredients.isEmpty()) {
                Toast.makeText(this, "Please enter ingredients first", Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(MainActivity.this, RecipeListActivity.class);
                intent.putExtra("ingredients", ingredients);
                intent.putExtra("filter", "non-vegetarian");
                startActivity(intent);
            }
        });

        viewFavoritesButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FavoritesActivity.class);
            startActivity(intent);
        });
    }
}