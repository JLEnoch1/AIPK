package com.baidu.mapapi.map.bmsdk.ui;

/* JADX INFO: loaded from: classes.dex */
public enum UIGravity {
    LEFT(1),
    TOP(2),
    RIGHT(4),
    BOTTOM(8),
    CENTER_HORIZONTAL(16),
    CENTER_VERTICAL(32),
    CENTER(48);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4910b;

    UIGravity(int i) {
        this.f4910b = i;
    }

    public int getNumber() {
        return this.f4910b;
    }
}
