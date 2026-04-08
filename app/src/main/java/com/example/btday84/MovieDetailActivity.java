package com.example.btday84;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.btday84.models.Movie;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

import java.util.Calendar;

public class MovieDetailActivity extends AppCompatActivity {

    private Movie movie;
    private String selectedTime = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_movie_detail);

        movie = (Movie) getIntent().getSerializableExtra("movie");
        if (movie == null) {
            finish();
            return;
        }

        ImageView ivPoster = findViewById(R.id.ivDetailPoster);
        TextView tvTitle = findViewById(R.id.tvDetailTitle);
        TextView tvGenre = findViewById(R.id.tvDetailGenre);
        TextView tvAuthor = findViewById(R.id.tvDetailAuthor);
        TextView tvDuration = findViewById(R.id.tvDetailDuration);
        TextView tvDesc = findViewById(R.id.tvDetailDesc);
        ChipGroup cgShowtimes = findViewById(R.id.cgShowtimes);
        Button btnBook = findViewById(R.id.btnDetailBook);

        tvTitle.setText(movie.getTitle());
        tvGenre.setText(movie.getGenre());
        tvAuthor.setText("Tác giả: " + movie.getAuthor());
        tvDuration.setText("Thời lượng: " + movie.getDuration() + " phút");
        tvDesc.setText(movie.getDescription());

        // Hiển thị danh sách giờ chiếu dưới dạng các nút Chip
        if (movie.getShowtimes() != null) {
            for (String time : movie.getShowtimes()) {
                Chip chip = new Chip(this);
                chip.setText(time);
                chip.setCheckable(true);
                chip.setClickable(true);
                cgShowtimes.addView(chip);
            }
        }

        cgShowtimes.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (!checkedIds.isEmpty()) {
                Chip chip = group.findViewById(checkedIds.get(0));
                selectedTime = chip.getText().toString();
            }
        });

        int resId = getResources().getIdentifier(movie.getImageUrl(), "drawable", getPackageName());
        if (resId != 0) {
            ivPoster.setImageResource(resId);
        }

        btnBook.setOnClickListener(v -> {
            if (selectedTime.isEmpty()) {
                Toast.makeText(this, "Vui lòng chọn giờ chiếu trước!", Toast.LENGTH_SHORT).show();
                return;
            }
            Toast.makeText(this, "Đặt vé thành công phim " + movie.getTitle() + " lúc " + selectedTime, Toast.LENGTH_LONG).show();
            scheduleNotification(selectedTime);
        });
    }

    private void scheduleNotification(String time) {
        // Tách giờ và phút từ chuỗi (ví dụ: "08:00")
        String[] parts = time.split(":");
        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, hour);
        calendar.set(Calendar.MINUTE, minute);
        calendar.set(Calendar.SECOND, 0);

        // Nếu giờ chiếu đã trôi qua trong ngày hôm nay, hãy đặt cho ngày mai
        if (calendar.getTimeInMillis() < System.currentTimeMillis()) {
            calendar.add(Calendar.DAY_OF_YEAR, 1);
        }

        Intent intent = new Intent(this, ReminderReceiver.class);
        intent.putExtra("movieTitle", movie.getTitle());
        
        PendingIntent pendingIntent = PendingIntent.getBroadcast(this, (int)System.currentTimeMillis(), intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);

        // Báo trước 10 phút
        long triggerTime = calendar.getTimeInMillis() - (10 * 60 * 1000);

        if (alarmManager != null) {
            alarmManager.setExact(AlarmManager.RTC_WAKEUP, triggerTime, pendingIntent);
        }
    }
}