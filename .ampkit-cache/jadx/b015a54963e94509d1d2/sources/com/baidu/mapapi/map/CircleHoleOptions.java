package com.baidu.mapapi.map;

import android.util.Log;
import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public class CircleHoleOptions extends HoleOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LatLng f4677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4678b;

    public CircleHoleOptions() {
        this.mHoleType = "circle";
    }

    public CircleHoleOptions center(LatLng latLng) {
        if (latLng == null) {
            Log.e("baidumapsdk", "CircleHole center can not be null");
            return this;
        }
        this.f4677a = latLng;
        return this;
    }

    public LatLng getHoleCenter() {
        return this.f4677a;
    }

    public int getHoleRadius() {
        return this.f4678b;
    }

    public CircleHoleOptions radius(int i) {
        if (i <= 0) {
            Log.e("baidumapsdk", "CircleHole's radius can not be less than zero");
            return this;
        }
        this.f4678b = i;
        return this;
    }
}
