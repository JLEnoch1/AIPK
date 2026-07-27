package com.bytedance.sdk.component.xt.j.j.j;

import com.bytedance.sdk.component.cw.xt.h;
import com.bytedance.sdk.component.cw.xt.tj;
import com.bytedance.sdk.component.xt.j.i;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class oq extends i {
    h j;

    oq(h hVar) {
        this.j = hVar;
    }

    @Override // com.bytedance.sdk.component.xt.j.i, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        h hVar = this.j;
        if (hVar != null) {
            hVar.close();
        }
    }

    @Override // com.bytedance.sdk.component.xt.j.i
    public InputStream cw() {
        h hVar = this.j;
        if (hVar != null) {
            return hVar.r();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.xt.j.i
    public long j() {
        h hVar = this.j;
        if (hVar != null) {
            return hVar.xt();
        }
        return -1L;
    }

    @Override // com.bytedance.sdk.component.xt.j.i
    public byte[] r() {
        try {
            return this.j.up();
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    @Override // com.bytedance.sdk.component.xt.j.i
    public com.bytedance.sdk.component.xt.j.oq up() {
        tj tjVarJ;
        h hVar = this.j;
        if (hVar == null || (tjVarJ = hVar.j()) == null) {
            return null;
        }
        return new com.bytedance.sdk.component.xt.j.oq(tjVarJ.toString(), tjVarJ.j(), tjVarJ.xt(), tjVarJ.cw() != null ? tjVarJ.cw().name() : null);
    }

    @Override // com.bytedance.sdk.component.xt.j.i
    public String xt() {
        try {
            return this.j.m();
        } catch (Exception unused) {
            return "";
        }
    }
}
