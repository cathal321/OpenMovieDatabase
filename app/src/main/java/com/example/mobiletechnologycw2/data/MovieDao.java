package com.example.mobiletechnologycw2.data;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface MovieDao {
    


    @Insert
    void insert(Movie movie);

    @Query("SELECT * FROM movies")
    List<Movie> getAllMovies();

    @Query("SELECT * FROM movies WHERE actors LIKE '%' || :actorName || '%' COLLATE NOCASE")
    List<Movie> searchByActor(String actorName);

    @Query("DELETE FROM movies")
    void deleteAll();
}

