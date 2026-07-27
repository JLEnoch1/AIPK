package com.facebook.common.memory;

import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public interface PooledByteBuffer extends Closeable {

    public static class ClosedException extends RuntimeException {
        public ClosedException() {
            super("Invalid bytebuf. Already closed");
        }
    }

    int a(int i, byte[] bArr, int i2, int i3);

    byte c(int i);

    boolean isClosed();

    int size();
}
