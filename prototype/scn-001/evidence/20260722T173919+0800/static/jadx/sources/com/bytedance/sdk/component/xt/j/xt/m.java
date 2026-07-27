package com.bytedance.sdk.component.xt.j.xt;

/* JADX INFO: loaded from: classes2.dex */
final class m {
    m ae;
    int cw;
    final byte[] j;
    m m;
    boolean r;
    boolean up;
    int xt;

    m() {
        this.j = new byte[8192];
        this.up = true;
        this.r = false;
    }

    final m j() {
        this.r = true;
        return new m(this.j, this.xt, this.cw, true, false);
    }

    public final m xt() {
        m mVar = this.m;
        m mVar2 = mVar != this ? mVar : null;
        m mVar3 = this.ae;
        if (mVar3 != null) {
            mVar3.m = mVar;
        }
        m mVar4 = this.m;
        if (mVar4 != null) {
            mVar4.ae = mVar3;
        }
        this.m = null;
        this.ae = null;
        return mVar2;
    }

    public final m j(m mVar) {
        mVar.ae = this;
        mVar.m = this.m;
        this.m.ae = mVar;
        this.m = mVar;
        return mVar;
    }

    m(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.j = bArr;
        this.xt = i;
        this.cw = i2;
        this.r = z;
        this.up = z2;
    }
}
