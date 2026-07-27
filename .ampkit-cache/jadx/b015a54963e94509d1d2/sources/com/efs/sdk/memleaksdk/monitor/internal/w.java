package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.IOException;
import java.io.InterruptedIOException;

/* JADX INFO: loaded from: classes3.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f8826a = new w() { // from class: com.efs.sdk.memleaksdk.monitor.internal.w.1
        @Override // com.efs.sdk.memleaksdk.monitor.internal.w
        public void a() throws IOException {
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f8827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f8828c;

    public void a() throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException("thread interrupted");
        }
        if (this.f8827b && this.f8828c - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }
}
