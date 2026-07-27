package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import defpackage.ct1;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
final class c implements ct1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ct1 f7794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ct1 f7795c;

    c(ct1 ct1Var, ct1 ct1Var2) {
        this.f7794b = ct1Var;
        this.f7795c = ct1Var2;
    }

    @Override // defpackage.ct1
    public void b(@NonNull MessageDigest messageDigest) {
        this.f7794b.b(messageDigest);
        this.f7795c.b(messageDigest);
    }

    @Override // defpackage.ct1
    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f7794b.equals(cVar.f7794b) && this.f7795c.equals(cVar.f7795c);
    }

    @Override // defpackage.ct1
    public int hashCode() {
        return (this.f7794b.hashCode() * 31) + this.f7795c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f7794b + ", signature=" + this.f7795c + '}';
    }
}
