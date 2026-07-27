package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RouteStep implements Parcelable {
    public static final Parcelable.Creator<RouteStep> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f4999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f5000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f5001c;
    int d;
    protected List<LatLng> mWayPoints;

    static class a implements Parcelable.Creator<RouteStep> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RouteStep createFromParcel(Parcel parcel) {
            return new RouteStep(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RouteStep[] newArray(int i) {
            return new RouteStep[i];
        }
    }

    protected RouteStep() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getDistance() {
        return this.f4999a;
    }

    public int getDuration() {
        return this.f5000b;
    }

    public String getName() {
        return this.f5001c;
    }

    public int getTransType() {
        return this.d;
    }

    public List<LatLng> getWayPoints() {
        return this.mWayPoints;
    }

    public void setDistance(int i) {
        this.f4999a = i;
    }

    public void setDuration(int i) {
        this.f5000b = i;
    }

    public void setName(String str) {
        this.f5001c = str;
    }

    public void setTransType(int i) {
        this.d = i;
    }

    public void setWayPoints(List<LatLng> list) {
        this.mWayPoints = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f4999a);
        parcel.writeInt(this.f5000b);
        parcel.writeInt(this.d);
        parcel.writeString(this.f5001c);
        parcel.writeList(this.mWayPoints);
    }

    protected RouteStep(Parcel parcel) {
        this.f4999a = parcel.readInt();
        this.f5000b = parcel.readInt();
        this.d = parcel.readInt();
        this.f5001c = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.mWayPoints = arrayList;
        parcel.readList(arrayList, LatLng.class.getClassLoader());
        if (this.mWayPoints.size() == 0) {
            this.mWayPoints = null;
        }
    }
}
