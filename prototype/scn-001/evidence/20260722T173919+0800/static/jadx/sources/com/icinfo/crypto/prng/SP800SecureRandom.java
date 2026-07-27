package com.icinfo.crypto.prng;

import defpackage.aq4;
import defpackage.e55;
import defpackage.gu4;
import defpackage.iu4;
import defpackage.q35;
import defpackage.rx4;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes4.dex */
public class SP800SecureRandom extends SecureRandom {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gu4 f12927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f12928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SecureRandom f12929c;
    public final rx4 d;
    public iu4 e;

    public SP800SecureRandom(SecureRandom secureRandom, rx4 rx4Var, gu4 gu4Var, boolean z) {
        this.f12929c = secureRandom;
        this.d = rx4Var;
        this.f12927a = gu4Var;
        this.f12928b = z;
    }

    @Override // java.security.SecureRandom
    public byte[] generateSeed(int i) {
        return q35.a(this.d, i);
    }

    @Override // java.security.SecureRandom, java.util.Random
    public void nextBytes(byte[] bArr) {
        synchronized (this) {
            if (this.e == null) {
                gu4 gu4Var = this.f12927a;
                rx4 rx4Var = this.d;
                e55 e55Var = (e55) gu4Var;
                e55Var.getClass();
                this.e = new aq4(e55Var.f20387a, 256, rx4Var, e55Var.f20389c, e55Var.f20388b);
            }
            if (((aq4) this.e).a(bArr, null, this.f12928b) < 0) {
                ((aq4) this.e).e(null);
                ((aq4) this.e).a(bArr, null, this.f12928b);
            }
        }
    }

    @Override // java.security.SecureRandom
    public void setSeed(byte[] bArr) {
        synchronized (this) {
            SecureRandom secureRandom = this.f12929c;
            if (secureRandom != null) {
                secureRandom.setSeed(bArr);
            }
        }
    }

    @Override // java.security.SecureRandom, java.util.Random
    public void setSeed(long j) {
        synchronized (this) {
            SecureRandom secureRandom = this.f12929c;
            if (secureRandom != null) {
                secureRandom.setSeed(j);
            }
        }
    }
}
