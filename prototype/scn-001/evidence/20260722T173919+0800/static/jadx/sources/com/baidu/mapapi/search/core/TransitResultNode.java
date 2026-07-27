package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public class TransitResultNode implements Parcelable {
    public static final Parcelable.Creator<TransitResultNode> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LatLng f5010c;
    private String d;

    static class a implements Parcelable.Creator<TransitResultNode> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransitResultNode createFromParcel(Parcel parcel) {
            return new TransitResultNode(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransitResultNode[] newArray(int i) {
            return new TransitResultNode[i];
        }
    }

    public TransitResultNode(int i, String str, LatLng latLng, String str2) {
        this.f5008a = i;
        this.f5009b = str;
        this.f5010c = latLng;
        this.d = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCityId() {
        return this.f5008a;
    }

    public String getCityName() {
        return this.f5009b;
    }

    public LatLng getLocation() {
        return this.f5010c;
    }

    public String getSearchWord() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f5008a);
        parcel.writeString(this.f5009b);
        parcel.writeValue(this.f5010c);
        parcel.writeString(this.d);
    }

    protected TransitResultNode(Parcel parcel) {
        this.f5009b = null;
        this.f5010c = null;
        this.d = null;
        this.f5008a = parcel.readInt();
        this.f5009b = parcel.readString();
        this.f5010c = (LatLng) parcel.readValue(LatLng.class.getClassLoader());
        this.d = parcel.readString();
    }
}
