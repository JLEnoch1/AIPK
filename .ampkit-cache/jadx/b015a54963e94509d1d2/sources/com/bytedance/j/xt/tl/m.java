package com.bytedance.j.xt.tl;

import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
public final class m {
    public static void j(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }
}
