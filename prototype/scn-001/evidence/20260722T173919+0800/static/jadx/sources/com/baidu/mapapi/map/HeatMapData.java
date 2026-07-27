package com.baidu.mapapi.map;

import android.os.Bundle;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public class HeatMapData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double[] f4711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[] f4712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double[] f4713c;
    private float d;

    public HeatMapData(Collection<WeightedLatLng> collection, float f) {
        int size = collection.size();
        this.f4711a = new double[size];
        this.f4712b = new double[size];
        this.f4713c = new double[size];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (WeightedLatLng weightedLatLng : collection) {
            this.f4711a[i] = weightedLatLng.getPoint().x;
            this.f4712b[i2] = weightedLatLng.getPoint().y;
            this.f4713c[i3] = weightedLatLng.getIntensity();
            i3++;
            i2++;
            i++;
        }
        this.d = f;
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putDoubleArray("x_array", this.f4711a);
        bundle.putDoubleArray("y_array", this.f4712b);
        bundle.putDoubleArray("z_array", this.f4713c);
        bundle.putFloat("max_intentity", this.d);
        return bundle;
    }
}
