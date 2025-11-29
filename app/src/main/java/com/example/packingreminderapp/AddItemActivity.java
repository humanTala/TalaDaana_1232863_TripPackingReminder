package com.example.packingreminderapp;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.*;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class AddItemActivity extends AppCompatActivity {

    private EditText editName, editCategory, editCity, editQuantity;
    private TextView textDate;
    private RadioGroup groupPriority;
    private CheckBox checkPacked;
    private Button btnSave, btnChoosePhoto;
    private ImageView imagePreview;
    private SharedPreferencesManager prefs;
    private Uri selectedImageUri = null;

    private final ActivityResultLauncher<Intent> pickImageLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    selectedImageUri = result.getData().getData();
                    imagePreview.setImageURI(selectedImageUri);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_item);

        prefs = new SharedPreferencesManager(this);
        editName = findViewById(R.id.editName);
        editCategory = findViewById(R.id.editCategory);
        editCity = findViewById(R.id.editCity);
        editQuantity = findViewById(R.id.editQuantity);
        textDate = findViewById(R.id.textDate);
        groupPriority = findViewById(R.id.groupPriority);
        checkPacked = findViewById(R.id.checkPacked);
        btnSave = findViewById(R.id.btnSave);
        btnChoosePhoto = findViewById(R.id.btnChoosePhoto);
        imagePreview = findViewById(R.id.imagePreview);

        textDate.setOnClickListener(v -> pickDate());
        btnChoosePhoto.setOnClickListener(v -> openGallery());
        btnSave.setOnClickListener(v -> saveItem());
    }

    private void pickDate() {
        Calendar c = Calendar.getInstance();
        DatePickerDialog datePicker = new DatePickerDialog(this,
                (view, year, month, day) -> textDate.setText(day + "/" + (month + 1) + "/" + year),
                c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH));
        datePicker.show();
    }

    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.setType("image/*");
        pickImageLauncher.launch(intent);
    }

    private void saveItem() {
        String name = editName.getText().toString().trim();
        if (name.isEmpty()) name = "Unnamed";

        String category = editCategory.getText().toString().trim();
        if (category.isEmpty()) category = "General";

        String city = editCity.getText().toString().trim();
        if (city.isEmpty()) city = "-";

        String date = textDate.getText().toString().trim();
        if (date.isEmpty()) date = "-";

        boolean packed = checkPacked.isChecked();

        int quantity;
        try {
            quantity = Integer.parseInt(editQuantity.getText().toString().trim());
            if (quantity < 1) quantity = 1;
        } catch (NumberFormatException e) {
            quantity = 1;
        }

        int selectedId = groupPriority.getCheckedRadioButtonId();
        RadioButton selected = findViewById(selectedId);
        String priority = selected != null ? selected.getText().toString() : "Optional";

        int id = (int) System.currentTimeMillis();
        String imageUriStr = selectedImageUri != null ? selectedImageUri.toString() : null;

        item newItem = new item(id, name, category, priority, quantity, packed, city, date, imageUriStr);
        prefs.addItem(newItem);

        Toast.makeText(this, "Item added!", Toast.LENGTH_SHORT).show();
        finish();
    }
}
