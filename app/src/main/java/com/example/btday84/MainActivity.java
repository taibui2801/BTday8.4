package com.example.btday84;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.btday84.models.Movie;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity implements MovieAdapter.OnMovieClickListener {

    private FirebaseAuth mAuth;
    private DatabaseReference db;
    private RecyclerView rvMovies;
    private MovieAdapter adapter;
    private List<Movie> movieList;
    private boolean isResetting = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseDatabase.getInstance().getReference();

        FirebaseUser currentUser = mAuth.getCurrentUser();
        if (currentUser == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        ImageButton btnProfile = findViewById(R.id.btnProfile);
        ImageButton btnLogout = findViewById(R.id.btnLogout);
        rvMovies = findViewById(R.id.rvMovies);

        btnProfile.setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
        btnLogout.setOnClickListener(v -> {
            mAuth.signOut();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });

        movieList = new ArrayList<>();
        adapter = new MovieAdapter(movieList, this);
        rvMovies.setLayoutManager(new LinearLayoutManager(this));
        rvMovies.setAdapter(adapter);

        checkAndResetDataIfNeeded();
        fetchMovies();
    }

    private void checkAndResetDataIfNeeded() {
        db.child("movies").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                boolean hasAuthor = true;
                for (DataSnapshot data : snapshot.getChildren()) {
                    if (!data.hasChild("author")) {
                        hasAuthor = false;
                        break;
                    }
                }
                if (!snapshot.exists() || !hasAuthor) {
                    resetAndAddSampleMovies();
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }

    private void fetchMovies() {
        db.child("movies").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (isResetting) return;
                movieList.clear();
                for (DataSnapshot data : snapshot.getChildren()) {
                    Movie movie = data.getValue(Movie.class);
                    if (movie != null) {
                        movie.setId(data.getKey());
                        movieList.add(movie);
                    }
                }
                adapter.notifyDataSetChanged();
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }

    private void resetAndAddSampleMovies() {
        isResetting = true;
        db.child("movies").removeValue().addOnCompleteListener(task -> {
            List<Movie> samples = new ArrayList<>();
            samples.add(new Movie("", "One Piece", "Hành trình tìm kho báu của Luffy và đồng đội.", "phim1", "Anime", 1000, "Eiichiro Oda", Arrays.asList("08:00", "14:00", "20:00")));
            samples.add(new Movie("", "Naruto", "Cậu bé Naruto muốn trở thành Hokage.", "phim2", "Anime", 720, "Masashi Kishimoto", Arrays.asList("09:00", "15:00", "21:00")));
            samples.add(new Movie("", "Spider-Man", "Người nhện xa nhà.", "phim3", "Action", 120, "Stan Lee", Arrays.asList("10:00", "16:00", "22:00")));
            samples.add(new Movie("", "The Batman", "Thám tử bóng đêm.", "phim4", "Crime", 175, "Matt Reeves", Arrays.asList("11:00", "17:00", "23:00")));
            samples.add(new Movie("", "Avatar", "Siêu phẩm khoa học viễn tưởng.", "phim5", "Sci-Fi", 162, "James Cameron", Arrays.asList("12:00", "18:00")));

            for (Movie m : samples) {
                db.child("movies").push().setValue(m);
            }
            isResetting = false;
        });
    }

    @Override
    public void onBookClick(Movie movie) {
        Intent intent = new Intent(this, MovieDetailActivity.class);
        intent.putExtra("movie", movie);
        startActivity(intent);
    }
}