package com.bytedance.sdk.component.cw.j;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class kt {
    public static final kt cw = new kt() { // from class: com.bytedance.sdk.component.cw.j.kt.1
        @Override // com.bytedance.sdk.component.cw.j.kt
        public void ae() throws IOException {
        }

        @Override // com.bytedance.sdk.component.cw.j.kt
        public kt j(long j) {
            return this;
        }

        @Override // com.bytedance.sdk.component.cw.j.kt
        public kt j(long j, TimeUnit timeUnit) {
            return this;
        }
    };
    private boolean j;
    private long r;
    private long xt;

    public void ae() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.j && this.xt - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public boolean cw() {
        return this.j;
    }

    public kt j(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException("timeout < 0: ".concat(String.valueOf(j)));
        }
        if (timeUnit == null) {
            throw new IllegalArgumentException("unit == null");
        }
        this.r = timeUnit.toNanos(j);
        return this;
    }

    public kt m() {
        this.j = false;
        return this;
    }

    public long n_() {
        return this.r;
    }

    public long o_() {
        if (this.j) {
            return this.xt;
        }
        throw new IllegalStateException("No deadline");
    }

    public kt up() {
        this.r = 0L;
        return this;
    }

    public kt j(long j) {
        this.j = true;
        this.xt = j;
        return this;
    }
}
