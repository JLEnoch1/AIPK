package com.bytedance.sdk.component.xt.j.j.j;

import com.bytedance.sdk.component.cw.xt.p;
import com.bytedance.sdk.component.xt.j.av;
import com.bytedance.sdk.component.xt.j.i;
import com.bytedance.sdk.component.xt.j.jy;
import com.bytedance.sdk.component.xt.j.qv;

/* JADX INFO: loaded from: classes2.dex */
public class g extends av {
    public p j;

    public g(p pVar) {
        this.j = pVar;
    }

    @Override // com.bytedance.sdk.component.xt.j.av
    public com.bytedance.sdk.component.xt.j.m ae() {
        return new com.bytedance.sdk.component.xt.j.m(this.j.ae().j);
    }

    @Override // com.bytedance.sdk.component.xt.j.av, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.j.close();
    }

    @Override // com.bytedance.sdk.component.xt.j.av
    public int cw() {
        p pVar = this.j;
        if (pVar != null) {
            return pVar.cw();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.component.xt.j.av
    public qv g() {
        p pVar = this.j;
        if (pVar == null) {
            return null;
        }
        return new qv(pVar.az());
    }

    @Override // com.bytedance.sdk.component.xt.j.av
    public long j() {
        return this.j.ws();
    }

    @Override // com.bytedance.sdk.component.xt.j.av
    public i m() {
        return new oq(this.j.tl());
    }

    @Override // com.bytedance.sdk.component.xt.j.av
    public boolean r() {
        return this.j.r();
    }

    @Override // com.bytedance.sdk.component.xt.j.av
    public jy tl() {
        try {
            return jy.j(this.j.xt().toString());
        } catch (Exception unused) {
            return jy.HTTP_1_1;
        }
    }

    public String toString() {
        return this.j.toString();
    }

    @Override // com.bytedance.sdk.component.xt.j.av
    public String up() {
        return this.j.up();
    }

    @Override // com.bytedance.sdk.component.xt.j.av
    public long xt() {
        return this.j.jy();
    }

    @Override // com.bytedance.sdk.component.xt.j.av
    public String j(String str) {
        return this.j.j(str);
    }

    @Override // com.bytedance.sdk.component.xt.j.av
    public String j(String str, String str2) {
        return this.j.j(str, str2);
    }
}
