package com.example.my;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class PaymentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_payment);

        RadioGroup rg = findViewById(R.id.radioGroup);
        Button btn = findViewById(R.id.payBtn);

        btn.setOnClickListener(v -> {
            int id = rg.getCheckedRadioButtonId();

            if(id == R.id.cash){
                Toast.makeText(this,"Оплата наличкой",Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,"Оплата картой",Toast.LENGTH_SHORT).show();
            }
        });
        String session = getIntent().getStringExtra("session");

        Toast.makeText(this,
                "Сеанс: " + session,
                Toast.LENGTH_LONG).show();
    }
}