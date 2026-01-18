package com.example.mealorderapp;

import android.content.Context;
import android.view.*;
import android.widget.*;
import java.util.ArrayList;

public class OrderAdapter extends ArrayAdapter<Meal> {
    private Context context;
    private ArrayList<Meal> orders;
    private Runnable onUpdateTotal;

    public OrderAdapter(Context context, ArrayList<Meal> orders, Runnable onUpdateTotal) {
        super(context, 0, orders);
        this.context = context;
        this.orders = orders;
        this.onUpdateTotal = onUpdateTotal;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_order, parent, false);
        }

        Meal meal = getItem(position);

        ImageView img = convertView.findViewById(R.id.itemImage);
        TextView name = convertView.findViewById(R.id.itemName);
        TextView details = convertView.findViewById(R.id.itemDetails);
        Button btnDelete = convertView.findViewById(R.id.btnDelete);

        img.setImageResource(meal.getImageResource());
        name.setText(meal.getName());

        String info = "Price/meal: " + meal.getPrice() + "\n" +
                "Adds On: " + (meal.isHasSoup() ? "with Soup" : "no Soup") + "\n" +
                "Salt: " + meal.getSaltiness() + "% | Spice: " + meal.getSpiciness() + "%\n" +
                "No. of Order(s): " + meal.getQuantity();
        details.setText(info);

        btnDelete.setOnClickListener(v -> {
            orders.remove(position);
            notifyDataSetChanged();
            onUpdateTotal.run(); // Update the total in SummaryActivity
        });

        return convertView;
    }
}