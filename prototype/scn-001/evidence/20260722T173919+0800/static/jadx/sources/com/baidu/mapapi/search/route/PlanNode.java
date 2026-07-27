package com.baidu.mapapi.search.route;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public class PlanNode implements Parcelable {
    public static final Parcelable.Creator<PlanNode> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLng f5092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f5094c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;

    static class a implements Parcelable.Creator<PlanNode> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlanNode createFromParcel(Parcel parcel) {
            return new PlanNode(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlanNode[] newArray(int i) {
            return new PlanNode[i];
        }
    }

    PlanNode(LatLng latLng, String str, String str2, String str3) {
        this.f5093b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.f5092a = latLng;
        this.d = str;
        this.f5094c = str2;
        if (str2 != null) {
            this.f5093b = str2;
        }
        if (str != null) {
            this.f5093b = str;
        }
        this.e = str3;
    }

    public static PlanNode withCityCodeAndLocation(String str, LatLng latLng) {
        return new PlanNode(latLng, null, str, null);
    }

    public static PlanNode withCityCodeAndPlaceName(int i, String str) {
        return new PlanNode(null, null, String.valueOf(i), str);
    }

    public static PlanNode withCityCodeAndPlaceNameAndPoiId(int i, String str, String str2) {
        return new PlanNode(null, null, String.valueOf(i), str, str2);
    }

    public static PlanNode withCityNameAndPlaceName(String str, String str2) {
        return new PlanNode(null, str, null, str2);
    }

    public static PlanNode withCityNameAndPlaceNameAndPoiId(String str, String str2, String str3) {
        return new PlanNode(null, str, null, str2, str3);
    }

    public static PlanNode withLocation(LatLng latLng) {
        return new PlanNode(latLng, null, null, null);
    }

    public static PlanNode withLocationAndFloorAndBid(LatLng latLng, String str, String str2) {
        return new PlanNode(latLng, null, null, null, str, str2);
    }

    public static PlanNode withLocationAndPoiId(LatLng latLng, String str) {
        return new PlanNode(latLng, null, null, null, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBid() {
        return this.g;
    }

    public String getCity() {
        return this.f5093b;
    }

    public String getCityCode() {
        return this.f5094c;
    }

    public String getCityName() {
        return this.d;
    }

    public String getFloor() {
        return this.h;
    }

    public LatLng getLocation() {
        return this.f5092a;
    }

    public String getName() {
        return this.e;
    }

    public String getPoiId() {
        return this.f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.f5092a);
        parcel.writeString(this.f5093b);
        parcel.writeString(this.e);
    }

    PlanNode(LatLng latLng, String str, String str2, String str3, String str4, String str5) {
        this.f5093b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.f5092a = latLng;
        this.d = str;
        this.f5094c = str2;
        if (str2 != null) {
            this.f5093b = str2;
        }
        if (str != null) {
            this.f5093b = str;
        }
        this.e = str3;
        this.h = str4;
        this.g = str5;
    }

    PlanNode(LatLng latLng, String str, String str2, String str3, String str4) {
        this.f5093b = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.f5092a = latLng;
        this.d = str;
        this.f5094c = str2;
        if (str2 != null) {
            this.f5093b = str2;
        }
        if (str != null) {
            this.f5093b = str;
        }
        this.e = str3;
        this.f = str4;
    }

    protected PlanNode(Parcel parcel) {
        this.f5092a = null;
        this.f5093b = null;
        this.f5094c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        this.f5092a = (LatLng) parcel.readValue(LatLng.class.getClassLoader());
        this.f5093b = parcel.readString();
        this.e = parcel.readString();
    }
}
