package com.example.usedcars.adapter;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.usedcars.R;
import com.example.usedcars.model.Car;

import java.util.ArrayList;
import java.util.List;

/**
 * RecyclerView Adapter that binds Car objects to the card layout (item_car.xml):
 * photo on top, model line, a small specs line, the price, then the call and
 * WhatsApp actions.
 */
public class CarAdapter extends RecyclerView.Adapter<CarAdapter.CarViewHolder> {

    /**
     * Listener interface to handle item clicks inside MainActivity.
     */
    public interface OnCarClickListener {
        void onCarClick(Car car);
    }

    private List<Car> carList;
    private final OnCarClickListener listener;

    public CarAdapter(List<Car> carList, OnCarClickListener listener) {
        this.carList = new ArrayList<>(carList);
        this.listener = listener;
    }

    /**
     * Replaces the displayed list when the user searches, filters, or adds a new car.
     */
    public void updateList(List<Car> filteredList) {
        this.carList = new ArrayList<>(filteredList);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the XML layout for a single car card
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_car, parent, false);
        return new CarViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CarViewHolder holder, int position) {
        final Car car = carList.get(position);
        final Context context = holder.itemView.getContext();

        holder.ivCarPhoto.setImageResource(car.getImageResId());
        holder.tvCarTitle.setText(car.getFullName());
        holder.tvCarSpecs.setText(buildSpecsLine(context, car));
        holder.tvCarPrice.setText(context.getString(R.string.price_format, car.getFormattedPrice()));

        // Card action: call the seller through the system dialer
        holder.btnCall.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent dialIntent = new Intent(Intent.ACTION_DIAL);
                dialIntent.setData(Uri.parse("tel:" + car.getSellerPhone()));
                try {
                    context.startActivity(dialIntent);
                } catch (ActivityNotFoundException e) {
                    Toast.makeText(context, R.string.toast_no_dialer, Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Card action: WhatsApp is not wired up in this version
        holder.btnWhatsApp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(context, R.string.toast_whatsapp_soon, Toast.LENGTH_SHORT).show();
            }
        });

        // Forward card clicks to the listener (opens CarDetailsActivity)
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onCarClick(car);
                }
            }
        });
    }

    /**
     * Builds the small grey line under the model: mileage · gearbox · fuel,
     * falling back to the model year when a listing has no specs.
     */
    private static String buildSpecsLine(Context context, Car car) {
        List<String> parts = new ArrayList<>();
        if (car.getMileageKm() > 0) {
            parts.add(context.getString(R.string.km_format, car.getFormattedMileage()));
        }
        if (!TextUtils.isEmpty(car.getGearbox())) {
            parts.add(car.getGearbox());
        }
        if (!TextUtils.isEmpty(car.getFuel())) {
            parts.add(car.getFuel());
        }
        if (parts.isEmpty()) {
            parts.add(context.getString(R.string.year_format, car.getYear()));
        }
        return TextUtils.join(" · ", parts);
    }

    @Override
    public int getItemCount() {
        return carList.size();
    }

    /**
     * ViewHolder caches references to the views inside item_car.xml for smooth scrolling.
     */
    static class CarViewHolder extends RecyclerView.ViewHolder {
        final ImageView ivCarPhoto;
        final TextView tvCarTitle;
        final TextView tvCarSpecs;
        final TextView tvCarPrice;
        final Button btnCall;
        final Button btnWhatsApp;

        CarViewHolder(@NonNull View itemView) {
            super(itemView);
            ivCarPhoto = itemView.findViewById(R.id.ivCarPhoto);
            tvCarTitle = itemView.findViewById(R.id.tvCarTitle);
            tvCarSpecs = itemView.findViewById(R.id.tvCarSpecs);
            tvCarPrice = itemView.findViewById(R.id.tvCarPrice);
            btnCall = itemView.findViewById(R.id.btnCardCall);
            btnWhatsApp = itemView.findViewById(R.id.btnCardWhatsApp);
        }
    }
}
