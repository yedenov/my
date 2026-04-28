package com.example.my;

import android.content.*;
import android.view.*;
import android.widget.*;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.ViewHolder> {

    ArrayList<Movie> movies;
    Context context;

    public MovieAdapter(ArrayList<Movie> movies, Context context) {
        this.movies = movies;
        this.context = context;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_movie, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Movie m = movies.get(position);

        holder.title.setText(m.getTitle());
        holder.hall.setText(m.getHall());
        holder.image.setImageResource(m.getImage());

        holder.itemView.setOnClickListener(v -> {
            Intent i = new Intent(context, SeatActivity.class);
            i.putExtra("title", m.getTitle());
            i.putExtra("image", m.getImage());
            i.putExtra("desc", m.getDescription());
            i.putExtra("rating", m.getRating());
            context.startActivity(i);
        });
    }

    @Override
    public int getItemCount() { return movies.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, hall;
        ImageView image;

        public ViewHolder(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.title);
            hall = itemView.findViewById(R.id.hall);
            image = itemView.findViewById(R.id.image);
        }
    }
}