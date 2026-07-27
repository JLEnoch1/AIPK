package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class TransitBaseInfo implements Parcelable {
    public static final Parcelable.Creator<TransitBaseInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f5007c;
    private String d;
    private String e;

    static class a implements Parcelable.Creator<TransitBaseInfo> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransitBaseInfo createFromParcel(Parcel parcel) {
            return new TransitBaseInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransitBaseInfo[] newArray(int i) {
            return new TransitBaseInfo[i];
        }
    }

    public TransitBaseInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getArriveStation() {
        return this.f5007c;
    }

    public String getArriveTime() {
        return this.e;
    }

    public String getDepartureStation() {
        return this.f5006b;
    }

    public String getDepartureTime() {
        return this.d;
    }

    public String getName() {
        return this.f5005a;
    }

    public void setArriveStation(String str) {
        this.f5007c = str;
    }

    public void setArriveTime(String str) {
        this.e = str;
    }

    public void setDepartureStation(String str) {
        this.f5006b = str;
    }

    public void setDepartureTime(String str) {
        this.d = str;
    }

    public void setName(String str) {
        this.f5005a = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f5005a);
        parcel.writeString(this.f5006b);
        parcel.writeString(this.f5007c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
    }

    protected TransitBaseInfo(Parcel parcel) {
        this.f5005a = parcel.readString();
        this.f5006b = parcel.readString();
        this.f5007c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
    }
}
