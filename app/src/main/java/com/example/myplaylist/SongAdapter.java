package com.example.myplaylist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class SongAdapter extends ArrayAdapter<Song> {

    public SongAdapter(Context context, ArrayList<Song> songs) {
        super(context, 0, songs);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.row_song, parent, false);
        }

        Song song = getItem(position);

        TextView tvRowTitle = convertView.findViewById(R.id.tvRowTitle);
        TextView tvRowArtist = convertView.findViewById(R.id.tvRowArtist);
        TextView tvRowDuration = convertView.findViewById(R.id.tvRowDuration);

        tvRowTitle.setText(song.getTitle());
        tvRowArtist.setText(song.getArtist());
        tvRowDuration.setText(song.getDurationText());

        return convertView;
    }
}
