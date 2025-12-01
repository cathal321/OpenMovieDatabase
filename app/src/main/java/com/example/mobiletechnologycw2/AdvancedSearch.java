package com.example.mobiletechnologycw2;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.squareup.picasso.Picasso;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class AdvancedSearch extends AppCompatActivity {

    private EditText editTextSearchTitle;
    private Button buttonSearchTitle, buttonMenu;
    private ListView listViewTitles;
    private ImageView imageViewPoster;

    private ArrayList<String> titles = new ArrayList<>();
    private ArrayList<String> imdbIds = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    private static final String API_KEY = "cb71efeb";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_advanced_search);

        editTextSearchTitle = findViewById(R.id.editTextSearchTitle);
        buttonSearchTitle = findViewById(R.id.buttonSearchTitle);
        buttonMenu = findViewById(R.id.buttonMenu);
        listViewTitles = findViewById(R.id.listViewTitles);
        imageViewPoster = findViewById(R.id.imageViewPoster);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, titles);
        listViewTitles.setAdapter(adapter);

        buttonSearchTitle.setOnClickListener(v -> searchMovies());

        listViewTitles.setOnItemClickListener((parent, view, position, id) -> {
            String imdbID = imdbIds.get(position);
            loadPoster(imdbID);
        });

        // Menu button navigates to MainActivity
        buttonMenu.setOnClickListener(v -> {
            Intent intent = new Intent(AdvancedSearch.this, MainActivity.class);
            startActivity(intent);
        });
    }

    private void searchMovies() {
        String query = editTextSearchTitle.getText().toString().trim();

        if (query.isEmpty()) {
            Toast.makeText(this, "Please enter a movie title", Toast.LENGTH_SHORT).show();
            return;
        }

        String url = "https://www.omdbapi.com/?apikey=" + API_KEY + "&s=" + query;

        RequestQueue queue = Volley.newRequestQueue(this);

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                response -> {
                    try {
                        if (response.getString("Response").equals("False")) {
                            titles.clear();
                            imdbIds.clear();
                            adapter.notifyDataSetChanged();
                            Toast.makeText(this, "No results found", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        JSONArray searchArray = response.getJSONArray("Search");

                        titles.clear();
                        imdbIds.clear();

                        for (int i = 0; i < searchArray.length(); i++) {
                            JSONObject movie = searchArray.getJSONObject(i);
                            titles.add(movie.getString("Title"));
                            imdbIds.add(movie.getString("imdbID"));
                        }

                        adapter.notifyDataSetChanged();

                    } catch (Exception e) {
                        Toast.makeText(this, "JSON parsing error", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Network error", Toast.LENGTH_SHORT).show());

        queue.add(request);
    }

    private void loadPoster(String imdbID) {
        String url = "https://www.omdbapi.com/?apikey=" + API_KEY + "&i=" + imdbID;

        RequestQueue queue = Volley.newRequestQueue(this);

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                response -> {
                    try {
                        String posterUrl = response.optString("Poster", "N/A");
                        if (!posterUrl.equals("N/A")) {
                            Picasso.get().load(posterUrl).into(imageViewPoster);
                        } else {
                            imageViewPoster.setImageDrawable(null);
                            Toast.makeText(this, "Poster not available", Toast.LENGTH_SHORT).show();
                        }
                    } catch (Exception e) {
                        Toast.makeText(this, "Error loading poster", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Network error", Toast.LENGTH_SHORT).show());

        queue.add(request);
    }
}
