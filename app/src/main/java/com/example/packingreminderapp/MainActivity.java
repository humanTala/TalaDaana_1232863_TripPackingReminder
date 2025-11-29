package com.example.packingreminderapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private itemAdapter adapter;
    private SharedPreferencesManager prefsManager;
    private List<item> items;
    private EditText searchEditText;
    private TextView emptyView;
    private Button btnAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        prefsManager = new SharedPreferencesManager(this);

        recyclerView = findViewById(R.id.recyclerView);
        searchEditText = findViewById(R.id.searchEditText);
        emptyView = findViewById(R.id.emptyView);
        btnAdd = findViewById(R.id.btnAdd);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new itemAdapter();
        recyclerView.setAdapter(adapter);

        addDefaultItems();
        loadItems();

        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterItems(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        btnAdd.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AddItemActivity.class))
        );
    }

    private void addDefaultItems() {
        List<item> itemsExists = prefsManager.loadItems();

        if (itemsExists.isEmpty()) {
            prefsManager.addItem(
                    new item(
                            1,
                            "Dexamol",
                            "Medication",
                            "Optional",
                            1,
                            false,
                            "London",
                            "25/12/2025",
                             R.drawable.medication
                    ));

                    prefsManager.addItem(
                            new item(
                                    2,
                                    "Prada Bag",
                                    "Bags",
                                    "Optional",
                                    2,
                                    false,
                                    "Paris",
                                    "25/1/2025",
                                    R.drawable.bag
                            )
            );
            prefsManager.addItem(
                    new item(
                            3,
                            "Blue Toothbrush",
                            "Oral Care",
                            "Optional",
                            4,
                            false,
                            "Paris",
                            "15/1/2025",
                            R.drawable.toothbrush
                    )
            );
        }
    }

    private void loadItems() {
        items = prefsManager.loadItems();
        adapter.items = new ArrayList<>(items);
        adapter.notifyDataSetChanged();
        updateEmptyView();
    }

    private void filterItems(String query) {
        List<item> filteredList = new ArrayList<>();
        String str = query.toLowerCase();

        for (int i = 0; i< items.size(); i++) {
            item item = items.get(i);
            if (item.getName().toLowerCase().contains(str) ||
                    item.getCategory().toLowerCase().contains(str) ||
                    item.getCityDestination().toLowerCase().contains(str)) {
                filteredList.add(item);
            }
        }

        adapter.items = filteredList;
        adapter.notifyDataSetChanged();
        updateEmptyView();
    }

    private void updateEmptyView() {
        if (adapter.items.isEmpty()) {
            emptyView.setVisibility(TextView.VISIBLE);
            recyclerView.setVisibility(RecyclerView.GONE);
        } else {
            emptyView.setVisibility(TextView.GONE);
            recyclerView.setVisibility(RecyclerView.VISIBLE);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadItems();
    }
}
