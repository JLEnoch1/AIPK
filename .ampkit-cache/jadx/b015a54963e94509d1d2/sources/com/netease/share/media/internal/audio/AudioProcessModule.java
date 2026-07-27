package com.netease.share.media.internal.audio;

/* JADX INFO: loaded from: classes4.dex */
public class AudioProcessModule {
    static native boolean Create(int i, byte b2, boolean z);

    static native void Free();

    static native int Process(byte[] bArr, int i, byte[] bArr2);

    public static synchronized boolean a(int i, byte b2, boolean z) {
        return Create(i, b2, z);
    }

    public static synchronized void a() {
        Free();
    }

    public static synchronized int a(byte[] bArr, int i, byte[] bArr2) {
        return Process(bArr, i, bArr2);
    }
}
