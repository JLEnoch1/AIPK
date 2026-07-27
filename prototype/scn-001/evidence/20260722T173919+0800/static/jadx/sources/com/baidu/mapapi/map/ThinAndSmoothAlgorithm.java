package com.baidu.mapapi.map;

/* JADX INFO: loaded from: classes.dex */
public enum ThinAndSmoothAlgorithm {
    ALGORITHM_NONR(1),
    DOUGLAS_PEUCKER(2),
    BEZIER_SMOOTH(32);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4860b;

    ThinAndSmoothAlgorithm(int i) {
        this.f4860b = i;
    }

    public int getValue() {
        return this.f4860b;
    }
}
