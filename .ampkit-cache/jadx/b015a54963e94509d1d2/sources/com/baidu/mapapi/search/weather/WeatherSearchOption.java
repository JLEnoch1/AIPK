package com.baidu.mapapi.search.weather;

import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.base.LanguageType;

/* JADX INFO: loaded from: classes.dex */
public class WeatherSearchOption {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LatLng f5141c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeatherServerType f5139a = WeatherServerType.WEATHER_SERVER_TYPE_DEFAULT;
    private WeatherDataType d = WeatherDataType.WEATHER_DATA_TYPE_REAL_TIME;
    private LanguageType e = LanguageType.LanguageTypeChinese;

    public WeatherSearchOption districtID(String str) {
        this.f5140b = str;
        return this;
    }

    public WeatherDataType getDataType() {
        return this.d;
    }

    public String getDistrictID() {
        return this.f5140b;
    }

    public LanguageType getLanguageType() {
        return this.e;
    }

    public LatLng getLocation() {
        return this.f5141c;
    }

    public WeatherServerType getServerType() {
        return this.f5139a;
    }

    public WeatherSearchOption languageType(LanguageType languageType) {
        this.e = languageType;
        return this;
    }

    public WeatherSearchOption location(LatLng latLng) {
        this.f5141c = latLng;
        return this;
    }

    public WeatherSearchOption serverType(WeatherServerType weatherServerType) {
        this.f5139a = weatherServerType;
        return this;
    }

    public WeatherSearchOption weatherDataType(WeatherDataType weatherDataType) {
        this.d = weatherDataType;
        return this;
    }
}
