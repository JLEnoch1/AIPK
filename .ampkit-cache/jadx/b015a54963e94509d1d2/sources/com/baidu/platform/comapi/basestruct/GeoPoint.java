package com.baidu.platform.comapi.basestruct;

/* JADX INFO: loaded from: classes2.dex */
public class GeoPoint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f5737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f5738b;

    public GeoPoint(int i, int i2) {
        this.f5737a = i;
        this.f5738b = i2;
    }

    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        GeoPoint geoPoint = (GeoPoint) obj;
        return Math.abs(this.f5737a - geoPoint.f5737a) <= 1.0E-6d && Math.abs(this.f5738b - geoPoint.f5738b) <= 1.0E-6d;
    }

    public double getLatitude() {
        return this.f5737a;
    }

    public double getLatitudeE6() {
        return this.f5737a;
    }

    public double getLongitude() {
        return this.f5738b;
    }

    public double getLongitudeE6() {
        return this.f5738b;
    }

    public int hashCode() {
        return toString().hashCode();
    }

    public void setLatitude(double d) {
        this.f5737a = d;
    }

    public void setLatitudeE6(double d) {
        this.f5737a = d;
    }

    public void setLongitude(double d) {
        this.f5738b = d;
    }

    public void setLongitudeE6(double d) {
        this.f5738b = d;
    }

    public String toString() {
        return "GeoPoint: Latitude: " + this.f5737a + ", Longitude: " + this.f5738b;
    }

    public void setLatitude(int i) {
        this.f5737a = i;
    }

    public void setLongitude(int i) {
        this.f5738b = i;
    }

    public GeoPoint(double d, double d2) {
        this.f5737a = d;
        this.f5738b = d2;
    }
}
