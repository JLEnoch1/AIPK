package com.xiaomi.push;

import com.xiaomi.push.service.av;

/* JADX INFO: loaded from: classes5.dex */
/* synthetic */ class gu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ int[] f19546a;

    static {
        int[] iArr = new int[av.c.values().length];
        f19546a = iArr;
        try {
            iArr[av.c.unbind.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f19546a[av.c.binding.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f19546a[av.c.binded.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
