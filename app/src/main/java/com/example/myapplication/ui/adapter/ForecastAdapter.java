package com.example.myapplication.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.ui.model.ForecastItem;

public class ForecastAdapter extends ListAdapter<ForecastItem, ForecastAdapter.ForecastViewHolder> {

    public ForecastAdapter() {
        super(DIFF_CALLBACK);
    }

    private static final DiffUtil.ItemCallback<ForecastItem> DIFF_CALLBACK = new DiffUtil.ItemCallback<ForecastItem>() {
        @Override
        public boolean areItemsTheSame(@NonNull ForecastItem oldItem, @NonNull ForecastItem newItem) {
            return oldItem.date.equals(newItem.date);
        }

        @Override
        public boolean areContentsTheSame(@NonNull ForecastItem oldItem, @NonNull ForecastItem newItem) {
            return oldItem.weather.equals(newItem.weather)
                    && oldItem.highTemp.equals(newItem.highTemp)
                    && oldItem.lowTemp.equals(newItem.lowTemp);
        }
    };

    @NonNull
    @Override
    public ForecastViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_forecast, parent, false);
        return new ForecastViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ForecastViewHolder holder, int position) {
        ForecastItem item = getItem(position);
        holder.dateText.setText(item.date);
        holder.weatherText.setText(item.weather);
        holder.tempText.setText(item.highTemp + "° / " + item.lowTemp + "°");
    }

    static class ForecastViewHolder extends RecyclerView.ViewHolder {
        final TextView dateText;
        final TextView weatherText;
        final TextView tempText;

        ForecastViewHolder(@NonNull View itemView) {
            super(itemView);
            dateText = itemView.findViewById(R.id.item_date);
            weatherText = itemView.findViewById(R.id.item_weather);
            tempText = itemView.findViewById(R.id.item_temp);
        }
    }
}

