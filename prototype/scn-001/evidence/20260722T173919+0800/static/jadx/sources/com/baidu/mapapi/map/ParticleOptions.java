package com.baidu.mapapi.map;

import com.baidu.mapapi.model.LatLng;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ParticleOptions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<BitmapDescriptor> f4800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LatLng f4801b;

    public List<BitmapDescriptor> getParticleImgs() {
        return this.f4800a;
    }

    public LatLng getParticlePos() {
        return this.f4801b;
    }

    public void setParticleImgs(List<BitmapDescriptor> list) {
        this.f4800a = list;
    }

    public void setParticlePos(LatLng latLng) {
        this.f4801b = latLng;
    }
}
