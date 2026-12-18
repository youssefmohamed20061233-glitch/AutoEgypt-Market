package com.example.usedcars;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.usedcars.model.Car;

/**
 * Displays complete details for a selected car and lets the buyer contact the seller.
 */
public class CarDetailsActivity extends AppCompatActivity {

    // Intent extra key used to pass the Serializable Car object from MainActivity
    public static final String EXTRA_CAR = "extra_car";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_car_details);

        Button btnBack = findViewById(R.id.btnBackDetails);
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        // Retrieve the Car object passed via Intent extras
        @SuppressWarnings("deprecation")
        Car car = (Car) getIntent().getSerializableExtra(EXTRA_CAR);
        if (car == null) {
            Toast.makeText(this, R.string.toast_no_car_data, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Bind views and populate car details
        ImageView ivPhoto = findViewById(R.id.ivDetailPhoto);
        TextView tvTitle = findViewById(R.id.tvDetailTitle);
        TextView tvPrice = findViewById(R.id.tvDetailPrice);
        TextView tvBrand = findViewById(R.id.tvDetailBrand);
        TextView tvModel = findViewById(R.id.tvDetailModel);
        TextView tvYear = findViewById(R.id.tvDetailYear);
        TextView tvDescription = findViewById(R.id.tvDetailDescription);
        TextView tvSellerName = findViewById(R.id.tvDetailSellerName);
        TextView tvSellerPhone = findViewById(R.id.tvDetailSellerPhone);
        Button btnContactSeller = findViewById(R.id.btnContactSeller);

        ivPhoto.setImageResource(car.getImageResId());
        tvTitle.setText(car.getFullName());
        tvPrice.setText(getString(R.string.price_format, car.getFormattedPrice()));
        tvBrand.setText(car.getBrand());
        tvModel.setText(car.getModel());
        tvYear.setText(String.valueOf(car.getYear()));
        tvDescription.setText(car.getDescription());
        tvSellerName.setText(getString(R.string.detail_seller_name_format, car.getSellerName()));
        tvSellerPhone.setText(getString(R.string.detail_seller_phone_format, car.getSellerPhone()));

        // Show an AlertDialog asking confirmation before opening the phone dialer
        btnContactSeller.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showCallConfirmationDialog(car);
            }
        });
    }

    /**
     * Prompts the user with an AlertDialog and launches Intent.ACTION_DIAL on confirmation.
     */
    private void showCallConfirmationDialog(Car car) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_call_title)
                .setMessage(getString(R.string.dialog_call_message, car.getSellerName(), car.getSellerPhone()))
                .setPositiveButton(R.string.dialog_call_confirm, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        openDialer(car.getSellerPhone());
                    }
                })
                .setNegativeButton(R.string.dialog_cancel, null)
                .show();
    }

    /**
     * Opens the Android system dialer pre-filled with the seller's phone number.
     */
    private void openDialer(String phoneNumber) {
        Intent dialIntent = new Intent(Intent.ACTION_DIAL);
        dialIntent.setData(Uri.parse("tel:" + phoneNumber));
        try {
            startActivity(dialIntent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, R.string.toast_no_dialer, Toast.LENGTH_SHORT).show();
        }
    }
}
