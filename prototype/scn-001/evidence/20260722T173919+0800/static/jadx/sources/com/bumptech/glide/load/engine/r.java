package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import defpackage.b04;
import defpackage.ct1;
import defpackage.ef;
import defpackage.i02;
import defpackage.o54;
import defpackage.po2;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
final class r implements ct1 {
    private static final i02<Class<?>, byte[]> j = new i02<>(50);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ef f7847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ct1 f7848c;
    private final ct1 d;
    private final int e;
    private final int f;
    private final Class<?> g;
    private final po2 h;
    private final b04<?> i;

    r(ef efVar, ct1 ct1Var, ct1 ct1Var2, int i, int i2, b04<?> b04Var, Class<?> cls, po2 po2Var) {
        this.f7847b = efVar;
        this.f7848c = ct1Var;
        this.d = ct1Var2;
        this.e = i;
        this.f = i2;
        this.i = b04Var;
        this.g = cls;
        this.h = po2Var;
    }

    private byte[] c() {
        i02<Class<?>, byte[]> i02Var = j;
        byte[] bArrG = i02Var.g(this.g);
        if (bArrG != null) {
            return bArrG;
        }
        byte[] bytes = this.g.getName().getBytes(ct1.f19930a);
        i02Var.k(this.g, bytes);
        return bytes;
    }

    @Override // defpackage.ct1
    public void b(@NonNull MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f7847b.d(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.e).putInt(this.f).array();
        this.d.b(messageDigest);
        this.f7848c.b(messageDigest);
        messageDigest.update(bArr);
        b04<?> b04Var = this.i;
        if (b04Var != null) {
            b04Var.b(messageDigest);
        }
        this.h.b(messageDigest);
        messageDigest.update(c());
        this.f7847b.put(bArr);
    }

    @Override // defpackage.ct1
    public boolean equals(Object obj) {
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f == rVar.f && this.e == rVar.e && o54.d(this.i, rVar.i) && this.g.equals(rVar.g) && this.f7848c.equals(rVar.f7848c) && this.d.equals(rVar.d) && this.h.equals(rVar.h);
    }

    @Override // defpackage.ct1
    public int hashCode() {
        int iHashCode = (((((this.f7848c.hashCode() * 31) + this.d.hashCode()) * 31) + this.e) * 31) + this.f;
        b04<?> b04Var = this.i;
        if (b04Var != null) {
            iHashCode = (iHashCode * 31) + b04Var.hashCode();
        }
        return (((iHashCode * 31) + this.g.hashCode()) * 31) + this.h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f7848c + ", signature=" + this.d + ", width=" + this.e + ", height=" + this.f + ", decodedResourceClass=" + this.g + ", transformation='" + this.i + "', options=" + this.h + '}';
    }
}
