package com.example.myapplication.ui.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.myapplication.data.remote.model.GaodeWeatherResponse;

import java.util.Collections;
import java.util.List;

public class WeatherUiState {
    public enum Status { LOADING, SUCCESS, ERROR }

    public final Status status;
    @Nullable
    public final GaodeWeatherResponse.Live current;
    public final List<ForecastItem> forecast;
    @Nullable
    public final String errorMessage;

    private WeatherUiState(Status status, @Nullable GaodeWeatherResponse.Live current,
                           List<ForecastItem> forecast, @Nullable String errorMessage) {
        this.status = status;
        this.current = current;
        this.forecast = forecast;
        this.errorMessage = errorMessage;
    }

    public static WeatherUiState loading() {
        return new WeatherUiState(Status.LOADING, null, Collections.emptyList(), null);
    }

    public static WeatherUiState success(GaodeWeatherResponse.Live current, List<ForecastItem> forecast) {
        return new WeatherUiState(Status.SUCCESS, current, forecast, null);
    }

    public static WeatherUiState error(@NonNull String message) {
        return new WeatherUiState(Status.ERROR, null, Collections.emptyList(), message);
    }
}

