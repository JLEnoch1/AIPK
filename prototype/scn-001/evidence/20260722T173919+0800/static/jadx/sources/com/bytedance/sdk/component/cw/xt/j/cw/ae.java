package com.bytedance.sdk.component.cw.xt.j.cw;

import com.bytedance.sdk.component.cw.xt.av;
import com.bytedance.sdk.component.cw.xt.kt;
import com.bytedance.sdk.component.cw.xt.p;
import com.bytedance.sdk.component.cw.xt.s;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ae implements kt.j {
    private final com.bytedance.sdk.component.cw.xt.up ae;
    private final cw cw;
    private final int g;
    private final List<kt> j;
    private final s m;
    private final int oq;
    private final int qv;
    private final com.bytedance.sdk.component.cw.xt.j.xt.cw r;
    private final av tl;
    private final int up;
    private int vl;
    private final com.bytedance.sdk.component.cw.xt.j.xt.ae xt;

    public ae(List<kt> list, com.bytedance.sdk.component.cw.xt.j.xt.ae aeVar, cw cwVar, com.bytedance.sdk.component.cw.xt.j.xt.cw cwVar2, int i, s sVar, com.bytedance.sdk.component.cw.xt.up upVar, av avVar, int i2, int i3, int i4) {
        this.j = list;
        this.r = cwVar2;
        this.xt = aeVar;
        this.cw = cwVar;
        this.up = i;
        this.m = sVar;
        this.ae = upVar;
        this.tl = avVar;
        this.g = i2;
        this.oq = i3;
        this.qv = i4;
    }

    public cw ae() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.component.cw.xt.kt.j
    public com.bytedance.sdk.component.cw.xt.up call() {
        return this.ae;
    }

    @Override // com.bytedance.sdk.component.cw.xt.kt.j
    public int cw() {
        return this.oq;
    }

    @Override // com.bytedance.sdk.component.cw.xt.kt.j
    public s j() {
        return this.m;
    }

    public com.bytedance.sdk.component.cw.xt.j.xt.ae m() {
        return this.xt;
    }

    @Override // com.bytedance.sdk.component.cw.xt.kt.j
    public int r() {
        return this.qv;
    }

    public av tl() {
        return this.tl;
    }

    public com.bytedance.sdk.component.cw.xt.g up() {
        return this.r;
    }

    @Override // com.bytedance.sdk.component.cw.xt.kt.j
    public int xt() {
        return this.g;
    }

    @Override // com.bytedance.sdk.component.cw.xt.kt.j
    public p j(s sVar) throws IOException {
        return j(sVar, this.xt, this.cw, this.r);
    }

    public p j(s sVar, com.bytedance.sdk.component.cw.xt.j.xt.ae aeVar, cw cwVar, com.bytedance.sdk.component.cw.xt.j.xt.cw cwVar2) throws Exception {
        if (this.up < this.j.size()) {
            this.vl++;
            if (this.cw != null && !this.r.j(sVar.j())) {
                throw new IllegalStateException("network interceptor " + this.j.get(this.up - 1) + " must retain the same host and port");
            }
            if (this.cw != null && this.vl > 1) {
                throw new IllegalStateException("network interceptor " + this.j.get(this.up - 1) + " must call proceed() exactly once");
            }
            ae aeVar2 = new ae(this.j, aeVar, cwVar, cwVar2, this.up + 1, sVar, this.ae, this.tl, this.g, this.oq, this.qv);
            kt ktVar = this.j.get(this.up);
            try {
                p pVarJ = ktVar.j(aeVar2);
                if (cwVar != null && this.up + 1 < this.j.size() && aeVar2.vl != 1) {
                    throw new IllegalStateException("network interceptor " + ktVar + " must call proceed() exactly once");
                }
                if (pVarJ != null) {
                    if (pVarJ.tl() != null) {
                        return pVarJ;
                    }
                    throw new IllegalStateException("interceptor " + ktVar + " returned a response with no body");
                }
                throw new NullPointerException("interceptor " + ktVar + " returned a null response");
            } catch (Exception e) {
                throw e;
            }
        }
        throw new AssertionError();
    }
}
