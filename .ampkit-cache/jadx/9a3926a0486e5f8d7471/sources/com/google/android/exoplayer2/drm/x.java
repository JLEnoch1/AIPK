package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.m;
import com.google.android.exoplayer2.drm.t;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class x implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m.a f3857a;

    public x(m.a aVar) {
        this.f3857a = (m.a) com.google.android.exoplayer2.util.a.e(aVar);
    }

    @Override // com.google.android.exoplayer2.drm.m
    public boolean a() {
        return false;
    }

    @Override // com.google.android.exoplayer2.drm.m
    public void b(t.a aVar) {
    }

    @Override // com.google.android.exoplayer2.drm.m
    public Map c() {
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.m
    public void d(t.a aVar) {
    }

    @Override // com.google.android.exoplayer2.drm.m
    public y e() {
        return null;
    }

    @Override // com.google.android.exoplayer2.drm.m
    public m.a f() {
        return this.f3857a;
    }

    @Override // com.google.android.exoplayer2.drm.m
    public int getState() {
        return 1;
    }
}
