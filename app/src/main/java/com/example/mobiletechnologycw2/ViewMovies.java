package com.example.mobiletechnologycw2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.content.Intent;

import com.example.mobiletechnologycw2.data.AppDatabase;
import com.example.mobiletechnologycw2.data.Movie;

import java.util.List;

public class ViewMovies extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_movies);

        TextView tv = findViewById(R.id.textViewAllMovies);
        Button buttonMenu = findViewById(R.id.buttonMenu);

        buttonMenu.setOnClickListener(v -> {
            Intent intent = new Intent(ViewMovies.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        AppDatabase db = AppDatabase.getInstance(this);
        List<Movie> movies = db.movieDao().getAllMovies();

        StringBuilder sb = new StringBuilder();
        for (Movie m : movies) {
            sb.append(m.getTitle())
                    .append(" (").append(m.getYear()).append(")\n")
                    .append("Actors: ").append(m.getActors()).append("\n\n");
        }

        tv.setText(sb.toString());
    }
}
