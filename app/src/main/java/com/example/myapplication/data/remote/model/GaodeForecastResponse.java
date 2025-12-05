package com.example.myapplication.data.remote.model;

import com.google.gson.annotations.SerializedName;

public class GaodeForecastResponse {
    @SerializedName("status")
    public String status;
    @SerializedName("info")
    public String info;
    @SerializedName("count")
    public String count;
    @SerializedName("forecasts")
    public Forecast[] forecasts;

    public static class Forecast {
        @SerializedName("city")
        public String city;
        @SerializedName("adcode")
        public String adCode;
        @SerializedName("province")
        public String province;
        @SerializedName("reporttime")
        public String reportTime;
        @SerializedName("casts")
        public Cast[] casts;
    }

    public static class Cast {
        @SerializedName("date")
        public String date;
        @SerializedName("week")
        public String week;
        @SerializedName("dayweather")
        public String dayWeather;
        @SerializedName("nightweather")
        public String nightWeather;
        @SerializedName("daytemp")
        public String dayTemp;
        @SerializedName("nighttemp")
        public String nightTemp;
        @SerializedName("daywind")
        public String dayWind;
        @SerializedName("nightwind")
        public String nightWind;
        @SerializedName("daypower")
        public String dayPower;
        @SerializedName("nightpower")
        public String nightPower;
    }
}

