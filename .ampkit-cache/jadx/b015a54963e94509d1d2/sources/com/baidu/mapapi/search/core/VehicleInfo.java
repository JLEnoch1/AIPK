package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class VehicleInfo implements Parcelable {
    public static final Parcelable.Creator<VehicleInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f5013c;
    private int d;
    private int e;
    private String f;
    private String g;
    private String h;
    private String i;

    static class a implements Parcelable.Creator<VehicleInfo> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public VehicleInfo createFromParcel(Parcel parcel) {
            return new VehicleInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public VehicleInfo[] newArray(int i) {
            return new VehicleInfo[i];
        }
    }

    public VehicleInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getDirectText() {
        return this.i;
    }

    public String getEndTime() {
        return this.g;
    }

    public String getHeadWay() {
        return this.h;
    }

    public int getPassStationNum() {
        return this.f5012b;
    }

    public String getStartTime() {
        return this.f;
    }

    public String getTitle() {
        return this.f5013c;
    }

    public int getTotalPrice() {
        return this.e;
    }

    public String getUid() {
        return this.f5011a;
    }

    public int getZonePrice() {
        return this.d;
    }

    public void setDirectText(String str) {
        this.i = str;
    }

    public void setEndTime(String str) {
        this.g = str;
    }

    public void setHeadWay(String str) {
        this.h = str;
    }

    public void setPassStationNum(int i) {
        this.f5012b = i;
    }

    public void setStartTime(String str) {
        this.f = str;
    }

    public void setTitle(String str) {
        this.f5013c = str;
    }

    public void setTotalPrice(int i) {
        this.e = i;
    }

    public void setUid(String str) {
        this.f5011a = str;
    }

    public void setZonePrice(int i) {
        this.d = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f5011a);
        parcel.writeInt(this.f5012b);
        parcel.writeString(this.f5013c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
    }

    protected VehicleInfo(Parcel parcel) {
        this.f5011a = parcel.readString();
        this.f5012b = parcel.readInt();
        this.f5013c = parcel.readString();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readString();
        this.i = parcel.readString();
    }
}
