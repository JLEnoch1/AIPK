package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public class RouteNode implements Parcelable {
    public static final Parcelable.Creator<RouteNode> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LatLng f4997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f4998c;

    static class a implements Parcelable.Creator<RouteNode> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RouteNode createFromParcel(Parcel parcel) {
            return new RouteNode(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RouteNode[] newArray(int i) {
            return new RouteNode[i];
        }
    }

    public RouteNode() {
    }

    public static RouteNode location(LatLng latLng) {
        RouteNode routeNode = new RouteNode();
        routeNode.setLocation(latLng);
        return routeNode;
    }

    public static RouteNode titleAndLocation(String str, LatLng latLng) {
        RouteNode routeNode = new RouteNode();
        routeNode.setTitle(str);
        routeNode.setLocation(latLng);
        return routeNode;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LatLng getLocation() {
        return this.f4997b;
    }

    public String getTitle() {
        return this.f4996a;
    }

    public String getUid() {
        return this.f4998c;
    }

    public void setLocation(LatLng latLng) {
        this.f4997b = latLng;
    }

    public void setTitle(String str) {
        this.f4996a = str;
    }

    public void setUid(String str) {
        this.f4998c = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f4996a);
        parcel.writeValue(this.f4997b);
        parcel.writeString(this.f4998c);
    }

    protected RouteNode(Parcel parcel) {
        this.f4996a = parcel.readString();
        this.f4997b = (LatLng) parcel.readValue(LatLng.class.getClassLoader());
        this.f4998c = parcel.readString();
    }
}
