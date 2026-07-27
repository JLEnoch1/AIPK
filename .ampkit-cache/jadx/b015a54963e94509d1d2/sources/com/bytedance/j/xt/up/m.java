package com.bytedance.j.xt.up;

import defpackage.j03;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private static final AtomicReference<Long> j = new AtomicReference<>(0L);

    public static void j(long j2) {
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i >= 5) {
                return;
            }
            AtomicReference<Long> atomicReference = j;
            long jLongValue = atomicReference.get().longValue();
            if (j03.a(atomicReference, Long.valueOf(jLongValue), Long.valueOf(jLongValue | j2))) {
                return;
            } else {
                i = i2;
            }
        }
    }
}
