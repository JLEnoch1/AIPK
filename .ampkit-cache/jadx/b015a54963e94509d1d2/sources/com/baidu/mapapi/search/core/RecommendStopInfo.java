package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public class RecommendStopInfo implements Parcelable {
    public static final Parcelable.Creator<RecommendStopInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LatLng f4989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f4990c;
    private String d;
    private String e;

    static class a implements Parcelable.Creator<RecommendStopInfo> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendStopInfo createFromParcel(Parcel parcel) {
            return new RecommendStopInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RecommendStopInfo[] newArray(int i) {
            return new RecommendStopInfo[i];
        }
    }

    public RecommendStopInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAddress() {
        return this.e;
    }

    public double getDistance() {
        return this.f4990c;
    }

    public String getId() {
        return this.d;
    }

    public LatLng getLocation() {
        return this.f4989b;
    }

    public String getName() {
        return this.f4988a;
    }

    public void setAddress(String str) {
        this.e = str;
    }

    public void setDistance(double d) {
        this.f4990c = d;
    }

    public void setId(String str) {
        this.d = str;
    }

    public void setLocation(LatLng latLng) {
        this.f4989b = latLng;
    }

    public void setName(String str) {
        this.f4988a = str;
    }

    public String toString() {
        return "RecommendStopInfo{mName='" + this.f4988a + "', mLocation=" + this.f4989b + ", mDistance=" + this.f4990c + ", mId='" + this.d + "', mAddress='" + this.e + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f4988a);
        parcel.writeParcelable(this.f4989b, i);
        parcel.writeDouble(this.f4990c);
        parcel.writeString(this.e);
        parcel.writeString(this.d);
    }

    protected RecommendStopInfo(Parcel parcel) {
        this.f4988a = parcel.readString();
        this.f4989b = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
        this.f4990c = parcel.readDouble();
        this.e = parcel.readString();
        this.d = parcel.readString();
    }
}
