package com.example.mobiletechnologycw2.data;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "movies")
public class Movie {

    @PrimaryKey(autoGenerate = true)
    private int id;

    @ColumnInfo(name = "title")
    private String title;

    @ColumnInfo(name = "year")
    private String year;

    @ColumnInfo(name = "rated")
    private String rated;

    @ColumnInfo(name = "released")
    private String released;

    @ColumnInfo(name = "runtime")
    private String runtime;

    @ColumnInfo(name = "genre")
    private String genre;

    @ColumnInfo(name = "director")
    private String director;

    @ColumnInfo(name = "writer")
    private String writer;

    @ColumnInfo(name = "actors")
    private String actors;

    @ColumnInfo(name = "plot")
    private String plot;

    // Constructor
    public Movie(String title, String year, String rated, String released, String runtime,
                 String genre, String director, String writer, String actors, String plot){
        this.title = title;
        this.year = year;
        this.rated = rated;
        this.released = released;
        this.runtime = runtime;
        this.genre = genre;
        this.director = director;
        this.writer = writer;
        this.actors = actors;
        this.plot = plot;
    }

    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getYear() { return year; }
    public String getRated() { return rated; }
    public String getReleased() { return released; }
    public String getRuntime() { return runtime; }
    public String getGenre() { return genre; }
    public String getDirector() { return director; }
    public String getWriter() { return writer; }
    public String getActors() { return actors; }
    public String getPlot() { return plot; }

    // Optional: setters if you need them
    public void setId(int id) { this.id = id; }
}
