package com.example.packingreminderapp;

import android.net.Uri;

public class item {

    private int id;
    private String name;
    private String category;
    private String priority;
    private int quantity;
    private boolean isPacked;
    private String cityDestination;
    private String packingDate;
    private String imageUriString;
    private int imageRes;

    public item(int id, String name, String category, String priority,
                int quantity, boolean isPacked,
                String cityDestination, String packingDate,
                String imageUriString) {

        this.id = id;
        this.name = name;
        this.category = category;
        this.priority = priority;
        this.quantity = quantity;
        this.isPacked = isPacked;
        this.cityDestination = cityDestination;
        this.packingDate = packingDate;
        this.imageUriString = imageUriString;
        this.imageRes = 0;
    }

    public item(int id, String name, String category, String priority,
                int quantity, boolean isPacked,
                String cityDestination, String packingDate,
                int imageRes) {

        this.id = id;
        this.name = name;
        this.category = category;
        this.priority = priority;
        this.quantity = quantity;
        this.isPacked = isPacked;
        this.cityDestination = cityDestination;
        this.packingDate = packingDate;
        this.imageRes = imageRes;
        this.imageUriString = null;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public boolean isPacked() { return isPacked; }
    public void setPacked(boolean packed) { isPacked = packed; }

    public String getCityDestination() { return cityDestination; }
    public void setCityDestination(String cityDestination) { this.cityDestination = cityDestination; }

    public String getPackingDate() { return packingDate; }
    public void setPackingDate(String packingDate) { this.packingDate = packingDate; }

    public Uri getImageUri() {
        if (imageUriString != null) {
            return Uri.parse(imageUriString);
        } else {
            return null;
        }
    }

    public void setImageUri(Uri uri) {
        if (uri != null) {
            this.imageUriString = uri.toString();
        } else {
            this.imageUriString = null;
        }
        this.imageRes = 0;
    }


    public int getImageRes() {
        return imageRes;
    }

    public void setImageRes(int res) {
        this.imageRes = res;
        this.imageUriString = null;
    }

    public String getImageUriString() {
        return imageUriString;
    }
}