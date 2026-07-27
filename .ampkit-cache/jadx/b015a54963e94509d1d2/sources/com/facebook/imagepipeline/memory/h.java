package com.facebook.imagepipeline.memory;

import defpackage.kz2;

/* JADX INFO: loaded from: classes3.dex */
public class h {
    static int a(int i, int i2, int i3) {
        return Math.min(Math.max(0, i3 - i), i2);
    }

    static void b(int i, int i2, int i3, int i4, int i5) {
        kz2.b(i4 >= 0);
        kz2.b(i >= 0);
        kz2.b(i3 >= 0);
        kz2.b(i + i4 <= i5);
        kz2.b(i3 + i4 <= i2);
    }
}
