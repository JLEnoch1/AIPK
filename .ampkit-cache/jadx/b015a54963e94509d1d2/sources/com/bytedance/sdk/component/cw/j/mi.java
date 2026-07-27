package com.bytedance.sdk.component.cw.j;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public interface mi extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    long j(cw cwVar, long j) throws IOException;

    kt j();
}
