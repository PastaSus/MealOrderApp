package com.example.mealorderapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ImageView mealImage;
    private TextView tvName, tvDescription, tvPrice, tvQuantity;
    private SeekBar sbSalt, sbSpice;
    private TextView tvSaltValue, tvSpiceValue;
    private ToggleButton btnSoup;
    private Button btnMealA, btnMealB, btnMealC, btnAddCart, btnViewOrder;

    private ArrayList<Meal> cart = new ArrayList<>();
    private Meal[] menu = new Meal[3];
    private Meal selectedMeal;
    private int currentQty = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initMenu();
        initViews();
        setupListeners();

        // Default selection
        selectMeal(0);
    }

    private void initMenu() {
        menu[0] = new Meal("Pork Chop Meal", "with Potato side dish", 125.20, R.drawable.pork_chop);
        // CHANGE THIS: Ensure it says "with Ceasar Salad" (or matching your table)
        // and that R.drawable.chicken_meal exactly matches your filename in res/drawable chicken_meal.jpg
        menu[1] = new Meal("Chicken Meal", "with Caesar Salad", 120.50, R.drawable.chicken_meal);
        menu[2] = new Meal("Fish Fillet Meal", "with Grilled Mango", 122.20, R.drawable.fish_fillet);
    }

    private void initViews() {
        mealImage = findViewById(R.id.mealImage);
        tvName = findViewById(R.id.tvName);
        tvDescription = findViewById(R.id.tvDescription);
        tvPrice = findViewById(R.id.tvPrice);
        tvQuantity = findViewById(R.id.tvQuantity);
        sbSalt = findViewById(R.id.sbSalt);
        sbSpice = findViewById(R.id.sbSpice);
        tvSaltValue = findViewById(R.id.tvSaltValue);
        tvSpiceValue = findViewById(R.id.tvSpiceValue);
        btnSoup = findViewById(R.id.btnSoup);
        btnMealA = findViewById(R.id.btnMealA);
        btnMealB = findViewById(R.id.btnMealB);
        btnMealC = findViewById(R.id.btnMealC);
        btnAddCart = findViewById(R.id.btnAddCart);
        btnViewOrder = findViewById(R.id.btnViewOrder);
    }

    private void selectMeal(int index) {
        selectedMeal = menu[index];
        tvName.setText(selectedMeal.getName());
        tvDescription.setText(selectedMeal.getDescription());
        tvPrice.setText("Php " + selectedMeal.getPrice());
        mealImage.setImageResource(selectedMeal.getImageResource());
        resetForm();
    }

    private void resetForm() {
        currentQty = 0;
        tvQuantity.setText("0");
        sbSalt.setProgress(0);
        sbSpice.setProgress(0);
        btnSoup.setChecked(false);
    }

    private void setupListeners() {
        btnMealA.setOnClickListener(v -> selectMeal(0));
        btnMealB.setOnClickListener(v -> selectMeal(1));
        btnMealC.setOnClickListener(v -> selectMeal(2));

        // SeekBar Logic
        sbSalt.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvSaltValue.setText(progress + "%");
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        sbSpice.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                // This updates the text view while the user interacts with the slider
                tvSpiceValue.setText(progress + "%");
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // Quantity Logic
        findViewById(R.id.btnPlus).setOnClickListener(v -> {
            currentQty++;
            tvQuantity.setText(String.valueOf(currentQty));
        });

        findViewById(R.id.btnMinus).setOnClickListener(v -> {
            if (currentQty > 0) {
                currentQty--;
                tvQuantity.setText(String.valueOf(currentQty));
            }
        });

        btnAddCart.setOnClickListener(v -> {
            if (currentQty <= 0) {
                showDialog("Order Error", "Please add at least one quantity per order...");
            } else {
                // Create a copy of the meal with current options
                Meal order = new Meal(selectedMeal.getName(), selectedMeal.getDescription(), selectedMeal.getPrice(), selectedMeal.getImageResource());
                order.setQuantity(currentQty);
                order.setSaltiness(sbSalt.getProgress());
                order.setSpiciness(sbSpice.getProgress());
                order.setHasSoup(btnSoup.isChecked());

                cart.add(order);
                showDialog("Add Order", "Successfully added new order...");
                resetForm();
            }
        });

        btnViewOrder.setOnClickListener(v -> {
            if (cart.isEmpty()) {
                showDialog("Order Error", "No orders in cart.");
            } else {
                Intent intent = new Intent(MainActivity.this, SummaryActivity.class);
                intent.putExtra("CART_LIST", cart);
                startActivity(intent);
            }
        });
    }

    private void showDialog(String title, String message) {
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show();
    }
}