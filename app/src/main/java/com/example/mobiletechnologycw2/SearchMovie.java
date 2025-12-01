package com.example.mobiletechnologycw2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.android.volley.Response;
import com.android.volley.VolleyError;

import org.json.JSONException;
import org.json.JSONObject;

import com.example.mobiletechnologycw2.data.AppDatabase;
import com.example.mobiletechnologycw2.data.Movie;

public class SearchMovie extends AppCompatActivity {

    EditText editTextMovieTitle;
    Button buttonSearch, buttonMenu;
    TextView titleView, yearView, ratedView, releasedView, runtimeView,
            genreView, directorView, writerView, actorsView, plotView;

    private static final String API_KEY = "cb71efeb";

    private SpannableString format(String label, String value) {
        SpannableString ss = new SpannableString(label + value);
        ss.setSpan(new ForegroundColorSpan(0xFF778873), 0, label.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        ss.setSpan(new ForegroundColorSpan(0xFF020202), label.length(), ss.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        return ss;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_movie);

        editTextMovieTitle = findViewById(R.id.editTextMovieTitle);
        buttonSearch = findViewById(R.id.buttonSearch);
        buttonMenu = findViewById(R.id.buttonMenu);

        titleView = findViewById(R.id.titleView);
        yearView = findViewById(R.id.yearView);
        ratedView = findViewById(R.id.ratedView);
        releasedView = findViewById(R.id.releasedView);
        runtimeView = findViewById(R.id.runtimeView);
        genreView = findViewById(R.id.genreView);
        directorView = findViewById(R.id.directorView);
        writerView = findViewById(R.id.writerView);
        actorsView = findViewById(R.id.actorsView);
        plotView = findViewById(R.id.plotView);

        // Initially hide all movie detail TextViews
        titleView.setVisibility(View.GONE);
        yearView.setVisibility(View.GONE);
        ratedView.setVisibility(View.GONE);
        releasedView.setVisibility(View.GONE);
        runtimeView.setVisibility(View.GONE);
        genreView.setVisibility(View.GONE);
        directorView.setVisibility(View.GONE);
        writerView.setVisibility(View.GONE);
        actorsView.setVisibility(View.GONE);
        plotView.setVisibility(View.GONE);

        buttonMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate back to MainActivity
                Intent intent = new Intent(SearchMovie.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });

        buttonSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = editTextMovieTitle.getText().toString().trim();
                if (title.isEmpty()) {
                    Toast.makeText(SearchMovie.this, "Please enter a movie title", Toast.LENGTH_SHORT).show();
                    return;
                }

                String url = "https://www.omdbapi.com/?apikey=" + API_KEY + "&t=" + title;
                RequestQueue queue = Volley.newRequestQueue(SearchMovie.this);

                JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, url, null,
                        new Response.Listener<JSONObject>() {
                            @Override
                            public void onResponse(JSONObject response) {
                                try {
                                    if (response.getString("Response").equals("False")) {
                                        Toast.makeText(SearchMovie.this, "Movie not found!", Toast.LENGTH_SHORT).show();
                                        return;
                                    }

                                    String movieTitle = response.getString("Title");
                                    String year = response.getString("Year");
                                    String rated = response.getString("Rated");
                                    String released = response.getString("Released");
                                    String runtime = response.getString("Runtime");
                                    String genre = response.getString("Genre");
                                    String director = response.getString("Director");
                                    String writer = response.getString("Writer");
                                    String actors = response.getString("Actors");
                                    String plot = response.getString("Plot");

                                    titleView.setText(format("", movieTitle));
                                    yearView.setText(format("", year));
                                    ratedView.setText(format("Rated: ", rated));
                                    releasedView.setText(format("Released: ", released));
                                    runtimeView.setText(format("Runtime: ", runtime));
                                    genreView.setText(format("Genre: ", genre));
                                    directorView.setText(format("Director: ", director));
                                    writerView.setText(format("Writer: ", writer));
                                    actorsView.setText(format("Actors: ", actors));
                                    plotView.setText(format("Plot: ", plot));

                                    // Show all TextViews
                                    titleView.setVisibility(View.VISIBLE);
                                    yearView.setVisibility(View.VISIBLE);
                                    ratedView.setVisibility(View.VISIBLE);
                                    releasedView.setVisibility(View.VISIBLE);
                                    runtimeView.setVisibility(View.VISIBLE);
                                    genreView.setVisibility(View.VISIBLE);
                                    directorView.setVisibility(View.VISIBLE);
                                    writerView.setVisibility(View.VISIBLE);
                                    actorsView.setVisibility(View.VISIBLE);
                                    plotView.setVisibility(View.VISIBLE);

                                    // Save movie automatically
                                    Movie movie = new Movie(movieTitle, year, rated, released, runtime, genre, director, writer, actors, plot);
                                    AppDatabase db = AppDatabase.getInstance(SearchMovie.this);
                                    db.movieDao().insert(movie);

                                } catch (JSONException e) {
                                    Toast.makeText(SearchMovie.this, "Error parsing data", Toast.LENGTH_SHORT).show();
                                }
                            }
                        },
                        new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {
                                Toast.makeText(SearchMovie.this, "Network error or invalid request", Toast.LENGTH_SHORT).show();
                            }
                        });

                queue.add(jsonObjectRequest);
            }
        });
    }
}
