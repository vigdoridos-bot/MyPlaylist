package com.example.myplaylist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ArrayList<Song> songs = new ArrayList<>();
    ListView lvSongs;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });


        Song test = new Song("Imagine", "John Lennon", "Pop", 195);
        Toast.makeText(this, test.getTitle() + " " + test.getDurationText(), Toast.LENGTH_LONG).show();

        lvSongs = findViewById(R.id.lvSongs);
        loadSongs();

        TextView tvSummary = findViewById(R.id.tvSummary);

        int totalSeconds = 0;
        for (int i = 0; i < songs.size(); i++) {
            totalSeconds += songs.get(i).getSeconds();
        }

        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        tvSummary.setText("יש " + songs.size() + " שירים והזמן הכולל הוא " + minutes + " דקות ו-" + seconds + " שניות");


        SongAdapter adapter = new SongAdapter(this, songs);
        lvSongs.setAdapter(adapter);

        lvSongs.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Song song = songs.get(position);
                Intent intent = new Intent(MainActivity.this, SongActivity.class);
                intent.putExtra("title", song.getTitle());
                intent.putExtra("artist", song.getArtist());
                intent.putExtra("genre", song.getGenre());
                intent.putExtra("duration", song.getDurationText());
                startActivity(intent);
            }
        });
    }
    void loadSongs() {
        songs.add(new Song("Bohemian Rhapsody", "Queen", "Rock", 355));
        songs.add(new Song("Imagine", "John Lennon", "Pop", 183));
        songs.add(new Song("Billie Jean", "Michael Jackson", "Pop", 294));
        songs.add(new Song("Hotel California", "Eagles", "Rock", 390));
        songs.add(new Song("Shape of You", "Ed Sheeran", "Pop", 233));
        songs.add(new Song("Blinding Lights", "The Weeknd", "Pop", 200));
        songs.add(new Song("Smells Like Teen Spirit", "Nirvana", "Rock", 301));
        songs.add(new Song("Rolling in the Deep", "Adele", "Pop", 228));
        songs.add(new Song("Sweet Child O' Mine", "Guns N' Roses", "Rock", 356));
        songs.add(new Song("Uptown Funk", "Bruno Mars", "Pop", 270));
        songs.add(new Song("Wonderwall", "Oasis", "Rock", 258));
        songs.add(new Song("Levitating", "Dua Lipa", "Pop", 203));
        songs.add(new Song("שיר אהבה בדואי", "דויד ברוזה", "Israeli", 268));
        songs.add(new Song("עטור מצחך", "אריק איינשטיין", "Israeli", 242));
        songs.add(new Song("הללויה", "גלי עטרי וחלב ודבש", "Pop", 208));
        songs.add(new Song("יסמין", "הפיל הכחול", "Rock", 215));
        songs.add(new Song("דבש", "ארי גורלי ורעות יהודאי", "Pop", 220));
        songs.add(new Song("Stairway to Heaven", "Led Zeppelin", "Rock", 482));
        songs.add(new Song("Blinding Lights", "The Weeknd", "Pop", 200));
    }
}