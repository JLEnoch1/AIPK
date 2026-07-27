package com.bytedance.sdk.component.cw.j;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ae implements w {
    private final w j;

    public ae(w wVar) {
        if (wVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.j = wVar;
    }

    @Override // com.bytedance.sdk.component.cw.j.w
    public void a_(cw cwVar, long j) throws IOException {
        this.j.a_(cwVar, j);
    }

    @Override // com.bytedance.sdk.component.cw.j.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.j.close();
    }

    @Override // com.bytedance.sdk.component.cw.j.w, java.io.Flushable
    public void flush() throws IOException {
        this.j.flush();
    }

    @Override // com.bytedance.sdk.component.cw.j.w
    public kt j() {
        return this.j.j();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.j.toString() + ")";
    }
}
