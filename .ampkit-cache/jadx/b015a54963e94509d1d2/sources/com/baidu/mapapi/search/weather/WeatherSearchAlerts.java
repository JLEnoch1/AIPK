package com.baidu.mapapi.search.weather;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class WeatherSearchAlerts implements Parcelable {
    public static final Parcelable.Creator<WeatherSearchAlerts> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f5129c;
    private String d;

    static class a implements Parcelable.Creator<WeatherSearchAlerts> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchAlerts createFromParcel(Parcel parcel) {
            return new WeatherSearchAlerts(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherSearchAlerts[] newArray(int i) {
            return new WeatherSearchAlerts[i];
        }
    }

    public WeatherSearchAlerts() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDesc() {
        return this.d;
    }

    public String getLevel() {
        return this.f5128b;
    }

    public String getTitle() {
        return this.f5129c;
    }

    public String getType() {
        return this.f5127a;
    }

    public void setDesc(String str) {
        this.d = str;
    }

    public void setLevel(String str) {
        this.f5128b = str;
    }

    public void setTitle(String str) {
        this.f5129c = str;
    }

    public void setType(String str) {
        this.f5127a = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f5127a);
        parcel.writeString(this.f5128b);
        parcel.writeString(this.f5129c);
        parcel.writeString(this.d);
    }

    protected WeatherSearchAlerts(Parcel parcel) {
        this.f5127a = parcel.readString();
        this.f5128b = parcel.readString();
        this.f5129c = parcel.readString();
        this.d = parcel.readString();
    }
}
