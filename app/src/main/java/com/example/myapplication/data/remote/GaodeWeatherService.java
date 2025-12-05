package com.example.myapplication.data.remote;

import com.example.myapplication.data.remote.model.GaodeForecastResponse;
import com.example.myapplication.data.remote.model.GaodeWeatherResponse;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface GaodeWeatherService {
    @GET("v3/weather/weatherInfo")
    Call<GaodeWeatherResponse> getCurrentWeather(
            @Query("city") String cityAdCode,
            @Query("extensions") String extensions,
            @Query("key") String apiKey
    );

    @GET("v3/weather/weatherInfo")
    Call<GaodeForecastResponse> getForecast(
            @Query("city") String cityAdCode,
            @Query("extensions") String extensions,
            @Query("key") String apiKey
    );
}

