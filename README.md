# AutoEgypt Market — Used Cars Marketplace App

A beginner-friendly **Android Studio (Java + XML)** project built for a university Mobile Application Development course. Users can browse sample used cars in Egypt (priced in EGP), search and filter listings by brand/model or maximum budget, inspect full vehicle details, contact sellers through the Android dialer, and publish new used car listings that are saved on the device and reloaded the next time the app starts.

---

## Screens Overview

1. **MainActivity (`activity_main.xml`) — Car List**
   - Displays a scrollable `RecyclerView` (`LinearLayoutManager`) of car cards (`item_car.xml`) showing each car's vector photo, brand + model, model year, and price in EGP.
   - Includes a search `EditText`, an optional max-price `EditText`, and **Filter** / **Reset** buttons.
   - **Sell Your Car** button navigates to `AddCarActivity`.
   - **About** button in the top header navigates to `AboutActivity`.
   - Tapping any car card navigates to `CarDetailsActivity` and passes the selected `Car` object via `Intent` extras.

2. **CarDetailsActivity (`activity_car_details.xml`) — Car Details**
   - Receives the `Car` object (`Serializable`) from `MainActivity`.
   - Displays the large car image, brand, model, year, price, description, seller name, and seller phone number.
   - **Contact Seller** button shows an `AlertDialog` confirmation before launching the system phone dialer (`Intent.ACTION_DIAL`).

3. **AddCarActivity (`activity_add_car.xml`) — Sell Your Car**
   - Scrollable (`ScrollView`) listing form: brand, model, year, price, description, seller name, seller phone, and a `CheckBox` (*"I agree to share my contact details with buyers"*).
   - Validates non-empty required fields, valid year range (`1950–2027`), positive price (`> 0`), phone length, and checkbox agreement using `EditText.setError(...)` and `Toast` messages.
   - Shows a confirmation `AlertDialog`, then saves the listing through `CarData` and returns to `MainActivity`, which clears the filters so the new car is visible, and refreshes in `onResume()`.

4. **AboutActivity (`activity_about.xml`) — About & Contact**
   - Shows app overview, version/course label, placeholder team member roles, and contact information.

---

## Screenshots

`screenshots/` holds five phone-resolution screens: the car list, the details
screen, the Sell Your Car form, the About screen, and the form showing the
validation errors.

## Photos and Credits

The ten sample listings show photographs of those exact models, bundled in
`app/src/main/res/drawable-nodpi/` at 800 px wide so the app needs no internet.
Every photo comes from Wikimedia Commons under a free licence, and `CREDITS.txt`
lists the author, licence and source page for each one. A listing with no photo
(for example a car from a brand the app has no picture for) falls back to the
original vector illustration in `res/drawable/ic_car_default.xml`.

## Course Concepts Used & Where

| Course Concept | Where Used |
|---|---|
| **Activities & Lifecycle (`onCreate`, `onResume`)** | `MainActivity`, `CarDetailsActivity`, `AddCarActivity`, `AboutActivity` |
| **XML Layouts (`LinearLayout`, `ConstraintLayout`, `ScrollView`)** | `activity_main.xml`, `activity_car_details.xml`, `activity_add_car.xml`, `activity_about.xml`, `item_car.xml` |
| **Material Components Theme & Resources** | `themes.xml`, `colors.xml`, `strings.xml`, custom vector & shape drawables in `res/drawable/` |
| **`RecyclerView`, `Adapter`, `ViewHolder`, `LinearLayoutManager`** | `CarAdapter.java` + `MainActivity.java` |
| **Bundled image resources (`drawable-nodpi`, JPEG)** | `res/drawable-nodpi/car_*.jpg`, shown with `scaleType="centerCrop"` in the card and on the details screen |
| **Click Listeners (`View.OnClickListener`)** | Buttons across all 4 Activities and row clicks via `CarAdapter.OnCarClickListener` |
| **Explicit `Intent` & `Serializable` Intent Extras** | Navigating between all 4 Activities; passing `Car` to `CarDetailsActivity` |
| **Implicit `Intent` (`Intent.ACTION_DIAL`)** | Launching the phone dialer in `CarDetailsActivity` |
| **`AlertDialog` & `Toast`** | Call confirmation in `CarDetailsActivity`; form validation & publish confirmation in `AddCarActivity` |
| **Input Validation & `CheckBox`** | `AddCarActivity.validateAndSubmit()` (`setError`, numeric parsing, `isChecked()`) |
| **Local Persistence (`filesDir` + `org.json`)** | `CarData.java` — 10 sample Egyptian market cars, plus the user's own listings written to `listings.json` in internal storage and reloaded on startup |

---

## Project Structure

```text
app/src/main/
├── AndroidManifest.xml
├── java/com/example/usedcars/
│   ├── MainActivity.java
│   ├── CarDetailsActivity.java
│   ├── AddCarActivity.java
│   ├── AboutActivity.java
│   ├── adapter/CarAdapter.java
│   ├── data/CarData.java
│   └── model/Car.java
└── res/
    ├── drawable/          # Car vector illustrations, launcher icon, card/input backgrounds
    ├── layout/            # activity_main, activity_car_details, activity_add_car, activity_about, item_car
    └── values/            # colors.xml, strings.xml, themes.xml
```

---

## How to Run

1. Open **Android Studio** and select **File > Open...**, then choose this project folder.
2. Wait for **Gradle Sync** to finish (requires JDK 17 and Android SDK Platform 34).
3. Select an Android Emulator (API 24 or higher, e.g., Pixel API 34) or a physical device with USB debugging enabled.
4. Click **Run** (`Shift + F10`) to build and launch the app.

### Building from Command Line
```bash
./gradlew assembleDebug
```
The debug APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.

> **Note for Windows Users:** If the project folder path contains non-ASCII/Arabic characters (e.g. `D:\موبايل ابلكيشن`), `gradle.properties` includes `android.overridePathCheck=true` for Android Studio/Gradle compatibility, or you can move the project folder to an ASCII path such as `D:\UsedCarsMarketplace` if running `gradlew.bat` from `cmd.exe`.
