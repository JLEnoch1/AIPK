package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.bi;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f8612a;

    static {
        int[] iArr = new int[bi.b.values().length];
        f8612a = iArr;
        iArr[bi.b.UNKNOWN.ordinal()] = 1;
        iArr[bi.b.NOT_LEAKING.ordinal()] = 2;
    }
}
