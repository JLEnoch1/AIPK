package com.baidu.mapapi.map;

import android.os.Bundle;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public class HexagonMapData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double[] f4721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[] f4722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double[] f4723c;
    private float d;

    public HexagonMapData(Collection<WeightedLatLng> collection, float f) {
        int size = collection.size();
        this.f4721a = new double[size];
        this.f4722b = new double[size];
        this.f4723c = new double[size];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (WeightedLatLng weightedLatLng : collection) {
            this.f4721a[i] = weightedLatLng.getPoint().x;
            this.f4722b[i2] = weightedLatLng.getPoint().y;
            this.f4723c[i3] = weightedLatLng.getIntensity();
            i3++;
            i2++;
            i++;
        }
        this.d = f;
    }

    public void toBundle(Bundle bundle) {
        bundle.putDoubleArray("x_array", this.f4721a);
        bundle.putDoubleArray("y_array", this.f4722b);
        bundle.putDoubleArray("z_array", this.f4723c);
    }
}
