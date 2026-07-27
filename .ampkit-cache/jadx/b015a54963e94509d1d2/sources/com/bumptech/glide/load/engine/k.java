package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import defpackage.b04;
import defpackage.ct1;
import defpackage.po2;
import defpackage.pz2;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class k implements ct1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f7831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f7832c;
    private final int d;
    private final Class<?> e;
    private final Class<?> f;
    private final ct1 g;
    private final Map<Class<?>, b04<?>> h;
    private final po2 i;
    private int j;

    k(Object obj, ct1 ct1Var, int i, int i2, Map<Class<?>, b04<?>> map, Class<?> cls, Class<?> cls2, po2 po2Var) {
        this.f7831b = pz2.d(obj);
        this.g = (ct1) pz2.e(ct1Var, "Signature must not be null");
        this.f7832c = i;
        this.d = i2;
        this.h = (Map) pz2.d(map);
        this.e = (Class) pz2.e(cls, "Resource class must not be null");
        this.f = (Class) pz2.e(cls2, "Transcode class must not be null");
        this.i = (po2) pz2.d(po2Var);
    }

    @Override // defpackage.ct1
    public void b(@NonNull MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.ct1
    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f7831b.equals(kVar.f7831b) && this.g.equals(kVar.g) && this.d == kVar.d && this.f7832c == kVar.f7832c && this.h.equals(kVar.h) && this.e.equals(kVar.e) && this.f.equals(kVar.f) && this.i.equals(kVar.i);
    }

    @Override // defpackage.ct1
    public int hashCode() {
        if (this.j == 0) {
            int iHashCode = this.f7831b.hashCode();
            this.j = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.g.hashCode()) * 31) + this.f7832c) * 31) + this.d;
            this.j = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.h.hashCode();
            this.j = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.e.hashCode();
            this.j = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f.hashCode();
            this.j = iHashCode5;
            this.j = (iHashCode5 * 31) + this.i.hashCode();
        }
        return this.j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f7831b + ", width=" + this.f7832c + ", height=" + this.d + ", resourceClass=" + this.e + ", transcodeClass=" + this.f + ", signature=" + this.g + ", hashCode=" + this.j + ", transformations=" + this.h + ", options=" + this.i + '}';
    }
}
