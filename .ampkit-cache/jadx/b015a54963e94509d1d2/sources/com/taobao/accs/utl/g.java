package com.taobao.accs.utl;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class g extends ByteArrayOutputStream {
    public g(int i) {
        super(i);
    }

    public g a(byte b2) throws IOException {
        write(b2);
        return this;
    }

    public g() {
    }

    public g a(short s) throws IOException {
        write(s >> 8);
        write(s);
        return this;
    }
}
