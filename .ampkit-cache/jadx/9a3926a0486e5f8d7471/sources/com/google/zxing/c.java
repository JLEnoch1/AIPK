package com.google.zxing;

import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f5959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private s3.b f5960b;

    public c(b bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("Binarizer must be non-null.");
        }
        this.f5959a = bVar;
    }

    public s3.b a() {
        if (this.f5960b == null) {
            this.f5960b = this.f5959a.a();
        }
        return this.f5960b;
    }

    public String toString() {
        try {
            return a().toString();
        } catch (k unused) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
    }
}
