package xyz.adscope.common.network.exception;

import xyz.adscope.common.network.Headers;

/* JADX INFO: loaded from: classes6.dex */
public class DownloadError extends ReadException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f28154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Headers f28155b;

    public DownloadError(int i, Headers headers, String str) {
        super(str);
        this.f28154a = i;
        this.f28155b = headers;
    }

    public int getCode() {
        return this.f28154a;
    }

    public Headers getHeaders() {
        return this.f28155b;
    }

    public DownloadError(int i, Headers headers, Throwable th) {
        super(th);
        this.f28154a = i;
        this.f28155b = headers;
    }
}
