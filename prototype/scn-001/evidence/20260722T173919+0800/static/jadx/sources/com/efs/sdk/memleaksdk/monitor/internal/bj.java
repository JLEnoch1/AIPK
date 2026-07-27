package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.bi;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f8622a;

    static {
        int[] iArr = new int[bi.b.values().length];
        f8622a = iArr;
        iArr[bi.b.UNKNOWN.ordinal()] = 1;
        iArr[bi.b.NOT_LEAKING.ordinal()] = 2;
        iArr[bi.b.LEAKING.ordinal()] = 3;
    }
}
