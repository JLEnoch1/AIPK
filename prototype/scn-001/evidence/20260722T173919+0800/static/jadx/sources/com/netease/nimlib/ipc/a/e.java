package com.netease.nimlib.ipc.a;

import com.netease.nimlib.sdk.StatusCodeInfo;
import com.netease.nimlib.sdk.auth.LoginInfo;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class e implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StatusCodeInfo f15219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LoginInfo f15220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15221c;
    public final int d;

    public e(StatusCodeInfo statusCodeInfo, int i, LoginInfo loginInfo, int i2) {
        this.f15219a = statusCodeInfo;
        this.f15221c = i;
        this.f15220b = loginInfo;
        this.d = i2;
    }
}
