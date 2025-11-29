package com.example.packingreminderapp;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class EditItemActivity extends AppCompatActivity {

    private EditText editName, editCategory, editCity, editQuantity;
    private TextView textDate;
    private RadioGroup groupPriority;
    private RadioButton radioMust, radioOptional;
    private CheckBox checkPacked;
    private ImageView imagePreview;
    private Button btnChoosePhoto, btnSave;

    private Uri selectedImageUri = null;
    private int itemId = -1;

    private SharedPreferencesManager prefs;

    private static final int PICK_IMAGE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.editing_item);

        prefs = new SharedPreferencesManager(this);
        editName = findViewById(R.id.editName);
        editCategory = findViewById(R.id.editCategory);
        editCity = findViewById(R.id.editCity);
        editQuantity = findViewById(R.id.editQuantity);
        textDate = findViewById(R.id.textDate);
        groupPriority = findViewById(R.id.groupPriority);
        radioMust = findViewById(R.id.radioMust);
        radioOptional = findViewById(R.id.radioOptional);
        checkPacked = findViewById(R.id.checkPacked);
        imagePreview = findViewById(R.id.imagePreview);
        btnChoosePhoto = findViewById(R.id.btnChoosePhoto);
        btnSave = findViewById(R.id.btnUpdate);

        itemId = getIntent().getIntExtra("item_id", -1);
        if (itemId != -1) {
            loadItemData(itemId);
        } else {
            Toast.makeText(this, "Item not found!", Toast.LENGTH_SHORT).show();
            finish();
        }

        textDate.setOnClickListener(v -> pickDate());
        btnChoosePhoto.setOnClickListener(v -> chooseImage());
        btnSave.setOnClickListener(v -> saveChanges());
    }

    private void loadItemData(int id) {
        item selected = prefs.getItemById(id);
        if (selected == null) {
            Toast.makeText(this, "Item not found in storage!", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        editName.setText(selected.getName());
        editCategory.setText(selected.getCategory());
        editCity.setText(selected.getCityDestination());
        editQuantity.setText(String.valueOf(selected.getQuantity()));
        textDate.setText(selected.getPackingDate());

        if ("Must Have".equalsIgnoreCase(selected.getPriority())) {
            radioMust.setChecked(true);
        } else {
            radioOptional.setChecked(true);
        }

        checkPacked.setChecked(selected.isPacked());

        if (selected.getImageUri() != null) {
            selectedImageUri = selected.getImageUri();
            imagePreview.setImageURI(selectedImageUri);
        } else {
            imagePreview.setImageResource(R.drawable.medication);
        }
    }

    private void pickDate() {
        Calendar c = Calendar.getInstance();
        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (DatePicker view, int year, int month, int dayOfMonth) ->
                        textDate.setText(dayOfMonth + "/" + (month + 1) + "/" + year),
                c.get(Calendar.YEAR),
                c.get(Calendar.MONTH),
                c.get(Calendar.DAY_OF_MONTH)
        );
        dialog.show();
    }

    private void chooseImage() {
        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.setType("image/*");
        startActivityForResult(intent, PICK_IMAGE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE && resultCode == RESULT_OK && data != null && data.getData() != null) {
            selectedImageUri = data.getData();
            imagePreview.setImageURI(selectedImageUri);
        }
    }

    private void saveChanges() {
        String name = editName.getText().toString().trim();
        if (name.isEmpty()) name = "Unnamed";

        String category = editCategory.getText().toString().trim();
        if (category.isEmpty()) category = "undefiend";

        String city = editCity.getText().toString().trim();
        if (city.isEmpty()) city = "-";

        String packingDate = textDate.getText().toString().trim();
        if (packingDate.isEmpty()) packingDate = "-";

        int quantity;
        try {
            quantity = Integer.parseInt(editQuantity.getText().toString().trim());
            if (quantity < 1) quantity = 1;
        } catch (NumberFormatException e) {
            quantity = 1;
        }

        String priority;

        if (radioMust.isChecked()) {
            priority = "Must Have";
        } else {
            priority = "Optional";
        }
        boolean isPacked = checkPacked.isChecked();
        String imageUriString;

        if (selectedImageUri != null) {
            imageUriString = selectedImageUri.toString();
        } else {
            imageUriString = null;
        }

        item updated = new item(
                itemId,
                name,
                category,
                priority,
                quantity,
                isPacked,
                city,
                packingDate,
                imageUriString
        );

        prefs.updateItem(updated);

        Toast.makeText(this, "Item updated!", Toast.LENGTH_SHORT).show();
        finish();
    }
}
