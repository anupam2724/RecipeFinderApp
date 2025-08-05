package com.example.recipefinderapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class IngredientActivity extends AppCompatActivity {

    EditText ingredientsInput;
    Button findRecipesBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ingredient);

        ingredientsInput = findViewById(R.id.ingredientsInput);
        findRecipesBtn = findViewById(R.id.findRecipesBtn);

        findRecipesBtn.setOnClickListener(v -> {
            String ingredients = ingredientsInput.getText().toString().trim();
            if (!ingredients.isEmpty()) {
                Intent intent = new Intent(IngredientActivity.this, RecipeListActivity.class);
                intent.putExtra("INGREDIENTS", ingredients);
                startActivity(intent);
            }
        });
    }
}