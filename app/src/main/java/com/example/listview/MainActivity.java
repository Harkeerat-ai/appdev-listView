package com.example.listview;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private final List<Fruit> fruitList = new ArrayList<>();
    private FruitAdapter adapter;
    private int cartCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        final ListView listView = findViewById(R.id.listView);
        final TextView tvTitle = findViewById(R.id.tvTitle);

        // ---------- 1. Data: a list of Fruit objects ----------
        fruitList.add(new Fruit("Apple", "Pome", 180, true));
        fruitList.add(new Fruit("Banana", "Tropical", 50, true));
        fruitList.add(new Fruit("Mango", "Tropical", 120, false));
        fruitList.add(new Fruit("Orange", "Citrus", 80, true));
        fruitList.add(new Fruit("Grapes", "Berry", 90, true));
        fruitList.add(new Fruit("Pineapple", "Tropical", 60, false));
        fruitList.add(new Fruit("Watermelon", "Melon", 40, true));
        fruitList.add(new Fruit("Strawberry", "Berry", 250, true));

        // ---------- 2. Custom adapter, connected to the ListView ----------
        adapter = new FruitAdapter(this, fruitList);
        listView.setAdapter(adapter);

        // ---------- 3. Tap a row: Snackbar with an "ADD TO CART" action ----------
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                final Fruit fruit = adapter.getItem(position);

                if (!fruit.isInStock()) {
                    Snackbar.make(listView, fruit.getName() + " is out of stock", Snackbar.LENGTH_SHORT).show();
                    return;
                }

                Snackbar.make(listView, fruit.getName() + " costs ₹" + fruit.getPrice() + "/kg",
                                Snackbar.LENGTH_LONG)
                        .setAction("ADD TO CART", new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                cartCount++;
                                tvTitle.setText("Fruit Shop  (Cart: " + cartCount + ")");
                            }
                        })
                        .show();
            }
        });

        // ---------- 4. Long-press a row: delete it, Snackbar with "UNDO" action ----------
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, final int position, long id) {
                final Fruit removed = fruitList.remove(position);
                adapter.notifyDataSetChanged();

                Snackbar.make(listView, removed.getName() + " removed", Snackbar.LENGTH_LONG)
                        .setAction("UNDO", new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                int insertAt = Math.min(position, fruitList.size());
                                fruitList.add(insertAt, removed);
                                adapter.notifyDataSetChanged();
                            }
                        })
                        .show();

                return true;
            }
        });
    }
}
