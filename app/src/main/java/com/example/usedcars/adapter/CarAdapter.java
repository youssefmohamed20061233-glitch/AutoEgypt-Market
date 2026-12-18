package com.example.usedcars.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.usedcars.R;
import com.example.usedcars.model.Car;

import java.util.ArrayList;
import java.util.List;

/**
 * RecyclerView Adapter that binds Car objects to item_car.xml cards.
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
        // Inflate the XML layout for a single car row
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_car, parent, false);
        return new CarViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CarViewHolder holder, int position) {
        Car car = carList.get(position);

        // Populate views with the current car's data
        holder.ivCarPhoto.setImageResource(car.getImageResId());
        holder.tvCarTitle.setText(car.getFullName());
        holder.tvCarYear.setText(holder.itemView.getContext().getString(R.string.year_format, car.getYear()));
        holder.tvCarPrice.setText(car.getFormattedPrice());

        // Forward row clicks to the listener (opens CarDetailsActivity)
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onCarClick(car);
                }
            }
        });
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
        final TextView tvCarYear;
        final TextView tvCarPrice;

        CarViewHolder(@NonNull View itemView) {
            super(itemView);
            ivCarPhoto = itemView.findViewById(R.id.ivCarPhoto);
            tvCarTitle = itemView.findViewById(R.id.tvCarTitle);
            tvCarYear = itemView.findViewById(R.id.tvCarYear);
            tvCarPrice = itemView.findViewById(R.id.tvCarPrice);
        }
    }
}
