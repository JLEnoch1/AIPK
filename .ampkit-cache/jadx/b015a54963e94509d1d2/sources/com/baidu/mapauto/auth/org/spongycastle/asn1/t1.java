package com.baidu.mapauto.auth.org.spongycastle.asn1;

import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class t1 extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputStream f5281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5282b;

    public t1(int i, InputStream inputStream) {
        this.f5281a = inputStream;
        this.f5282b = i;
    }

    public int a() {
        return this.f5282b;
    }

    public final void b() {
        InputStream inputStream = this.f5281a;
        if (inputStream instanceof q1) {
            q1 q1Var = (q1) inputStream;
            q1Var.f = true;
            q1Var.c();
        }
    }
}
