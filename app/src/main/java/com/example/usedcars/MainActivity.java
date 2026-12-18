package com.example.usedcars;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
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
    private RecyclerView rvCars;
    private CarAdapter carAdapter;

    /**
     * Starts AddCarActivity and clears the filters when a listing was published,
     * so the new car is always visible on return.
     */
    private final ActivityResultLauncher<Intent> addCarLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (result.getResultCode() == RESULT_OK) {
                        etSearch.setText("");
                        etMaxPrice.setText("");
                        etMaxPrice.setError(null);
                        applyFilters();
                        rvCars.scrollToPosition(0);
                        Toast.makeText(MainActivity.this,
                                R.string.toast_listing_published, Toast.LENGTH_SHORT).show();
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Load the saved listings once, before the list is first built
        CarData.init(this);

        // Bind UI views from activity_main.xml
        etSearch = findViewById(R.id.etSearch);
        etMaxPrice = findViewById(R.id.etMaxPrice);
        tvResultsCount = findViewById(R.id.tvResultsCount);
        tvEmptyState = findViewById(R.id.tvEmptyState);
        rvCars = findViewById(R.id.rvCars);

        Button btnFilter = findViewById(R.id.btnFilter);
        Button btnReset = findViewById(R.id.btnReset);
        Button btnSellCar = findViewById(R.id.btnSellCar);
        Button btnAbout = findViewById(R.id.btnAbout);

        // Set up RecyclerView with a vertical LinearLayoutManager
        rvCars.setLayoutManager(new LinearLayoutManager(this));
        carAdapter = new CarAdapter(CarData.getAllCars(), this);
        rvCars.setAdapter(carAdapter);

        // The keyboard's search key applies the filters too, instead of doing nothing
        etSearch.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                    applyFilters();
                    hideKeyboard(v);
                    return true;
                }
                return false;
            }
        });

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
                addCarLauncher.launch(intent);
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
        int count = filteredCars.size();
        tvResultsCount.setText(getResources().getQuantityString(R.plurals.results_count, count, count));
        tvEmptyState.setVisibility(filteredCars.isEmpty() ? View.VISIBLE : View.GONE);
    }

    /**
     * Hides the soft keyboard after the search key is pressed.
     */
    private void hideKeyboard(View view) {
        InputMethodManager imm =
                (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        if (imm != null) {
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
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
