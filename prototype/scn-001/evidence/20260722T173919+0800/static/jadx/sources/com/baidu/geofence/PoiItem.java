package com.baidu.geofence;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class PoiItem implements Parcelable {
    public static final Parcelable.Creator<PoiItem> CREATOR = new Parcelable.Creator<PoiItem>() { // from class: com.baidu.geofence.PoiItem.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiItem createFromParcel(Parcel parcel) {
            return new PoiItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiItem[] newArray(int i) {
            return new PoiItem[0];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f3789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f3790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f3791c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;

    public PoiItem() {
    }

    private PoiItem(Parcel parcel) {
        this.f3791c = parcel.readString();
        this.k = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.i = parcel.readString();
        this.f = parcel.readString();
        this.j = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readString();
        this.f3789a = parcel.readDouble();
        this.f3790b = parcel.readDouble();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAdName() {
        return this.j;
    }

    public String getAddress() {
        return this.f;
    }

    public String getCity() {
        return this.i;
    }

    public double getLatitude() {
        return this.f3789a;
    }

    public double getLongitude() {
        return this.f3790b;
    }

    public String getPoiId() {
        return this.f3791c;
    }

    public String getPoiName() {
        return this.k;
    }

    public String getPoiType() {
        return this.d;
    }

    public String getPoiTypeCode() {
        return this.e;
    }

    public String getProvince() {
        return this.h;
    }

    public String getTel() {
        return this.g;
    }

    public void setAdName(String str) {
        this.j = str;
    }

    public void setAddress(String str) {
        this.f = str;
    }

    public void setCity(String str) {
        this.i = str;
    }

    public void setLatitude(double d) {
        this.f3789a = d;
    }

    public void setLongitude(double d) {
        this.f3790b = d;
    }

    public void setPoiId(String str) {
        this.f3791c = str;
    }

    public void setPoiName(String str) {
        this.k = str;
    }

    public void setPoiType(String str) {
        this.d = str;
    }

    public void setPoiTypeCode(String str) {
        this.e = str;
    }

    public void setProvince(String str) {
        this.h = str;
    }

    public void setTel(String str) {
        this.g = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f3791c);
        parcel.writeString(this.k);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.i);
        parcel.writeString(this.f);
        parcel.writeString(this.j);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeDouble(this.f3789a);
        parcel.writeDouble(this.f3790b);
    }
}
