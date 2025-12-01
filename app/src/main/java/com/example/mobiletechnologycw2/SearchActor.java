package com.example.mobiletechnologycw2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.content.Intent;

import com.example.mobiletechnologycw2.data.AppDatabase;
import com.example.mobiletechnologycw2.data.Movie;
import com.example.mobiletechnologycw2.data.MovieDao;

import java.util.List;

public class SearchActor extends AppCompatActivity {

    private EditText editTextActorName;
    private Button buttonSearchActor, buttonMenu;
    private TextView textViewActorResults;

    private AppDatabase db;
    private MovieDao movieDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_actor);

        // Initialize views
        editTextActorName = findViewById(R.id.editTextActorName);
        buttonSearchActor = findViewById(R.id.buttonSearchMovie);
        buttonMenu = findViewById(R.id.buttonMenu);
        textViewActorResults = findViewById(R.id.textViewActorResults);

        // Get database instance
        db = AppDatabase.getInstance(this);
        movieDao = db.movieDao();

        // Initially hide results
        textViewActorResults.setText("");

        // Menu button navigates to MainActivity
        buttonMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SearchActor.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });

        // Search button click listener
        buttonSearchActor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String actorName = editTextActorName.getText().toString().trim();

                if (actorName.isEmpty()) {
                    textViewActorResults.setText("Please enter an actor name");
                    return;
                }

                // Case-insensitive search using Room DAO
                List<Movie> movies = movieDao.searchByActor(actorName.toLowerCase());

                if (movies.isEmpty()) {
                    textViewActorResults.setText("No movies found for \"" + actorName + "\"");
                } else {
                    StringBuilder results = new StringBuilder();
                    for (Movie movie : movies) {
                        results.append("Title: ").append(movie.getTitle()).append("\n")
                                .append("Year: ").append(movie.getYear()).append("\n")
                                .append("Rated: ").append(movie.getRated()).append("\n")
                                .append("Released: ").append(movie.getReleased()).append("\n")
                                .append("Runtime: ").append(movie.getRuntime()).append("\n")
                                .append("Genre: ").append(movie.getGenre()).append("\n")
                                .append("Director: ").append(movie.getDirector()).append("\n")
                                .append("Writer: ").append(movie.getWriter()).append("\n")
                                .append("Actors: ").append(movie.getActors()).append("\n")
                                .append("Plot: ").append(movie.getPlot()).append("\n\n");
                    }
                    textViewActorResults.setText(results.toString());
                }
            }
        });
    }
}
