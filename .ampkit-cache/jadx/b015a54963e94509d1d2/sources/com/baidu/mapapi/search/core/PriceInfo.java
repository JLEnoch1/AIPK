package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class PriceInfo implements Parcelable {
    public static final Parcelable.Creator<PriceInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f4985b;

    static class a implements Parcelable.Creator<PriceInfo> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PriceInfo createFromParcel(Parcel parcel) {
            return new PriceInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PriceInfo[] newArray(int i) {
            return new PriceInfo[i];
        }
    }

    public PriceInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double getTicketPrice() {
        return this.f4985b;
    }

    public int getTicketType() {
        return this.f4984a;
    }

    public void setTicketPrice(double d) {
        this.f4985b = d;
    }

    public void setTicketType(int i) {
        this.f4984a = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f4984a);
        parcel.writeDouble(this.f4985b);
    }

    protected PriceInfo(Parcel parcel) {
        this.f4984a = parcel.readInt();
        this.f4985b = parcel.readDouble();
    }
}
