package com.example.packingreminderapp;

import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class SharedPreferencesManager {

    private static final String PREF_NAME = "packing_list_data";
    private static final String KEY_ITEMS = "items";
    private SharedPreferences prefs;
    private Gson gson;

    public SharedPreferencesManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        gson = new Gson();

    }

    public void saveItems(List<item> items) {
        String json = gson.toJson(items);
        prefs.edit().putString(KEY_ITEMS, json).apply();
    }

    public List<item> loadItems() {
        String json = prefs.getString(KEY_ITEMS, null);
        if (json == null) return new ArrayList<>();

        Type listType = new TypeToken<List<item>>() {}.getType();
        return gson.fromJson(json, listType);
    }

    public void addItem(item newItem) {
        List<item> items = loadItems();
        items.add(newItem);
        saveItems(items);
    }

    public item getItemById(int id) {
        List<item> items = loadItems();
        for (item i : items) {
            if (i.getId() == id) {
                return i;
            }
        }
        return null;
    }

    public void updateItem(item updatedItem) {
        List<item> items = loadItems();

        for (int index = 0; index < items.size(); index++) {
            if (items.get(index).getId() == updatedItem.getId()) {
                items.set(index, updatedItem);
                break;
            }
        }

        saveItems(items);
    }

    public void deleteItem(int id) {
        List<item> items = loadItems();

        int deleteIndex = -1;

        for (int index = 0; index < items.size(); index++) {
            if (items.get(index).getId() == id) {
                deleteIndex = index;
                break;
            }
        }

        if (deleteIndex != -1) {
            items.remove(deleteIndex);
        }

        saveItems(items);
    }

}