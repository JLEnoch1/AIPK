package com.bytedance.sdk.component.cw.j;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class tl implements mi {
    private final mi j;

    public tl(mi miVar) {
        if (miVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.j = miVar;
    }

    @Override // com.bytedance.sdk.component.cw.j.mi, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.j.close();
    }

    @Override // com.bytedance.sdk.component.cw.j.mi
    public long j(cw cwVar, long j) throws IOException {
        return this.j.j(cwVar, j);
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.j.toString() + ")";
    }

    public final mi xt() {
        return this.j;
    }

    @Override // com.bytedance.sdk.component.cw.j.mi
    public kt j() {
        return this.j.j();
    }
}
