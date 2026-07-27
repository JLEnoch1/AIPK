package com.xiaomi.push;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class it extends ByteArrayOutputStream {
    public it() {
    }

    public it(int i) {
        super(i);
    }

    public int a() {
        return ((ByteArrayOutputStream) this).count;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] m654a() {
        return ((ByteArrayOutputStream) this).buf;
    }
}
