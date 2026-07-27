package com.bytedance.sdk.openadsdk;

/* JADX INFO: loaded from: classes3.dex */
public class TTLocation implements LocationProvider {
    private double j;
    private double xt;

    public TTLocation(double d, double d2) {
        this.j = d;
        this.xt = d2;
    }

    @Override // com.bytedance.sdk.openadsdk.LocationProvider
    public double getLatitude() {
        return this.j;
    }

    @Override // com.bytedance.sdk.openadsdk.LocationProvider
    public double getLongitude() {
        return this.xt;
    }

    public void setLatitude(double d) {
        this.j = d;
    }

    public void setLongitude(double d) {
        this.xt = d;
    }
}
