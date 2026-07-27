package com.baidu.mapauto.auth.org.spongycastle.util.encoders;

import com.facebook.stetho.dumpapp.Framer;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f5313a = {48, Framer.STDOUT_FRAME_PREFIX, Framer.STDERR_FRAME_PREFIX, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f5314b = new byte[128];

    public e() {
        a();
    }

    public final void a() {
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr = this.f5314b;
            if (i2 >= bArr.length) {
                break;
            }
            bArr[i2] = -1;
            i2++;
        }
        while (true) {
            byte[] bArr2 = this.f5313a;
            if (i >= bArr2.length) {
                byte[] bArr3 = this.f5314b;
                bArr3[65] = bArr3[97];
                bArr3[66] = bArr3[98];
                bArr3[67] = bArr3[99];
                bArr3[68] = bArr3[100];
                bArr3[69] = bArr3[101];
                bArr3[70] = bArr3[102];
                return;
            }
            this.f5314b[bArr2[i]] = (byte) i;
            i++;
        }
    }
}
