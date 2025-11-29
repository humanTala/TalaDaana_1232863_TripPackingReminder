package com.example.packingreminderapp;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class itemAdapter extends RecyclerView.Adapter<itemAdapter.ViewHolder> {
    public List<item> items = new ArrayList<>();

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        CardView v = (CardView) LayoutInflater.from(parent.getContext()).inflate(R.layout.item,
                parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        CardView cardView = holder.cardView;
        item currentItem = items.get(position);

        ImageView imageItem = cardView.findViewById(R.id.imageItem);
        CheckBox checkboxPacked = cardView.findViewById(R.id.checkboxPacked);
        TextView textName = cardView.findViewById(R.id.textName);
        TextView textCity = cardView.findViewById(R.id.textCity);
        TextView textCategory = cardView.findViewById(R.id.textCategory);
        TextView textDate = cardView.findViewById(R.id.textDate);
        Button btnDelete = cardView.findViewById(R.id.btnDelete);
        Button btnEdit = cardView.findViewById(R.id.btnEdit);

        try {
            if (currentItem.getImageRes() != 0) {
                imageItem.setImageResource(currentItem.getImageRes());
            } else if (currentItem.getImageUri() != null) {
                imageItem.setImageURI(currentItem.getImageUri());
            } else {
                imageItem.setImageResource(R.drawable.nullphoto);
            }
        } catch (Exception e) {
            imageItem.setImageResource(R.drawable.nullphoto);
        }

        checkboxPacked.setChecked(currentItem.isPacked());
        textName.setText(currentItem.getName() + " (x" + currentItem.getQuantity() + ")");
        textCity.setText("📍 " + currentItem.getCityDestination());
        textCategory.setText("Category: " + currentItem.getCategory() + " | Priority: " + currentItem.getPriority());
        textDate.setText("📅 Pack by: " + currentItem.getPackingDate());

        btnDelete.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos != RecyclerView.NO_POSITION) {
                item itemToDelete = items.get(pos);

                SharedPreferencesManager prefs = new SharedPreferencesManager(v.getContext());
                prefs.deleteItem(itemToDelete.getId());

                items.remove(pos);
                notifyItemRemoved(pos);
                notifyItemRangeChanged(pos, items.size());
            }
        });

        btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), EditItemActivity.class);
            intent.putExtra("item_id", currentItem.getId());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private CardView cardView;
        public ViewHolder(CardView cardView) {
            super(cardView);
            this.cardView = cardView;
        }
    }
}