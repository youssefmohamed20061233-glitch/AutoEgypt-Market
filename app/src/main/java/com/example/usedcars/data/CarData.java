package com.example.usedcars.data;

import android.content.Context;
import android.util.Log;

import com.example.usedcars.R;
import com.example.usedcars.model.Car;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Data source for the marketplace.
 *
 * The 10 sample cars are always present. Listings published by the user are kept in
 * internal storage as a small JSON file, so they survive the app being closed or killed
 * and are loaded again on the next start. Only the user's own listings are written to
 * that file; the samples are built in code.
 */
public class CarData {

    private static final String TAG = "CarData";

    /** File in the app's private internal storage holding the user's own listings. */
    private static final String FILE_NAME = "listings.json";

    // The sample listings, created once when the class is first loaded
    private static final List<Car> sampleCars = new ArrayList<>();

    // Listings the user published, newest first (this is what gets saved)
    private static final List<Car> userCars = new ArrayList<>();

    // Everything shown in the list: user listings on top, then the samples
    private static final List<Car> carList = new ArrayList<>();

    private static boolean initialized = false;

    static {
        sampleCars.add(new Car(
                "Toyota",
                "Corolla",
                2020,
                880000,
                "مالك أول، أوتوماتيك، 62,000 كم. صيانة دورية في تويوتا مصر مع سجل كامل، صالون نظيف وتكييف بارد.",
                R.drawable.car_toyota_corolla,
                "أحمد حسن",
                "01012345678",
                62000, "أوتوماتيك", "بنزين"
        ));

        sampleCars.add(new Car(
                "Hyundai",
                "Tucson",
                2021,
                1450000,
                "أعلى فئة SUV بفتحة سقف بانوراما، 48,000 كم، دهان المصنع بالكامل، كاميرا خلفية ومثبت سرعة. في مدينة نصر.",
                R.drawable.car_hyundai_tucson,
                "محمد عادل",
                "01123456789",
                48000, "أوتوماتيك", "بنزين"
        ));

        sampleCars.add(new Car(
                "BMW",
                "320i",
                2019,
                1950000,
                "سيدان فاخرة بحالة ميكانيكية ممتازة، 55,000 كم، فرش جلد، ملاحة iDrive، وإطارات جديدة.",
                R.drawable.car_bmw_320i,
                "كريم منصور",
                "01234567890",
                55000, "أوتوماتيك", "بنزين"
        ));

        sampleCars.add(new Car(
                "Kia",
                "Cerato",
                2018,
                720000,
                "سيدان عائلية بصيانة منتظمة، 78,000 كم، جنوط أسبور، بلوتوث، حساسات ركن، ورخصة سارية سنتين.",
                R.drawable.car_kia_cerato,
                "سارة السيد",
                "01098765432",
                78000, "أوتوماتيك", "بنزين"
        ));

        sampleCars.add(new Car(
                "Nissan",
                "Sunny",
                2022,
                640000,
                "سيارة يومية اقتصادية في البنزين، 35,000 كم، فئة سوبر صالون، إيرباج مزدوج و ABS، وبودي نظيف تمامًا.",
                R.drawable.car_nissan_sunny,
                "مصطفى إبراهيم",
                "01554321098",
                35000, "أوتوماتيك", "بنزين"
        ));

        sampleCars.add(new Car(
                "Chevrolet",
                "Optra",
                2008,
                320000,
                "سيدان 1.6 بحالة جيدة، 168,000 كم، أوتوماتيك، تكييف بارد وسجل صيانة كامل. قطع غيار رخيصة وجاهزة للفحص.",
                R.drawable.car_chevrolet_optra,
                "يوسف طارق",
                "01187654321",
                168000, "أوتوماتيك", "بنزين"
        ));

        sampleCars.add(new Car(
                "Mercedes",
                "C180",
                2020,
                2450000,
                "باكدج AMG خارجي، 42,000 كم، شاشة رقمية، إضاءة محيطية، وسجل صيانة من الوكيل.",
                R.drawable.car_mercedes_c180,
                "هاني نبيل",
                "01022334455",
                42000, "أوتوماتيك", "بنزين"
        ));

        sampleCars.add(new Car(
                "Fiat",
                "Tipo",
                2021,
                690000,
                "سيدان واسعة بصندوق كبير، 44,000 كم، شاشة لمس، 6 إيرباج، وصالون نظيف جدًا.",
                R.drawable.car_fiat_tipo,
                "نورهان سامي",
                "01299887766",
                44000, "أوتوماتيك", "بنزين"
        ));

        sampleCars.add(new Car(
                "Skoda",
                "Octavia",
                2019,
                1150000,
                "فئة A7 Ambition، 68,000 كم، محرك تربو بثبات عالي على الطريق السريع، فتيس DSG، وصيانة كاملة حديثة.",
                R.drawable.car_skoda_octavia,
                "عمر فتحي",
                "01144556677",
                68000, "أوتوماتيك", "بنزين"
        ));

        sampleCars.add(new Car(
                "Renault",
                "Megane",
                2020,
                820000,
                "فئة Dynamic Plus، 59,000 كم، تشغيل بزرار، إضاءة LED، تكييف مزدوج المناطق، ودهان نظيف.",
                R.drawable.car_renault_megane,
                "تامر محمود",
                "01066778899",
                59000, "أوتوماتيك", "بنزين"
        ));
    }

    private CarData() {
        // Utility class
    }

