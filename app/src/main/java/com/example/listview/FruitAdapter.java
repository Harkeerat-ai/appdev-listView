package com.example.listview;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

// Custom adapter: we decide ourselves how every row is built and filled
public class FruitAdapter extends BaseAdapter {

    // Colours for the round letter avatars
    private static final int[] AVATAR_COLORS = {
            Color.parseColor("#E53935"),
            Color.parseColor("#FB8C00"),
            Color.parseColor("#43A047"),
            Color.parseColor("#1E88E5"),
            Color.parseColor("#8E24AA")
    };

    private final List<Fruit> fruits;
    private final LayoutInflater inflater;

    public FruitAdapter(Context context, List<Fruit> fruits) {
        this.fruits = fruits;
        this.inflater = LayoutInflater.from(context);
    }

    // How many rows the ListView should show
    @Override
    public int getCount() {
        return fruits.size();
    }

    // The data object for a given row
    @Override
    public Fruit getItem(int position) {
        return fruits.get(position);
    }

    // A unique id for a given row (the position is enough here)
    @Override
    public long getItemId(int position) {
        return position;
    }

    // Builds (or reuses) the View for one row and fills it with data
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            // No old row to reuse: inflate a new one from list_item.xml
            convertView = inflater.inflate(R.layout.list_item, parent, false);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            // Reuse a row that scrolled off screen
            holder = (ViewHolder) convertView.getTag();
        }

        Fruit fruit = getItem(position);

        // Avatar: first letter + a colour picked from the name
        holder.tvAvatar.setText(fruit.getName().substring(0, 1));
        int color = AVATAR_COLORS[Math.abs(fruit.getName().hashCode() % AVATAR_COLORS.length)];
        holder.tvAvatar.getBackground().mutate().setTint(color);

        // Name and category
        holder.tvName.setText(fruit.getName());
        holder.tvCategory.setText(fruit.getCategory());

        // Price, formatted
        holder.tvPrice.setText("₹" + fruit.getPrice() + "/kg");

        // Stock status, text + colour
        if (fruit.isInStock()) {
            holder.tvStock.setText("In stock");
            holder.tvStock.setTextColor(Color.parseColor("#2E7D32"));
        } else {
            holder.tvStock.setText("Out of stock");
            holder.tvStock.setTextColor(Color.parseColor("#C62828"));
        }

        return convertView;
    }

    // Holds references to a row's views so findViewById runs only once per row
    static class ViewHolder {
        final TextView tvAvatar;
        final TextView tvName;
        final TextView tvCategory;
        final TextView tvPrice;
        final TextView tvStock;

        ViewHolder(View row) {
            tvAvatar = row.findViewById(R.id.tvAvatar);
            tvName = row.findViewById(R.id.tvName);
            tvCategory = row.findViewById(R.id.tvCategory);
            tvPrice = row.findViewById(R.id.tvPrice);
            tvStock = row.findViewById(R.id.tvStock);
        }
    }
}
