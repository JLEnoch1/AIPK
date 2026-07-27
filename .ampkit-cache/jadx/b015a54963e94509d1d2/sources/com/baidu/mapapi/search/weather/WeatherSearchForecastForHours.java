package com.baidu.mapapi.search.weather;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class WeatherSearchForecastForHours implements Parcelable {
    public static final Parcelable.Creator<WeatherSearchForecastForHours> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f5132c;
    private String d;
    private int e;
    private int f;
    private String g;
    private int h;

    static class a implements Parcelable.Creator<WeatherSearchForecastForHours> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchForecastForHours createFromParcel(Parcel parcel) {
            return new WeatherSearchForecastForHours(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchForecastForHours[] newArray(int i) {
            return new WeatherSearchForecastForHours[i];
        }
    }

    public WeatherSearchForecastForHours() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getClouds() {
        return this.f;
    }

    public String getDataTime() {
        return this.f5131b;
    }

    public int getHourlyPrecipitation() {
        return this.h;
    }

    public String getPhenomenon() {
        return this.g;
    }

    public int getRelativeHumidity() {
        return this.f5130a;
    }

    public int getTemperature() {
        return this.e;
    }

    public String getWindDirection() {
        return this.f5132c;
    }

    public String getWindPower() {
        return this.d;
    }

    public void setClouds(int i) {
        this.f = i;
    }

    public void setDataTime(String str) {
        this.f5131b = str;
    }

    public void setHourlyPrecipitation(int i) {
        this.h = i;
    }

    public void setPhenomenon(String str) {
        this.g = str;
    }

    public void setRelativeHumidity(int i) {
        this.f5130a = i;
    }

    public void setTemperature(int i) {
        this.e = i;
    }

    public void setWindDirection(String str) {
        this.f5132c = str;
    }

    public void setWindPower(String str) {
        this.d = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f5130a);
        parcel.writeString(this.f5131b);
        parcel.writeString(this.f5132c);
        parcel.writeString(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeString(this.g);
        parcel.writeInt(this.h);
    }

    protected WeatherSearchForecastForHours(Parcel parcel) {
        this.f5130a = parcel.readInt();
        this.f5131b = parcel.readString();
        this.f5132c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.g = parcel.readString();
        this.h = parcel.readInt();
    }
}
