package com.example.mealorderapp;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class SummaryActivity extends AppCompatActivity {

    private ListView listView;
    private TextView tvTotalAmount;
    private ArrayList<Meal> cartList;
    private OrderAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        listView = findViewById(R.id.listViewOrder);
        tvTotalAmount = findViewById(R.id.tvTotalAmount);

        // Retrieve data from Intent
        cartList = (ArrayList<Meal>) getIntent().getSerializableExtra("CART_LIST");

        adapter = new OrderAdapter(this, cartList, this::calculateTotal);
        listView.setAdapter(adapter);

        calculateTotal();
    }

    public void calculateTotal() {
        double total = 0;
        for (Meal m : cartList) {
            total += (m.getPrice() * m.getQuantity());
        }
        tvTotalAmount.setText(String.format("Total Amount: Php %.2f", total));
    }
}