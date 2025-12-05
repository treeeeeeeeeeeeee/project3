package com.example.myapplication.data.remote.model;

import com.google.gson.annotations.SerializedName;

public class GaodeWeatherResponse {
    @SerializedName("status")
    public String status;
    @SerializedName("info")
    public String info;
    @SerializedName("count")
    public String count;
    @SerializedName("lives")
    public Live[] lives;

    public static class Live {
        @SerializedName("province")
        public String province;
        @SerializedName("city")
        public String city;
        @SerializedName("adcode")
        public String adCode;
        @SerializedName("weather")
        public String weather;
        @SerializedName("temperature")
        public String temperature;
        @SerializedName("winddirection")
        public String windDirection;
        @SerializedName("windpower")
        public String windPower;
        @SerializedName("humidity")
        public String humidity;
        @SerializedName("reporttime")
        public String reportTime;
    }
}

