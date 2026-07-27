package com.google.android.exoplayer2.upstream.cache;

import defpackage.mf;
import defpackage.p54;
import java.io.BufferedOutputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
final class g extends BufferedOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f10171a;

    public g(OutputStream outputStream) {
        super(outputStream);
    }

    public void b(OutputStream outputStream) {
        mf.g(this.f10171a);
        ((BufferedOutputStream) this).out = outputStream;
        ((BufferedOutputStream) this).count = 0;
        this.f10171a = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.f10171a = true;
        try {
            flush();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            ((BufferedOutputStream) this).out.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        if (th != null) {
            p54.U0(th);
        }
    }

    public g(OutputStream outputStream, int i) {
        super(outputStream, i);
    }
}
