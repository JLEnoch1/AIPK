package com.netease.nimlib.push.net.a;

import com.netease.nimlib.o.k;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f15974a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f15975b = false;
    private byte[] d;
    private int g;
    private int i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f15976c = new b();
    private byte[] e = new byte[20];
    private byte[] f = new byte[20];
    private byte[] h = new byte[20];

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f15977a = new c();
    }

    static boolean c() {
        return f15974a && f15975b;
    }

    public void a(int i, ByteBuffer byteBuffer) {
        if (f15974a) {
            if (i >= 1024) {
                i = 1024;
            }
            this.f15976c.a(new com.netease.nimlib.push.net.a.a(byteBuffer.array(), i));
        }
    }

    public void b(int i, byte[] bArr) {
        if (f15974a) {
            if (i >= 20) {
                i = 20;
            }
            byte[] bArr2 = i == 20 ? this.f : new byte[i];
            System.arraycopy(bArr, 0, bArr2, 0, i);
            com.netease.nimlib.log.b.D("#### decrypt header=" + k.a(bArr2));
        }
    }

    public void a(byte[] bArr) {
        if (f15974a && bArr != null && bArr.length >= 4) {
            byte[] bArr2 = new byte[4];
            this.d = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, 4);
        }
    }

    public static c b() {
        return a.f15977a;
    }

    public void a(int i, byte[] bArr) {
        if (f15974a) {
            System.arraycopy(this.e, 0, this.h, 0, 20);
            this.i = this.g;
            for (int i2 = 0; i2 < 20; i2++) {
                this.e[i2] = 0;
            }
            this.g = i;
            int i3 = i < 20 ? i : 20;
            System.arraycopy(bArr, 0, this.e, 0, i3);
            byte[] bArr2 = this.d;
            if (bArr2 == null || bArr2.length < 4) {
                com.netease.nimlib.log.b.D("packet4 null error!!!");
                this.d = new byte[4];
            }
            System.arraycopy(this.d, 0, this.e, 0, 4);
            com.netease.nimlib.log.b.D("######## raw header=" + k.a(this.e, 0, i3) + ", packet size=" + i);
        }
    }

    public void a() {
        if (f15974a) {
            byte[] bArrA = this.f15976c.a(this.h, this.i);
            if (bArrA != null) {
                int length = this.g;
                byte[] bArr = this.e;
                if (length >= bArr.length) {
                    length = bArr.length;
                }
                boolean z = false;
                if (bArrA.length >= length) {
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            z = true;
                            break;
                        } else if (this.e[i] != bArrA[i]) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                String str = "######## check nio read=" + z + ", find nio read=" + k.a(bArrA);
                if (z) {
                    com.netease.nimlib.log.b.D(str);
                } else {
                    com.netease.nimlib.log.b.F(str);
                }
            }
            com.netease.nimlib.log.b.D("----------------------------------------------------------------------");
        }
    }
}
