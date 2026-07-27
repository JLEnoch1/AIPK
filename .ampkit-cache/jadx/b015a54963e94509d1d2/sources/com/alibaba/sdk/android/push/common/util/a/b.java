package com.alibaba.sdk.android.push.common.util.a;

import com.alibaba.sdk.android.error.ErrorCode;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ErrorCode f3515c;
    public d d;

    public b() {
        this.f3515c = com.alibaba.sdk.android.push.common.global.c.f3508a;
        this.f3513a = "";
        this.f3514b = 0;
        this.d = d.UNKNOWN_TYPE;
    }

    public b(int i) {
        this.f3515c = com.alibaba.sdk.android.push.common.global.c.f3508a;
        for (d dVar : d.values()) {
            if (dVar.a() == i) {
                this.d = dVar;
            }
        }
        this.f3513a = "";
        this.f3514b = 0;
    }
}
