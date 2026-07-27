package com.baidu.mapapi.map;

/* JADX INFO: loaded from: classes.dex */
public enum BMTrackType {
    Surface(3),
    Default3D(4),
    Track(5),
    TrackGradient(6);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4631b;

    BMTrackType(int i) {
        this.f4631b = i;
    }

    public int getType() {
        return this.f4631b;
    }
}
