package com.bytedance.sdk.component.cw.j;

import java.io.IOException;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes2.dex */
public interface r extends w, WritableByteChannel {
    r ae(int i) throws IOException;

    cw cw();

    r cw(byte[] bArr) throws IOException;

    r cw(byte[] bArr, int i, int i2) throws IOException;

    @Override // com.bytedance.sdk.component.cw.j.w, java.io.Flushable
    void flush() throws IOException;

    r g(int i) throws IOException;

    r qv(long j) throws IOException;

    r tj() throws IOException;

    r tl(int i) throws IOException;

    r vl(long j) throws IOException;

    r xt(m mVar) throws IOException;

    r xt(String str) throws IOException;
}
