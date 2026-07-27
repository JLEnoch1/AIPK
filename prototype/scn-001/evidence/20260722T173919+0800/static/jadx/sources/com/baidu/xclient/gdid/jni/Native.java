package com.baidu.xclient.gdid.jni;

import com.baidu.xclient.gdid.j.f;

/* JADX INFO: loaded from: classes2.dex */
public class Native {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f6208a = "";

    static {
        try {
            System.loadLibrary("tiny_magic");
        } catch (Throwable th) {
            f6208a = f.b(th).replaceAll("\t", ";").replaceAll("\n", ";");
            throw th;
        }
    }

    public String a() {
        return f6208a;
    }

    public native byte[] ac(byte[] bArr, byte[] bArr2);

    public native byte[] acn(byte[] bArr, byte[] bArr2);

    public native byte[] dc(byte[] bArr, byte[] bArr2);

    public native byte[] dcn(byte[] bArr, byte[] bArr2);

    public native Object jnictl(int i, Object obj, Object obj2, Object obj3);
}
