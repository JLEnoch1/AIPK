package com.bumptech.glide;

import com.bumptech.glide.h;
import defpackage.g04;
import defpackage.nf2;
import defpackage.o54;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h<CHILD extends h<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g04<? super TranscodeType> f7747a = nf2.b();

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    final g04<? super TranscodeType> b() {
        return this.f7747a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            return o54.d(this.f7747a, ((h) obj).f7747a);
        }
        return false;
    }

    public int hashCode() {
        g04<? super TranscodeType> g04Var = this.f7747a;
        if (g04Var != null) {
            return g04Var.hashCode();
        }
        return 0;
    }
}
