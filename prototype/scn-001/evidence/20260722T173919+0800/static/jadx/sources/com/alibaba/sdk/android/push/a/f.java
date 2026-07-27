package com.alibaba.sdk.android.push.a;

import com.alibaba.sdk.android.error.ErrorCode;

/* JADX INFO: loaded from: classes.dex */
public class f extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ErrorCode f3494a;

    public f(ErrorCode errorCode) {
        super(errorCode.toShortString());
        this.f3494a = errorCode;
    }

    public ErrorCode a() {
        return this.f3494a;
    }
}
