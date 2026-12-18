package com.example.usedcars.data;

import com.example.usedcars.R;
import com.example.usedcars.model.Car;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * In-memory data source storing sample used cars and newly added listings.
 * Uses a static list so all Activities share the same data during the app session.
 */
public class CarData {

    // Static list holding all car listings in memory (no database or backend needed)
    private static final List<Car> carList = new ArrayList<>();

    // Populate initial sample data once when the class is first loaded
    static {
        carList.add(new Car(
                "Toyota",
                "Corolla",
                2020,
                880000,
                "First owner, automatic transmission, 62,000 km. Regularly serviced at Toyota Egypt with full history, clean interior, and cold AC.",
                R.drawable.ic_car_toyota,
                "Ahmed Hassan",
                "01012345678"
        ));

        carList.add(new Car(
                "Hyundai",
                "Tucson",
                2021,
                1450000,
                "Top-line SUV with panoramic sunroof, 48,000 km, original factory paint, rear camera, and cruise control. Located in Nasr City.",
                R.drawable.ic_car_hyundai,
                "Mohamed Adel",
                "01123456789"
        ));

        carList.add(new Car(
                "BMW",
                "320i",
                2019,
                1950000,
                "Luxury sedan in excellent mechanical condition, 55,000 km, leather seats, iDrive navigation, and recent tire replacement.",
                R.drawable.ic_car_bmw,
                "Karim Mansour",
                "01234567890"
        ));

        carList.add(new Car(
                "Kia",
                "Cerato",
                2018,
                720000,
                "Well-maintained family sedan, 78,000 km, alloy wheels, Bluetooth audio, parking sensors, and valid license for 2 years.",
                R.drawable.ic_car_kia,
                "Sara El-Sayed",
                "01098765432"
        ));

        carList.add(new Car(
                "Nissan",
                "Sunny",
                2022,
                640000,
                "Fuel-efficient daily commuter, 35,000 km, Super Saloon trim, dual airbags, ABS, and spotless exterior.",
                R.drawable.ic_car_nissan,
                "Mostafa Ibrahim",
                "01554321098"
        ));

        carList.add(new Car(
                "Chevrolet",
                "Optra",
                2021,
                560000,
                "Highline edition with sunroof, 51,000 km, smooth automatic gearbox, and low maintenance costs. Ready for inspection.",
                R.drawable.ic_car_chevrolet,
                "Youssef Tarek",
                "01187654321"
        ));

        carList.add(new Car(
                "Mercedes",
                "C180",
                2020,
                2450000,
                "AMG exterior package, 42,000 km, digital cockpit, ambient lighting, and authorized dealer service records.",
                R.drawable.ic_car_mercedes,
                "Hany Nabil",
                "01022334455"
        ));

        carList.add(new Car(
                "Fiat",
                "Tipo",
                2021,
                690000,
                "Spacious sedan with large trunk, 44,000 km, touchscreen display, 6 airbags, and very clean interior.",
                R.drawable.ic_car_fiat,
                "Nourhan Samy",
                "01299887766"
        ));

        carList.add(new Car(
                "Skoda",
                "Octavia",
                2019,
                1150000,
                "A7 Ambition trim, 68,000 km, turbo engine with great highway stability, DSG gearbox, and recent full service.",
                R.drawable.ic_car_skoda,
                "Omar Fathy",
                "01144556677"
        ));

        carList.add(new Car(
                "Renault",
                "Megane",
                2020,
                820000,
                "Dynamic Plus trim, 59,000 km, push-button start, LED headlights, dual-zone climate control, and clean paint.",
                R.drawable.ic_car_renault,
                "Tamer Mahmoud",
                "01066778899"
        ));
    }

    /**
     * Returns a new list containing all current cars so callers can filter safely.
     */
    public static List<Car> getAllCars() {
        return new ArrayList<>(carList);
    }

    /**
     * Adds a newly submitted car at the top of the list so it appears immediately.
     */
    public static void addCar(Car car) {
        carList.add(0, car);
    }

    /**
     * Selects a matching vector drawable for known brands, or a default car icon otherwise.
     */
    public static int getDrawableForBrand(String brand) {
        if (brand == null) {
            return R.drawable.ic_car_default;
        }
        String normalized = brand.trim().toLowerCase(Locale.US);
        if (normalized.contains("toyota")) {
            return R.drawable.ic_car_toyota;
        } else if (normalized.contains("hyundai")) {
            return R.drawable.ic_car_hyundai;
        } else if (normalized.contains("bmw")) {
            return R.drawable.ic_car_bmw;
        } else if (normalized.contains("kia")) {
            return R.drawable.ic_car_kia;
        } else if (normalized.contains("nissan")) {
            return R.drawable.ic_car_nissan;
        } else if (normalized.contains("chevrolet")) {
            return R.drawable.ic_car_chevrolet;
        } else if (normalized.contains("mercedes")) {
            return R.drawable.ic_car_mercedes;
        } else if (normalized.contains("fiat")) {
            return R.drawable.ic_car_fiat;
        } else if (normalized.contains("skoda")) {
            return R.drawable.ic_car_skoda;
        } else if (normalized.contains("renault")) {
            return R.drawable.ic_car_renault;
        }
        return R.drawable.ic_car_default;
    }
}
