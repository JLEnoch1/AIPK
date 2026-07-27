package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.v0;
import defpackage.fq0;
import defpackage.nb3;
import defpackage.p54;
import defpackage.w11;
import defpackage.wp0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class d implements nb3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v0 f9741a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f9743c;
    private boolean d;
    private fq0 e;
    private boolean f;
    private int g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final wp0 f9742b = new wp0();
    private long h = -9223372036854775807L;

    public d(fq0 fq0Var, v0 v0Var, boolean z) {
        this.f9741a = v0Var;
        this.e = fq0Var;
        this.f9743c = fq0Var.f20883b;
        d(fq0Var, z);
    }

    @Override // defpackage.nb3
    public void a() throws IOException {
    }

    public String b() {
        return this.e.a();
    }

    public void c(long j) {
        int iE = p54.e(this.f9743c, j, true, false);
        this.g = iE;
        if (!(this.d && iE == this.f9743c.length)) {
            j = -9223372036854775807L;
        }
        this.h = j;
    }

    public void d(fq0 fq0Var, boolean z) {
        int i = this.g;
        long j = i == 0 ? -9223372036854775807L : this.f9743c[i - 1];
        this.d = z;
        this.e = fq0Var;
        long[] jArr = fq0Var.f20883b;
        this.f9743c = jArr;
        long j2 = this.h;
        if (j2 != -9223372036854775807L) {
            c(j2);
        } else if (j != -9223372036854775807L) {
            this.g = p54.e(jArr, j, false, false);
        }
    }

    @Override // defpackage.nb3
    public int f(w11 w11Var, DecoderInputBuffer decoderInputBuffer, int i) {
        int i2 = this.g;
        boolean z = i2 == this.f9743c.length;
        if (z && !this.d) {
            decoderInputBuffer.o(4);
            return -4;
        }
        if ((i & 2) != 0 || !this.f) {
            w11Var.f27270b = this.f9741a;
            this.f = true;
            return -5;
        }
        if (z) {
            return -3;
        }
        if ((i & 1) == 0) {
            this.g = i2 + 1;
        }
        if ((i & 4) == 0) {
            byte[] bArrA = this.f9742b.a(this.e.f20882a[i2]);
            decoderInputBuffer.q(bArrA.length);
            decoderInputBuffer.f9360c.put(bArrA);
        }
        decoderInputBuffer.e = this.f9743c[i2];
        decoderInputBuffer.o(1);
        return -4;
    }

    @Override // defpackage.nb3
    public boolean isReady() {
        return true;
    }

    @Override // defpackage.nb3
    public int p(long j) {
        int iMax = Math.max(this.g, p54.e(this.f9743c, j, true, false));
        int i = iMax - this.g;
        this.g = iMax;
        return i;
    }
}
