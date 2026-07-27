package com.baidu.mapapi.search.weather;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class WeatherSearchForecasts implements Parcelable {
    public static final Parcelable.Creator<WeatherSearchForecasts> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5135c;
    private int d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private int k;

    static class a implements Parcelable.Creator<WeatherSearchForecasts> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchForecasts createFromParcel(Parcel parcel) {
            return new WeatherSearchForecasts(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchForecasts[] newArray(int i) {
            return new WeatherSearchForecasts[i];
        }
    }

    public WeatherSearchForecasts() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAirQualityIndex() {
        return this.k;
    }

    public String getDate() {
        return this.f5133a;
    }

    public int getHighestTemp() {
        return this.d;
    }

    public int getLowestTemp() {
        return this.f5135c;
    }

    public String getPhenomenonDay() {
        return this.i;
    }

    public String getPhenomenonNight() {
        return this.j;
    }

    public String getWeek() {
        return this.f5134b;
    }

    public String getWindDirectionDay() {
        return this.g;
    }

    public String getWindDirectionNight() {
        return this.h;
    }

    public String getWindPowerDay() {
        return this.e;
    }

    public String getWindPowerNight() {
        return this.f;
    }

    public void setAirQualityIndex(int i) {
        this.k = i;
    }

    public void setDate(String str) {
        this.f5133a = str;
    }

    public void setHighestTemp(int i) {
        this.d = i;
    }

    public void setLowestTemp(int i) {
        this.f5135c = i;
    }

    public void setPhenomenonDay(String str) {
        this.i = str;
    }

    public void setPhenomenonNight(String str) {
        this.j = str;
    }

    public void setWeek(String str) {
        this.f5134b = str;
    }

    public void setWindDirectionDay(String str) {
        this.g = str;
    }

    public void setWindDirectionNight(String str) {
        this.h = str;
    }

    public void setWindPowerDay(String str) {
        this.e = str;
    }

    public void setWindPowerNight(String str) {
        this.f = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f5133a);
        parcel.writeString(this.f5134b);
        parcel.writeInt(this.f5135c);
        parcel.writeInt(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
    }

    protected WeatherSearchForecasts(Parcel parcel) {
        this.f5133a = parcel.readString();
        this.f5134b = parcel.readString();
        this.f5135c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.j = parcel.readString();
    }
}
