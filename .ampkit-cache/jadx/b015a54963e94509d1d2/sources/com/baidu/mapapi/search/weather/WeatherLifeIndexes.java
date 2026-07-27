package com.baidu.mapapi.search.weather;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class WeatherLifeIndexes implements Parcelable {
    public static final Parcelable.Creator<WeatherLifeIndexes> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f5122c;

    static class a implements Parcelable.Creator<WeatherLifeIndexes> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherLifeIndexes createFromParcel(Parcel parcel) {
            return new WeatherLifeIndexes(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public WeatherLifeIndexes[] newArray(int i) {
            return new WeatherLifeIndexes[i];
        }
    }

    public WeatherLifeIndexes() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBrief() {
        return this.f5121b;
    }

    public String getDetail() {
        return this.f5122c;
    }

    public String getName() {
        return this.f5120a;
    }

    public void setBrief(String str) {
        this.f5121b = str;
    }

    public void setDetail(String str) {
        this.f5122c = str;
    }

    public void setName(String str) {
        this.f5120a = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(getName());
        parcel.writeString(getBrief());
        parcel.writeString(getDetail());
    }

    protected WeatherLifeIndexes(Parcel parcel) {
        setName(parcel.readString());
        setBrief(parcel.readString());
        setDetail(parcel.readString());
    }
}
