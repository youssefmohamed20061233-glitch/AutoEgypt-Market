package com.example.usedcars;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.usedcars.adapter.CarAdapter;
import com.example.usedcars.data.CarData;
import com.example.usedcars.model.Car;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Main screen showing the searchable and filterable list of used cars.
 * Uses Explicit Intents to open CarDetailsActivity, AddCarActivity, and AboutActivity.
 */
public class MainActivity extends AppCompatActivity implements CarAdapter.OnCarClickListener {

    private EditText etSearch;
    private EditText etMaxPrice;
    private TextView tvResultsCount;
    private TextView tvEmptyState;
    private CarAdapter carAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bind UI views from activity_main.xml
        etSearch = findViewById(R.id.etSearch);
        etMaxPrice = findViewById(R.id.etMaxPrice);
        tvResultsCount = findViewById(R.id.tvResultsCount);
        tvEmptyState = findViewById(R.id.tvEmptyState);
        RecyclerView rvCars = findViewById(R.id.rvCars);

        Button btnFilter = findViewById(R.id.btnFilter);
        Button btnReset = findViewById(R.id.btnReset);
        Button btnSellCar = findViewById(R.id.btnSellCar);
        Button btnAbout = findViewById(R.id.btnAbout);

        // Set up RecyclerView with a vertical LinearLayoutManager
        rvCars.setLayoutManager(new LinearLayoutManager(this));
        carAdapter = new CarAdapter(CarData.getAllCars(), this);
        rvCars.setAdapter(carAdapter);

        // Filter button applies search text and optional max price
        btnFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                applyFilters();
            }
        });

        // Reset button clears both filter fields and shows all cars
        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etSearch.setText("");
                etMaxPrice.setText("");
                etMaxPrice.setError(null);
                applyFilters();
            }
        });

        // "Sell Your Car" button opens AddCarActivity using an Explicit Intent
        btnSellCar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddCarActivity.class);
                startActivity(intent);
            }
        });

        // "About" menu button opens AboutActivity using an Explicit Intent
        btnAbout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AboutActivity.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh the list whenever returning from AddCarActivity so newly added cars appear
        applyFilters();
    }

    /**
     * Filters CarData by brand/model text and optional maximum price in EGP.
     */
    private void applyFilters() {
        String query = etSearch.getText().toString().trim().toLowerCase(Locale.US);
        String maxPriceText = etMaxPrice.getText().toString().trim();

        Double maxPrice = null;
        if (!TextUtils.isEmpty(maxPriceText)) {
            try {
                maxPrice = Double.parseDouble(maxPriceText);
                if (maxPrice <= 0) {
                    etMaxPrice.setError(getString(R.string.error_invalid_price));
                    Toast.makeText(this, R.string.error_invalid_price, Toast.LENGTH_SHORT).show();
                    return;
                }
                etMaxPrice.setError(null);
            } catch (NumberFormatException e) {
                etMaxPrice.setError(getString(R.string.error_invalid_price));
                Toast.makeText(this, R.string.error_invalid_price, Toast.LENGTH_SHORT).show();
                return;
            }
        } else {
            etMaxPrice.setError(null);
        }

        List<Car> allCars = CarData.getAllCars();
        List<Car> filteredCars = new ArrayList<>();

        for (Car car : allCars) {
            boolean matchesQuery = query.isEmpty()
                    || car.getBrand().toLowerCase(Locale.US).contains(query)
                    || car.getModel().toLowerCase(Locale.US).contains(query)
                    || car.getFullName().toLowerCase(Locale.US).contains(query);

            boolean matchesPrice = (maxPrice == null) || (car.getPrice() <= maxPrice);

            if (matchesQuery && matchesPrice) {
                filteredCars.add(car);
            }
        }

        carAdapter.updateList(filteredCars);
        tvResultsCount.setText(getString(R.string.results_count_format, filteredCars.size()));
        tvEmptyState.setVisibility(filteredCars.isEmpty() ? View.VISIBLE : View.GONE);
    }

    /**
     * Handles clicking a car card in RecyclerView by passing the Car object via Intent extras.
     */
    @Override
    public void onCarClick(Car car) {
        Intent intent = new Intent(MainActivity.this, CarDetailsActivity.class);
        intent.putExtra(CarDetailsActivity.EXTRA_CAR, car);
        startActivity(intent);
    }
}
