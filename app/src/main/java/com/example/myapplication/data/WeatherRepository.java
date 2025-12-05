package com.example.myapplication.data;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.myapplication.BuildConfig;
import com.example.myapplication.data.remote.GaodeWeatherService;
import com.example.myapplication.data.remote.model.GaodeForecastResponse;
import com.example.myapplication.data.remote.model.GaodeWeatherResponse;
import com.example.myapplication.ui.model.ForecastItem;
import com.example.myapplication.ui.model.WeatherUiState;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class WeatherRepository {
    private static final String BASE_URL = "https://restapi.amap.com/";
    private final GaodeWeatherService service;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final MutableLiveData<WeatherUiState> liveData = new MutableLiveData<>();

    public WeatherRepository() {
        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BASIC);
        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(loggingInterceptor)
                .build();
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .client(client)
                .build();
        service = retrofit.create(GaodeWeatherService.class);
    }

    public LiveData<WeatherUiState> getWeather(String cityCode) {
        liveData.postValue(WeatherUiState.loading());
        fetchCurrent(cityCode);
        return liveData;
    }

    private void fetchCurrent(String cityCode) {
        service.getCurrentWeather(cityCode, "base", BuildConfig.GAODE_API_KEY)
                .enqueue(new Callback<GaodeWeatherResponse>() {
                    @Override
                    public void onResponse(@NonNull Call<GaodeWeatherResponse> call, @NonNull Response<GaodeWeatherResponse> response) {
                        GaodeWeatherResponse body = response.body();
                        if (body == null || body.lives == null || body.lives.length == 0) {
                            liveData.postValue(WeatherUiState.error("当前天气数据为空"));
                            return;
                        }
                        GaodeWeatherResponse.Live live = body.lives[0];
                        fetchForecast(cityCode, live);
                    }

                    @Override
                    public void onFailure(@NonNull Call<GaodeWeatherResponse> call, @NonNull Throwable t) {
                        liveData.postValue(WeatherUiState.error("当前天气请求失败: " + t.getMessage()));
                    }
                });
    }

    private void fetchForecast(String cityCode, GaodeWeatherResponse.Live current) {
        service.getForecast(cityCode, "all", BuildConfig.GAODE_API_KEY)
                .enqueue(new Callback<GaodeForecastResponse>() {
                    @Override
                    public void onResponse(@NonNull Call<GaodeForecastResponse> call, @NonNull Response<GaodeForecastResponse> response) {
                        GaodeForecastResponse body = response.body();
                        List<ForecastItem> items = new ArrayList<>();
                        if (body != null && body.forecasts != null && body.forecasts.length > 0) {
                            GaodeForecastResponse.Forecast forecast = body.forecasts[0];
                            if (forecast.casts != null) {
                                for (GaodeForecastResponse.Cast cast : forecast.casts) {
                                    items.add(new ForecastItem(
                                            cast.date,
                                            cast.dayWeather,
                                            cast.dayTemp,
                                            cast.nightTemp
                                    ));
                                }
                            }
                        }
                        liveData.postValue(WeatherUiState.success(current, items));
                    }

                    @Override
                    public void onFailure(@NonNull Call<GaodeForecastResponse> call, @NonNull Throwable t) {
                        liveData.postValue(WeatherUiState.error("未来天气请求失败: " + t.getMessage()));
                    }
                });
    }
}