    /**
     * Loads the saved listings once per app process and builds the displayed list.
     * Call this before reading the list for the first time.
     */
    public static synchronized void init(Context context) {
        if (initialized) {
            return;
        }
        initialized = true;

        Context appContext = context.getApplicationContext();
        userCars.clear();
        loadUserCars(appContext);

        carList.clear();
        carList.addAll(userCars);
        carList.addAll(sampleCars);
    }

    /**
     * Returns a new list containing all current cars so callers can filter safely.
     */
    public static synchronized List<Car> getAllCars() {
        if (!initialized) {
            // Safety net for a caller that forgot init(): still show the samples
            carList.clear();
            carList.addAll(sampleCars);
        }
        return new ArrayList<>(carList);
    }

    /**
     * Adds a newly published car at the top of the list and saves it to internal storage.
     */
    public static synchronized void addCar(Context context, Car car) {
        Context appContext = context.getApplicationContext();
        init(appContext);

        userCars.add(0, car);
        carList.add(0, car);
        saveUserCars(appContext);
    }

    /**
     * Returns the bundled photo for a known brand, or the default illustration otherwise.
     * The photos live in res/drawable-nodpi; the illustration is only a fallback.
     */
    public static int getDrawableForBrand(String brand) {
        if (brand == null) {
            return R.drawable.ic_car_default;
        }
        String normalized = brand.trim().toLowerCase(Locale.US);
        if (normalized.contains("toyota")) {
            return R.drawable.car_toyota_corolla;
        } else if (normalized.contains("hyundai")) {
            return R.drawable.car_hyundai_tucson;
        } else if (normalized.contains("bmw")) {
            return R.drawable.car_bmw_320i;
        } else if (normalized.contains("kia")) {
            return R.drawable.car_kia_cerato;
        } else if (normalized.contains("nissan")) {
            return R.drawable.car_nissan_sunny;
        } else if (normalized.contains("chevrolet")) {
            return R.drawable.car_chevrolet_optra;
        } else if (normalized.contains("mercedes")) {
            return R.drawable.car_mercedes_c180;
        } else if (normalized.contains("fiat")) {
            return R.drawable.car_fiat_tipo;
        } else if (normalized.contains("skoda")) {
            return R.drawable.car_skoda_octavia;
        } else if (normalized.contains("renault")) {
            return R.drawable.car_renault_megane;
        }
        return R.drawable.ic_car_default;
    }

    /**
     * Reads the saved listings from internal storage. A missing file simply means the
     * user has not published anything yet. Damaged entries are skipped instead of
     * breaking the whole list.
     */
    private static void loadUserCars(Context context) {
        File file = new File(context.getFilesDir(), FILE_NAME);
        if (!file.exists()) {
            return;
        }

        String raw;
        try {
            raw = readFile(file);
        } catch (IOException e) {
            Log.w(TAG, "Could not read saved listings", e);
            return;
        }

        try {
            JSONArray array = new JSONArray(raw);
            for (int i = 0; i < array.length(); i++) {
                JSONObject object = array.optJSONObject(i);
                if (object == null) {
                    continue;
                }
                String brand = object.optString("brand", "").trim();
                String model = object.optString("model", "").trim();
                if (brand.isEmpty() || model.isEmpty()) {
                    continue;
                }
                userCars.add(new Car(
                        brand,
                        model,
                        object.optInt("year", 0),
                        object.optDouble("price", 0),
                        object.optString("description", ""),
                        getDrawableForBrand(brand),
                        object.optString("sellerName", ""),
                        object.optString("sellerPhone", ""),
                        object.optInt("mileageKm", 0),
                        object.optString("gearbox", ""),
                        object.optString("fuel", "")
                ));
            }
        } catch (JSONException e) {
            Log.w(TAG, "Saved listings file is not valid JSON, ignoring it", e);
        }
    }

    /**
     * Writes the user's listings to internal storage. The file is written to a
     * temporary name first and then renamed, so a crash mid-write cannot leave a
     * half-written file behind.
     */
    private static void saveUserCars(Context context) {
        JSONArray array = new JSONArray();
        try {
            for (Car car : userCars) {
                JSONObject object = new JSONObject();
                object.put("brand", car.getBrand());
                object.put("model", car.getModel());
                object.put("year", car.getYear());
                object.put("price", car.getPrice());
                object.put("description", car.getDescription());
                object.put("sellerName", car.getSellerName());
                object.put("sellerPhone", car.getSellerPhone());
                object.put("mileageKm", car.getMileageKm());
                object.put("gearbox", car.getGearbox());
                object.put("fuel", car.getFuel());
                array.put(object);
            }
        } catch (JSONException e) {
            Log.e(TAG, "Could not build the listings JSON", e);
            return;
        }

        File target = new File(context.getFilesDir(), FILE_NAME);
        File temp = new File(context.getFilesDir(), FILE_NAME + ".tmp");
        try (FileOutputStream out = new FileOutputStream(temp)) {
            out.write(array.toString().getBytes(StandardCharsets.UTF_8));
            out.flush();
        } catch (IOException e) {
            Log.e(TAG, "Could not write saved listings", e);
            return;
        }

        if (!temp.renameTo(target)) {
            Log.e(TAG, "Could not replace the saved listings file");
        }
    }

    private static String readFile(File file) throws IOException {
        try (FileInputStream in = new FileInputStream(file)) {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buffer = new byte[4096];
            int read;
            while ((read = in.read(buffer)) != -1) {
                out.write(buffer, 0, read);
            }
            return new String(out.toByteArray(), StandardCharsets.UTF_8);
        }
    }
}
