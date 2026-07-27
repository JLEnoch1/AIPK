package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.e31;
import defpackage.nh3;
import defpackage.pn1;
import defpackage.z33;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt___SequencesKt;

/* JADX INFO: loaded from: classes3.dex */
public final class cs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f8759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f8760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8761c;
    final boolean d;
    final int e;
    final byte[] f;

    static final class a extends Lambda implements e31<Integer, db<? extends cd>> {
        a() {
            super(1);
        }

        public final db<cd> a(int i) {
            cs csVar = cs.this;
            int i2 = (csVar.f8760b * i) + csVar.f8759a;
            long jB = csVar.b(i);
            cs csVar2 = cs.this;
            return de.a(jB, new cd(csVar2.f, i2, csVar2.e, csVar2.d));
        }

        @Override // defpackage.e31
        public /* synthetic */ db<? extends cd> invoke(Integer num) {
            return a(num.intValue());
        }
    }

    public cs(boolean z, int i, byte[] bArr) {
        pn1.f(bArr, "sortedEntries");
        this.d = z;
        this.e = i;
        this.f = bArr;
        int i2 = z ? 8 : 4;
        this.f8759a = i2;
        int i3 = i2 + i;
        this.f8760b = i3;
        this.f8761c = bArr.length / i3;
    }

    public final cd a(long j) {
        int iB = b(j);
        if (iB < 0) {
            return null;
        }
        return a(iB);
    }

    final int b(long j) {
        int i = this.f8761c - 1;
        int i2 = 0;
        while (i2 <= i) {
            int i3 = (i2 + i) >>> 1;
            long jB = b(i3);
            if (jB < j) {
                i2 = i3 + 1;
            } else {
                if (jB <= j) {
                    return i3;
                }
                i = i3 - 1;
            }
        }
        return ~i2;
    }

    public final cd a(int i) {
        return new cd(this.f, (i * this.f8760b) + this.f8759a, this.e, this.d);
    }

    public final long b(int i) {
        int i2 = i * this.f8760b;
        if (this.d) {
            return ce.c(this.f, i2);
        }
        return ce.b(this.f, i2);
    }

    public final nh3<db<cd>> a() {
        return SequencesKt___SequencesKt.u(CollectionsKt___CollectionsKt.H(z33.i(0, this.f8761c)), new a());
    }
}
