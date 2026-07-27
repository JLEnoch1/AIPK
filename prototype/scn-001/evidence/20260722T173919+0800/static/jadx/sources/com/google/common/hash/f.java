package com.google.common.hash;

import java.nio.Buffer;

/* JADX INFO: loaded from: classes2.dex */
final class f {
    static void a(Buffer buffer) {
        buffer.clear();
    }

    static void b(Buffer buffer) {
        buffer.flip();
    }

    static void c(Buffer buffer, int i) {
        buffer.position(i);
    }
}
