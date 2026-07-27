package com.bytedance.sdk.component.xt.j;

import java.io.Closeable;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i implements Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    public abstract InputStream cw();

    public abstract long j();

    public abstract byte[] r();

    public abstract oq up();

    public abstract String xt();
}
