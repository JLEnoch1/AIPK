package com.huawei.updatesdk.a.a.b;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f12756b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue<byte[]> f12757a = new ArrayDeque(0);

    private a() {
    }

    public static a b() {
        return f12756b;
    }

    public void a(byte[] bArr) {
        if (bArr.length == 65536) {
            synchronized (this.f12757a) {
                if (this.f12757a.size() < 32 && !this.f12757a.offer(bArr)) {
                    com.huawei.updatesdk.a.a.c.a.a.a.a("ByteArrayPool", "releaseBytes false");
                }
            }
        }
    }

    public byte[] a() {
        byte[] bArrPoll;
        synchronized (this.f12757a) {
            bArrPoll = this.f12757a.poll();
        }
        return bArrPoll == null ? new byte[65536] : bArrPoll;
    }
}
