package com.baidu.mapapi.search.bean.result.weather;

import com.baidu.mapapi.search.weather.WeatherSearchLocation;

/* JADX INFO: loaded from: classes.dex */
public class WeatherSearchLocationBean {
    private String city;
    private String country;
    private String districtID;
    private String districtName;
    private String province;

    public WeatherSearchLocationBean(WeatherSearchLocation weatherSearchLocation) {
        if (weatherSearchLocation == null) {
            return;
        }
        this.country = weatherSearchLocation.getCountry();
        this.province = weatherSearchLocation.getProvince();
        this.city = weatherSearchLocation.getCity();
        this.districtName = weatherSearchLocation.getDistrictName();
        this.districtID = weatherSearchLocation.getDistrictID();
    }
}
