package com.example.mobiletechnologycw2;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import com.example.mobiletechnologycw2.data.AppDatabase;
import com.example.mobiletechnologycw2.data.Movie;
import com.example.mobiletechnologycw2.data.MovieDao;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private AppDatabase db;
    private MovieDao movieDao;

    private Button btnSearchMovie;
    private Button btnSearchActor;
    private Button btnAdvanced;
    private Button btnViewAll;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize buttons
        btnSearchMovie = findViewById(R.id.buttonSearchMovie);
        btnSearchActor = findViewById(R.id.buttonSearchActor);
        btnAdvanced = findViewById(R.id.buttonAdvancedSearch);
        btnViewAll = findViewById(R.id.buttonViewAll);

        // Set button click listeners using anonymous inner classes
        btnSearchMovie.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, SearchMovie.class));
            }
        });

        btnSearchActor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, SearchActor.class));
            }
        });

        btnAdvanced.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, AdvancedSearch.class));
            }
        });

        btnViewAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(MainActivity.this, ViewMovies.class));
            }
        });

        // Initialize database
        db = AppDatabase.getInstance(this);
        movieDao = db.movieDao();

        // Insert initial movies if database is empty
        if (movieDao.getAllMovies().isEmpty()) {
            movieDao.insert(new Movie(
                    "The Lord of the Rings: The Return of the King",
                    "2003",
                    "PG-13",
                    "17 Dec 2003",
                    "201 min",
                    "Action, Adventure, Drama",
                    "Peter Jackson",
                    "J.R.R. Tolkien, Fran Walsh, Philippa Boyens",
                    "Elijah Wood, Viggo Mortensen, Ian McKellen",
                    "Gandalf and Aragorn lead the World of Men against Sauron's army..."
            ));

            movieDao.insert(new Movie(
                    "Inception",
                    "2010",
                    "PG-13",
                    "16 Jul 2010",
                    "148 min",
                    "Action, Adventure, Sci-Fi",
                    "Christopher Nolan",
                    "Christopher Nolan",
                    "Leonardo DiCaprio, Joseph Gordon-Levitt, Elliot Page",
                    "A thief who steals corporate secrets through the use of dream-sharing technology..."
            ));

            Log.d("DB", "Inserted initial movies");
        }

        // Log all movies
        List<Movie> movies = movieDao.getAllMovies();
        for (Movie movie : movies) {
            Log.d("DB", "Movie: " + movie.getTitle() + " (" + movie.getYear() + ")");
        }
    }
}
