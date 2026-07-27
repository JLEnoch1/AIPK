package com.bytedance.sdk.component.m.cw.cw;

import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    public static void j(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }
}
