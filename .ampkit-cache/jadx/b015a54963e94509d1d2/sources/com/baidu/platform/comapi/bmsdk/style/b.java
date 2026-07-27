package com.baidu.platform.comapi.bmsdk.style;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f5785a = new int[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f5786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f5787c;
    public int[] d;

    private static void a(int[] iArr, ByteBuffer byteBuffer) {
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            iArr[i] = byteBuffer.getInt();
        }
    }

    private static void a(int i) {
        if (i == 0 || (i & 1) != 0) {
            throw new RuntimeException("invalid nine-patch: " + i);
        }
    }

    public static b a(byte[] bArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
        if (byteBufferOrder.get() == 0) {
            return null;
        }
        b bVar = new b();
        bVar.f5786b = new int[byteBufferOrder.get()];
        bVar.f5787c = new int[byteBufferOrder.get()];
        bVar.d = new int[byteBufferOrder.get()];
        a(bVar.f5786b.length);
        a(bVar.f5787c.length);
        byteBufferOrder.getInt();
        byteBufferOrder.getInt();
        bVar.f5785a[0] = byteBufferOrder.getInt();
        bVar.f5785a[1] = byteBufferOrder.getInt();
        bVar.f5785a[2] = byteBufferOrder.getInt();
        bVar.f5785a[3] = byteBufferOrder.getInt();
        byteBufferOrder.getInt();
        a(bVar.f5786b, byteBufferOrder);
        a(bVar.f5787c, byteBufferOrder);
        a(bVar.d, byteBufferOrder);
        return bVar;
    }
}
