package com.xiaomi.push;

import com.icinfo.fastjson.asm.Label;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19328a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final OutputStream f313a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final byte[] f314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19329b;

    public static class a extends IOException {
        a() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    private c(OutputStream outputStream, byte[] bArr) {
        this.f313a = outputStream;
        this.f314a = bArr;
        this.f19329b = 0;
        this.f19328a = bArr.length;
    }

    private c(byte[] bArr, int i, int i2) {
        this.f313a = null;
        this.f314a = bArr;
        this.f19329b = i;
        this.f19328a = i + i2;
    }

    public static int a(int i) {
        if (i >= 0) {
            return d(i);
        }
        return 10;
    }

    public static int a(int i, int i2) {
        return c(i) + a(i2);
    }

    public static int a(int i, long j) {
        return c(i) + a(j);
    }

    public static int a(int i, com.xiaomi.push.a aVar) {
        return c(i) + a(aVar);
    }

    public static int a(int i, e eVar) {
        return c(i) + a(eVar);
    }

    public static int a(int i, String str) {
        return c(i) + a(str);
    }

    public static int a(int i, boolean z) {
        return c(i) + a(z);
    }

    public static int a(long j) {
        return c(j);
    }

    public static int a(com.xiaomi.push.a aVar) {
        return d(aVar.a()) + aVar.a();
    }

    public static int a(e eVar) {
        int iB = eVar.b();
        return d(iB) + iB;
    }

    public static int a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            return d(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("UTF-8 not supported.");
        }
    }

    public static int a(boolean z) {
        return 1;
    }

    public static c a(OutputStream outputStream) {
        return a(outputStream, 4096);
    }

    public static c a(OutputStream outputStream, int i) {
        return new c(outputStream, new byte[i]);
    }

    public static c a(byte[] bArr, int i, int i2) {
        return new c(bArr, i, i2);
    }

    public static int b(int i) {
        return d(i);
    }

    public static int b(int i, int i2) {
        return c(i) + b(i2);
    }

    public static int b(int i, long j) {
        return c(i) + b(j);
    }

    public static int b(long j) {
        return c(j);
    }

    public static int c(int i) {
        return d(f.a(i, 0));
    }

    public static int c(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    private void c() throws IOException {
        OutputStream outputStream = this.f313a;
        if (outputStream == null) {
            throw new a();
        }
        outputStream.write(this.f314a, 0, this.f19329b);
        this.f19329b = 0;
    }

    public static int d(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & Label.FORWARD_REFERENCE_TYPE_MASK) == 0 ? 4 : 5;
    }

    public int a() {
        if (this.f313a == null) {
            return this.f19328a - this.f19329b;
        }
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array.");
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m272a() throws IOException {
        if (this.f313a != null) {
            c();
        }
    }

    public void a(byte b2) throws IOException {
        if (this.f19329b == this.f19328a) {
            c();
        }
        byte[] bArr = this.f314a;
        int i = this.f19329b;
        this.f19329b = i + 1;
        bArr[i] = b2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m273a(int i) throws IOException {
        if (i >= 0) {
            m292d(i);
        } else {
            m291c(i);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m274a(int i, int i2) throws IOException {
        c(i, 0);
        m273a(i2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m275a(int i, long j) throws IOException {
        c(i, 0);
        m280a(j);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m276a(int i, com.xiaomi.push.a aVar) throws IOException {
        c(i, 2);
        m281a(aVar);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m277a(int i, e eVar) throws IOException {
        c(i, 2);
        m282a(eVar);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m278a(int i, String str) throws IOException {
        c(i, 2);
        m283a(str);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m279a(int i, boolean z) throws IOException {
        c(i, 0);
        m284a(z);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m280a(long j) throws IOException {
        m291c(j);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m281a(com.xiaomi.push.a aVar) throws IOException {
        byte[] bArrM215a = aVar.m215a();
        m292d(bArrM215a.length);
        a(bArrM215a);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m282a(e eVar) throws IOException {
        m292d(eVar.a());
        eVar.a(this);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m283a(String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        m292d(bytes.length);
        a(bytes);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m284a(boolean z) throws IOException {
        m290c(z ? 1 : 0);
    }

    public void a(byte[] bArr) throws IOException {
        m285a(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m285a(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f19328a;
        int i4 = this.f19329b;
        if (i3 - i4 >= i2) {
            System.arraycopy(bArr, i, this.f314a, i4, i2);
            this.f19329b += i2;
            return;
        }
        int i5 = i3 - i4;
        System.arraycopy(bArr, i, this.f314a, i4, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.f19329b = this.f19328a;
        c();
        if (i7 > this.f19328a) {
            this.f313a.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, this.f314a, 0, i7);
            this.f19329b = i7;
        }
    }

    public void b() {
        if (a() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m286b(int i) throws IOException {
        m292d(i);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m287b(int i, int i2) throws IOException {
        c(i, 0);
        m286b(i2);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m288b(int i, long j) throws IOException {
        c(i, 0);
        m289b(j);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m289b(long j) throws IOException {
        m291c(j);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public void m290c(int i) throws IOException {
        a((byte) i);
    }

    public void c(int i, int i2) throws IOException {
        m292d(f.a(i, i2));
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public void m291c(long j) throws IOException {
        while (((-128) & j) != 0) {
            m290c((((int) j) & 127) | 128);
            j >>>= 7;
        }
        m290c((int) j);
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public void m292d(int i) throws IOException {
        while ((i & (-128)) != 0) {
            m290c((i & 127) | 128);
            i >>>= 7;
        }
        m290c(i);
    }
}
