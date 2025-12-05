package com.example.myapplication.ui;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.example.myapplication.data.WeatherRepository;
import com.example.myapplication.ui.model.WeatherUiState;

public class WeatherViewModel extends ViewModel {
    private final WeatherRepository repository = new WeatherRepository();

    public LiveData<WeatherUiState> loadWeather(String cityCode) {
        return repository.getWeather(cityCode);
    }
}

