package com.baidu.geofence.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class DPoint implements Parcelable {
    public static final Parcelable.Creator<DPoint> CREATOR = new Parcelable.Creator<DPoint>() { // from class: com.baidu.geofence.model.DPoint.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DPoint createFromParcel(Parcel parcel) {
            return new DPoint(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DPoint[] newArray(int i) {
            return new DPoint[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f3810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f3811b;

    public DPoint(double d, double d2) {
        this.f3810a = d;
        this.f3811b = d2;
    }

    private DPoint(Parcel parcel) {
        this.f3810a = parcel.readDouble();
        this.f3811b = parcel.readDouble();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double getLatitude() {
        return this.f3810a;
    }

    public double getLongitude() {
        return this.f3811b;
    }

    public void setLatitude(double d) {
        this.f3810a = d;
    }

    public void setLongitude(double d) {
        this.f3811b = d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(this.f3810a);
        parcel.writeDouble(this.f3811b);
    }
}
