package com.bytedance.sdk.component.cw.j;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class g extends kt {
    private kt j;

    public g(kt ktVar) {
        if (ktVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.j = ktVar;
    }

    @Override // com.bytedance.sdk.component.cw.j.kt
    public void ae() throws IOException {
        this.j.ae();
    }

    @Override // com.bytedance.sdk.component.cw.j.kt
    public boolean cw() {
        return this.j.cw();
    }

    public final kt j() {
        return this.j;
    }

    @Override // com.bytedance.sdk.component.cw.j.kt
    public kt m() {
        return this.j.m();
    }

    @Override // com.bytedance.sdk.component.cw.j.kt
    public long n_() {
        return this.j.n_();
    }

    @Override // com.bytedance.sdk.component.cw.j.kt
    public long o_() {
        return this.j.o_();
    }

    @Override // com.bytedance.sdk.component.cw.j.kt
    public kt up() {
        return this.j.up();
    }

    public final g j(kt ktVar) {
        if (ktVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.j = ktVar;
        return this;
    }

    @Override // com.bytedance.sdk.component.cw.j.kt
    public kt j(long j, TimeUnit timeUnit) {
        return this.j.j(j, timeUnit);
    }

    @Override // com.bytedance.sdk.component.cw.j.kt
    public kt j(long j) {
        return this.j.j(j);
    }
}
