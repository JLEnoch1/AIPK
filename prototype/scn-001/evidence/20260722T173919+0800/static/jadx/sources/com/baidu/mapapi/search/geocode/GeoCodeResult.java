package com.baidu.mapapi.search.geocode;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.search.core.SearchResult;

/* JADX INFO: loaded from: classes.dex */
public class GeoCodeResult extends SearchResult {
    public static final Parcelable.Creator<GeoCodeResult> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLng f5018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5020c;
    private int d;
    private String e;

    static class a implements Parcelable.Creator<GeoCodeResult> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GeoCodeResult createFromParcel(Parcel parcel) {
            return new GeoCodeResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GeoCodeResult[] newArray(int i) {
            return new GeoCodeResult[i];
        }
    }

    public GeoCodeResult() {
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Deprecated
    public String getAddress() {
        return this.f5019b;
    }

    public int getConfidence() {
        return this.d;
    }

    public String getLevel() {
        return this.e;
    }

    public LatLng getLocation() {
        return this.f5018a;
    }

    public int getPrecise() {
        return this.f5020c;
    }

    @Deprecated
    public void setAddress(String str) {
        this.f5019b = str;
    }

    public void setConfidence(int i) {
        this.d = i;
    }

    public void setLevel(String str) {
        this.e = str;
    }

    public void setLocation(LatLng latLng) {
        this.f5018a = latLng;
    }

    public void setPrecise(int i) {
        this.f5020c = i;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("GeoCodeResult: \n");
        stringBuffer.append("location = ");
        stringBuffer.append(this.f5018a);
        stringBuffer.append("; precise = ");
        stringBuffer.append(this.f5020c);
        stringBuffer.append("; confidence = ");
        stringBuffer.append(this.d);
        stringBuffer.append("; level = ");
        stringBuffer.append(this.e);
        return stringBuffer.toString();
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.f5018a);
        parcel.writeString(this.f5019b);
        parcel.writeInt(this.f5020c);
        parcel.writeInt(this.d);
        parcel.writeString(this.e);
    }

    protected GeoCodeResult(Parcel parcel) {
        this.f5018a = (LatLng) parcel.readValue(LatLng.class.getClassLoader());
        this.f5019b = parcel.readString();
        this.f5020c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readString();
    }
}
