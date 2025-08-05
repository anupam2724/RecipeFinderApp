package com.example.recipefinderapp;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class RecipeListActivity extends AppCompatActivity {

    RecyclerView recipeRecyclerView;
    ProgressBar progressBar;
    RecipeAdapter adapter;
    List<Recipe> recipeList;
    RequestQueue requestQueue;

    String ingredients = "";
    String dietFilter = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_list);

        recipeRecyclerView = findViewById(R.id.recipeRecyclerView);
        progressBar = findViewById(R.id.progressBar);

        recipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        recipeList = new ArrayList<>();
        adapter = new RecipeAdapter(this, recipeList);
        recipeRecyclerView.setAdapter(adapter);

        ingredients = getIntent().getStringExtra("ingredients");
        dietFilter = getIntent().getStringExtra("filter");

        if (ingredients != null && !ingredients.isEmpty()) {
            fetchRecipes(ingredients, dietFilter);
        } else if (dietFilter != null && !dietFilter.isEmpty()) {
            fetchRecipes("rice,tomato,onion", dietFilter); // default ingredients if none provided
        } else {
            Toast.makeText(this, "No ingredients provided", Toast.LENGTH_SHORT).show();
        }
    }

    private void fetchRecipes(String ingredients, String dietFilter) {
        String apiKey = "c9ddb485b68840afa229b0ce5d7ffb22";
        String url = "https://api.spoonacular.com/recipes/findByIngredients?ingredients=" +
                ingredients + "&number=10&apiKey=" + apiKey;

        progressBar.setVisibility(View.VISIBLE);
        recipeList.clear();
        requestQueue = Volley.newRequestQueue(this);

        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, url, null,
                response -> {
                    try {
                        if (response.length() == 0) {
                            Toast.makeText(this, "No recipes found!", Toast.LENGTH_SHORT).show();
                        } else {
                            for (int i = 0; i < response.length(); i++) {
                                JSONObject recipeObject = response.getJSONObject(i);
                                String title = recipeObject.getString("title");
                                String image = recipeObject.getString("image");
                                int id = recipeObject.getInt("id");

                                if (dietFilter == null || dietFilter.isEmpty()) {
                                    recipeList.add(new Recipe(title, image, id));
                                } else if (dietFilter.equals("vegetarian")) {
                                    if (!title.toLowerCase().contains("chicken") &&
                                            !title.toLowerCase().contains("egg") &&
                                            !title.toLowerCase().contains("meat") &&
                                            !title.toLowerCase().contains("fish") &&
                                            !title.toLowerCase().contains("mutton") &&
                                            !title.toLowerCase().contains("prawn")) {
                                        recipeList.add(new Recipe(title, image, id));
                                    }
                                } else if (dietFilter.equals("non-vegetarian")) {
                                    if (title.toLowerCase().contains("chicken") ||
                                            title.toLowerCase().contains("egg") ||
                                            title.toLowerCase().contains("meat") ||
                                            title.toLowerCase().contains("fish") ||
                                            title.toLowerCase().contains("mutton") ||
                                            title.toLowerCase().contains("prawn")) {
                                        recipeList.add(new Recipe(title, image, id));
                                    }
                                }
                            }
                            adapter.notifyDataSetChanged();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Parsing error", Toast.LENGTH_SHORT).show();
                    }
                    progressBar.setVisibility(View.GONE);
                },
                error -> {
                    error.printStackTrace();
                    Toast.makeText(this, "Failed to fetch recipes", Toast.LENGTH_SHORT).show();
                    progressBar.setVisibility(View.GONE);
                });

        requestQueue.add(request);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_filter, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_filter) {
            showFilterDialog();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void showFilterDialog() {
        String[] options = {"All", "Vegetarian", "Non-Vegetarian"};
        new AlertDialog.Builder(this)
                .setTitle("Filter Recipes")
                .setItems(options, (dialog, which) -> {
                    switch (which) {
                        case 0:
                            dietFilter = "";
                            break;
                        case 1:
                            dietFilter = "vegetarian";
                            break;
                        case 2:
                            dietFilter = "non-vegetarian";
                            break;
                    }
                    fetchRecipes(ingredients != null ? ingredients : "rice,tomato,onion", dietFilter);
                })
                .show();
    }
}