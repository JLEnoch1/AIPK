package com.baidu.mapapi.search.weather;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class WeatherSearchLocation implements Parcelable {
    public static final Parcelable.Creator<WeatherSearchLocation> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f5138c;
    private String d;
    private String e;

    static class a implements Parcelable.Creator<WeatherSearchLocation> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchLocation createFromParcel(Parcel parcel) {
            return new WeatherSearchLocation(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchLocation[] newArray(int i) {
            return new WeatherSearchLocation[i];
        }
    }

    public WeatherSearchLocation() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCity() {
        return this.f5138c;
    }

    public String getCountry() {
        return this.f5136a;
    }

    public String getDistrictID() {
        return this.e;
    }

    public String getDistrictName() {
        return this.d;
    }

    public String getProvince() {
        return this.f5137b;
    }

    public void setCity(String str) {
        this.f5138c = str;
    }

    public void setCountry(String str) {
        this.f5136a = str;
    }

    public void setDistrictID(String str) {
        this.e = str;
    }

    public void setDistrictName(String str) {
        this.d = str;
    }

    public void setProvince(String str) {
        this.f5137b = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f5136a);
        parcel.writeString(this.f5137b);
        parcel.writeString(this.f5138c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
    }

    protected WeatherSearchLocation(Parcel parcel) {
        this.f5136a = parcel.readString();
        this.f5137b = parcel.readString();
        this.f5138c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
    }
}
