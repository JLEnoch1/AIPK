package com.efs.sdk.net.a.a;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f8889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteArrayOutputStream f8890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f8891c;
    private final String d;

    public h(f fVar, String str) {
        this.f8889a = fVar;
        this.d = str;
    }

    public final boolean a() {
        return this.f8890b != null;
    }

    public final void b() {
        if (!a()) {
            throw new IllegalStateException("No body found; has createBodySink been called?");
        }
    }
}
