package com.example.usedcars;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.usedcars.data.CarData;
import com.example.usedcars.model.Car;

import java.util.Calendar;

/**
 * Form screen allowing a user to publish a new used car listing into memory.
 */
public class AddCarActivity extends AppCompatActivity {

    private EditText etBrand;
    private EditText etModel;
    private EditText etYear;
    private EditText etPrice;
    private EditText etDescription;
    private EditText etSellerName;
    private EditText etSellerPhone;
    private CheckBox cbAgree;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_car);

        // Bind form inputs and buttons
        etBrand = findViewById(R.id.etBrand);
        etModel = findViewById(R.id.etModel);
        etYear = findViewById(R.id.etYear);
        etPrice = findViewById(R.id.etPrice);
        etDescription = findViewById(R.id.etDescription);
        etSellerName = findViewById(R.id.etSellerName);
        etSellerPhone = findViewById(R.id.etSellerPhone);
        cbAgree = findViewById(R.id.cbAgree);

        Button btnBack = findViewById(R.id.btnBackAdd);
        Button btnSubmit = findViewById(R.id.btnSubmitCar);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validateAndSubmit();
            }
        });
    }

    /**
     * Accepts digits with optional spaces, dashes, brackets and one leading plus,
     * and requires 8 to 15 digits so text such as "abcdefgh" is rejected.
     */
    private boolean isValidPhone(String phone) {
        if (!phone.matches("[+]?[0-9\\s\\-()]+")) {
            return false;
        }
        int digits = phone.replaceAll("[^0-9]", "").length();
        return digits >= 8 && digits <= 15;
    }

    /**
     * Validates all form fields, shows field errors and Toasts if invalid,
     * and opens a confirmation AlertDialog before saving the car to CarData.
     */
    private void validateAndSubmit() {
        String brand = etBrand.getText().toString().trim();
        String model = etModel.getText().toString().trim();
        String yearStr = etYear.getText().toString().trim();
        String priceStr = etPrice.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String sellerName = etSellerName.getText().toString().trim();
        String sellerPhone = etSellerPhone.getText().toString().trim();

        boolean hasError = false;

        if (TextUtils.isEmpty(brand)) {
            etBrand.setError(getString(R.string.error_required));
            hasError = true;
        }
        if (TextUtils.isEmpty(model)) {
            etModel.setError(getString(R.string.error_required));
            hasError = true;
        }

        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        int year = 0;
        if (TextUtils.isEmpty(yearStr)) {
            etYear.setError(getString(R.string.error_required));
            hasError = true;
        } else {
            try {
                year = Integer.parseInt(yearStr);
                if (year < 1950 || year > currentYear) {
                    etYear.setError(getString(R.string.error_invalid_year, currentYear));
                    hasError = true;
                }
            } catch (NumberFormatException e) {
                etYear.setError(getString(R.string.error_invalid_year, currentYear));
                hasError = true;
            }
        }

        double price = 0;
        if (TextUtils.isEmpty(priceStr)) {
            etPrice.setError(getString(R.string.error_required));
            hasError = true;
        } else {
            try {
                price = Double.parseDouble(priceStr);
                if (price <= 0) {
                    etPrice.setError(getString(R.string.error_invalid_price));
                    hasError = true;
                }
            } catch (NumberFormatException e) {
                etPrice.setError(getString(R.string.error_invalid_price));
                hasError = true;
            }
        }

        if (TextUtils.isEmpty(description)) {
            etDescription.setError(getString(R.string.error_required));
            hasError = true;
        }
        if (TextUtils.isEmpty(sellerName)) {
            etSellerName.setError(getString(R.string.error_required));
            hasError = true;
        }
        if (TextUtils.isEmpty(sellerPhone)) {
            etSellerPhone.setError(getString(R.string.error_required));
            hasError = true;
        } else if (!isValidPhone(sellerPhone)) {
            etSellerPhone.setError(getString(R.string.error_invalid_phone));
            hasError = true;
        }

        if (hasError) {
            Toast.makeText(this, R.string.toast_fix_errors, Toast.LENGTH_SHORT).show();
            return;
        }

        // Verify the seller agreed to share contact details
        if (!cbAgree.isChecked()) {
            cbAgree.setError(getString(R.string.toast_agree_terms));
            Toast.makeText(this, R.string.toast_agree_terms, Toast.LENGTH_SHORT).show();
            return;
        }
        cbAgree.setError(null);

        // Build the Car object with a matching brand drawable (or default icon)
        int imageResId = CarData.getDrawableForBrand(brand);
        Car newCar = new Car(brand, model, year, price, description, imageResId, sellerName, sellerPhone);

        // Ask confirmation before adding the car to the in-memory marketplace list
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_submit_title)
                .setMessage(getString(R.string.dialog_submit_message,
                        newCar.getBrand(), newCar.getModel(), newCar.getYear(),
                        getString(R.string.price_format, newCar.getFormattedPrice())))
                .setPositiveButton(R.string.dialog_submit_confirm, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        CarData.addCar(AddCarActivity.this, newCar);
                        Toast.makeText(AddCarActivity.this, R.string.toast_car_added, Toast.LENGTH_SHORT).show();
                        // Tell MainActivity a listing was published so it can clear the filters
                        setResult(RESULT_OK);
                        finish();
                    }
                })
                .setNegativeButton(R.string.dialog_cancel, null)
                .show();
    }
}
