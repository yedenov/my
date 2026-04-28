package com.example.my;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;
import java.util.ArrayList;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
public class SeatActivity extends AppCompatActivity {
    Spinner spinner;
    RecyclerView recycler;
    Button buyBtn;
    ArrayList<Boolean> seats;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_seat);

        ImageView img = findViewById(R.id.movieImage);
        TextView title = findViewById(R.id.movieTitle);
        TextView desc = findViewById(R.id.movieDesc);
        TextView rating = findViewById(R.id.movieRating);

        Intent i = getIntent();
        title.setText(i.getStringExtra("title"));
        desc.setText(i.getStringExtra("desc"));
        rating.setText("IMDb: " + i.getDoubleExtra("rating",0));
        img.setImageResource(i.getIntExtra("image",0));

        recycler = findViewById(R.id.recyclerSeats);
        buyBtn = findViewById(R.id.buyBtn);

        seats = new ArrayList<>();
        for(int j=0;j<30;j++) seats.add(false);

        SeatAdapter adapter = new SeatAdapter(seats);

        recycler.setLayoutManager(new GridLayoutManager(this,5));
        recycler.setAdapter(adapter);

        buyBtn.setOnClickListener(v -> {
            Cart.selectedSeats = adapter.getSelectedCount();

            String session = spinner.getSelectedItem().toString();

            Intent intent = new Intent(this, PaymentActivity.class);
            intent.putExtra("session", session);

            startActivity(intent);
        });
        spinner = findViewById(R.id.sessionSpinner);

        String[] sessions = {
                "22:00",
                "23:00",
                "00:00",
                "01:00"
        };

        ArrayAdapter<String> adapterSpinner = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                sessions
        );

        adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapterSpinner);
    }
}