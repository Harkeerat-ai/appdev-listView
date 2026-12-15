package com.example.listview;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    // Keys used to store (and later read) each field of a row in its HashMap
    private static final String KEY_NAME = "name";
    private static final String KEY_CATEGORY = "category";
    private static final String KEY_PRICE = "price";
    private static final String KEY_STOCK = "inStock";

    // Colours used for the round letter avatars
    private static final int[] AVATAR_COLORS = {
            Color.parseColor("#E53935"),
            Color.parseColor("#FB8C00"),
            Color.parseColor("#43A047"),
            Color.parseColor("#1E88E5"),
            Color.parseColor("#8E24AA")
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.listView);

        // ---------- 1. Raw data ----------
        String[] names = {"Apple", "Banana", "Mango", "Orange",
                "Grapes", "Pineapple", "Watermelon", "Strawberry"};
        String[] categories = {"Pome", "Tropical", "Tropical", "Citrus",
                "Berry", "Tropical", "Melon", "Berry"};
        int[] prices = {180, 50, 120, 80, 90, 60, 40, 250};
        boolean[] inStock = {true, true, false, true, true, false, true, true};

        // ---------- 2. Put the data in the shape SimpleAdapter wants: List<Map> ----------
        final List<Map<String, Object>> fruitList = new ArrayList<>();
        for (int i = 0; i < names.length; i++) {
            Map<String, Object> row = new HashMap<>();
            row.put(KEY_NAME, names[i]);
            row.put(KEY_CATEGORY, categories[i]);
            row.put(KEY_PRICE, prices[i]);
            row.put(KEY_STOCK, inStock[i]);
            fruitList.add(row);
        }

        // ---------- 3. Mapping: which key goes into which view ----------
        String[] from = {KEY_NAME, KEY_NAME, KEY_CATEGORY, KEY_PRICE, KEY_STOCK};
        int[] to = {R.id.tvAvatar, R.id.tvName, R.id.tvCategory, R.id.tvPrice, R.id.tvStock};

        // ---------- 4. Create the adapter ----------
        SimpleAdapter adapter = new SimpleAdapter(this, fruitList, R.layout.list_item, from, to);

        // ---------- 5. ViewBinder: custom binding for some views ----------
        adapter.setViewBinder(new SimpleAdapter.ViewBinder() {
            @Override
            public boolean setViewValue(View view, Object data, String textRepresentation) {
                int id = view.getId();

                if (id == R.id.tvAvatar) {
                    String name = (String) data;
                    TextView avatar = (TextView) view;
                    avatar.setText(name.substring(0, 1));
                    int color = AVATAR_COLORS[Math.abs(name.hashCode() % AVATAR_COLORS.length)];
                    avatar.getBackground().mutate().setTint(color);
                    return true;
                }

                if (id == R.id.tvPrice) {
                    ((TextView) view).setText("₹" + data + "/kg");
                    return true;
                }

                if (id == R.id.tvStock) {
                    boolean available = (Boolean) data;
                    TextView stock = (TextView) view;
                    if (available) {
                        stock.setText("In stock");
                        stock.setTextColor(Color.parseColor("#2E7D32"));
                    } else {
                        stock.setText("Out of stock");
                        stock.setTextColor(Color.parseColor("#C62828"));
                    }
                    return true;
                }

                return false;
            }
        });

        // ---------- 6. Connect the adapter to the ListView ----------
        listView.setAdapter(adapter);

        // ---------- 7. Handle taps on a row ----------
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Map<String, Object> clicked = fruitList.get(position);
                String message = clicked.get(KEY_NAME) + " costs ₹" + clicked.get(KEY_PRICE) + "/kg";
                Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
