package com.efs.sdk.memleaksdk.monitor.internal;

/* JADX INFO: loaded from: classes3.dex */
final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f8821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f8822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f8823c;
    boolean d;
    boolean e;
    r f;
    r g;

    r() {
        this.f8821a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    r a() {
        this.d = true;
        return new r(this.f8821a, this.f8822b, this.f8823c, true, false);
    }

    public r b() {
        r rVar = this.f;
        r rVar2 = rVar != this ? rVar : null;
        r rVar3 = this.g;
        rVar3.f = rVar;
        this.f.g = rVar3;
        this.f = null;
        this.g = null;
        return rVar2;
    }

    public void c() {
        r rVar = this.g;
        if (rVar == this) {
            throw new IllegalStateException();
        }
        if (rVar.e) {
            int i = this.f8823c - this.f8822b;
            if (i > (8192 - rVar.f8823c) + (rVar.d ? 0 : rVar.f8822b)) {
                return;
            }
            a(rVar, i);
            b();
            s.a(this);
        }
    }

    public r a(r rVar) {
        rVar.g = this;
        rVar.f = this.f;
        this.f.g = rVar;
        this.f = rVar;
        return rVar;
    }

    r(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.f8821a = bArr;
        this.f8822b = i;
        this.f8823c = i2;
        this.d = z;
        this.e = z2;
    }

    public r a(int i) {
        r rVarA;
        if (i > 0 && i <= this.f8823c - this.f8822b) {
            if (i >= 1024) {
                rVarA = a();
            } else {
                rVarA = s.a();
                System.arraycopy(this.f8821a, this.f8822b, rVarA.f8821a, 0, i);
            }
            rVarA.f8823c = rVarA.f8822b + i;
            this.f8822b += i;
            this.g.a(rVarA);
            return rVarA;
        }
        throw new IllegalArgumentException();
    }

    public void a(r rVar, int i) {
        if (rVar.e) {
            int i2 = rVar.f8823c;
            if (i2 + i > 8192) {
                if (!rVar.d) {
                    int i3 = rVar.f8822b;
                    if ((i2 + i) - i3 <= 8192) {
                        byte[] bArr = rVar.f8821a;
                        System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
                        rVar.f8823c -= rVar.f8822b;
                        rVar.f8822b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.f8821a, this.f8822b, rVar.f8821a, rVar.f8823c, i);
            rVar.f8823c += i;
            this.f8822b += i;
            return;
        }
        throw new IllegalArgumentException();
    }
}
