package com.example.myapplication.ui.model;

public class ForecastItem {
    public final String date;
    public final String weather;
    public final String highTemp;
    public final String lowTemp;

    public ForecastItem(String date, String weather, String highTemp, String lowTemp) {
        this.date = date;
        this.weather = weather;
        this.highTemp = highTemp;
        this.lowTemp = lowTemp;
    }
}

