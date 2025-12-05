package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.example.myapplication.ui.WeatherViewModel;
import com.example.myapplication.ui.adapter.ForecastAdapter;
import com.example.myapplication.ui.model.WeatherUiState;

public class MainActivity extends AppCompatActivity {

    private WeatherViewModel viewModel;
    private ForecastAdapter adapter;
    private TextView cityText;
    private TextView weatherText;
    private TextView tempText;
    private SwipeRefreshLayout swipeRefreshLayout;
    private ProgressBar progressBar;
    private static final String DEFAULT_CITY = "440100"; // 广州

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        viewModel = new ViewModelProvider(this).get(WeatherViewModel.class);
        cityText = findViewById(R.id.city_text);
        weatherText = findViewById(R.id.weather_text);
        tempText = findViewById(R.id.temp_text);
        swipeRefreshLayout = findViewById(R.id.swipe_refresh);
        progressBar = findViewById(R.id.progress_bar);
        RecyclerView recyclerView = findViewById(R.id.forecast_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ForecastAdapter();
        recyclerView.setAdapter(adapter);

        swipeRefreshLayout.setOnRefreshListener(this::loadWeather);
        loadWeather();
    }

    private void loadWeather() {
        viewModel.loadWeather(DEFAULT_CITY).observe(this, this::renderState);
    }

    private void renderState(WeatherUiState state) {
        swipeRefreshLayout.setRefreshing(state.status == WeatherUiState.Status.LOADING);
        progressBar.setVisibility(state.status == WeatherUiState.Status.LOADING ? View.VISIBLE : View.GONE);
        if (state.status == WeatherUiState.Status.SUCCESS && state.current != null) {
            cityText.setText(state.current.city);
            weatherText.setText(state.current.weather);
            tempText.setText(state.current.temperature + "°");
            adapter.submitList(state.forecast);
        } else if (state.status == WeatherUiState.Status.ERROR) {
            Toast.makeText(this, state.errorMessage, Toast.LENGTH_SHORT).show();
        }
    }
}