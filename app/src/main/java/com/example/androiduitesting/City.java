package com.example.androiduitesting;

public class City {

    private final String cityName;
    private final String provinceName;

    City(String cityName, String provinceName) {
        this.cityName = cityName;
        this.provinceName = provinceName;
    }

    String getCityName() {
        return cityName;
    }

    String getProvinceName() {
        return provinceName;
    }
}
