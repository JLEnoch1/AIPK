package com.xiaomi.push.service;

import com.facebook.stetho.dumpapp.Framer;
import com.huawei.hms.framework.common.ContainerUtils;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes5.dex */
public class be {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f19778a = 8;
    private int d = -666;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f1068a = new byte[256];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19780c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19779b = 0;

    public static int a(byte b2) {
        return b2 >= 0 ? b2 : b2 + 256;
    }

    private void a() {
        this.f19780c = 0;
        this.f19779b = 0;
    }

    private void a(int i, byte[] bArr, boolean z) {
        int length = bArr.length;
        for (int i2 = 0; i2 < 256; i2++) {
            this.f1068a[i2] = (byte) i2;
        }
        this.f19780c = 0;
        this.f19779b = 0;
        while (true) {
            int i3 = this.f19779b;
            if (i3 >= i) {
                break;
            }
            int iA = ((this.f19780c + a(this.f1068a[i3])) + a(bArr[this.f19779b % length])) % 256;
            this.f19780c = iA;
            a(this.f1068a, this.f19779b, iA);
            this.f19779b++;
        }
        if (i != 256) {
            this.d = ((this.f19780c + a(this.f1068a[i])) + a(bArr[i % length])) % 256;
        }
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append("S_");
            int i4 = i - 1;
            sb.append(i4);
            sb.append(Constants.COLON_SEPARATOR);
            for (int i5 = 0; i5 <= i; i5++) {
                sb.append(" ");
                sb.append(a(this.f1068a[i5]));
            }
            sb.append("   j_");
            sb.append(i4);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(this.f19780c);
            sb.append("   j_");
            sb.append(i);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(this.d);
            sb.append("   S_");
            sb.append(i4);
            sb.append("[j_");
            sb.append(i4);
            sb.append("]=");
            sb.append(a(this.f1068a[this.f19780c]));
            sb.append("   S_");
            sb.append(i4);
            sb.append("[j_");
            sb.append(i);
            sb.append("]=");
            sb.append(a(this.f1068a[this.d]));
            if (this.f1068a[1] != 0) {
                sb.append("   S[1]!=0");
            }
            com.xiaomi.channel.commonutils.logger.b.m148a(sb.toString());
        }
    }

    private void a(byte[] bArr) {
        a(256, bArr, false);
    }

    private static void a(byte[] bArr, int i, int i2) {
        byte b2 = bArr[i];
        bArr[i] = bArr[i2];
        bArr[i2] = b2;
    }

    public static byte[] a(String str, String str2) {
        byte[] bArrM259a = com.xiaomi.push.bj.m259a(str);
        byte[] bytes = str2.getBytes();
        byte[] bArr = new byte[bArrM259a.length + 1 + bytes.length];
        for (int i = 0; i < bArrM259a.length; i++) {
            bArr[i] = bArrM259a[i];
        }
        bArr[bArrM259a.length] = Framer.STDIN_REQUEST_FRAME_PREFIX;
        for (int i2 = 0; i2 < bytes.length; i2++) {
            bArr[bArrM259a.length + 1 + i2] = bytes[i2];
        }
        return bArr;
    }

    public static byte[] a(byte[] bArr, String str) {
        return a(bArr, com.xiaomi.push.bj.m259a(str));
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr2.length];
        be beVar = new be();
        beVar.a(bArr);
        beVar.a();
        for (int i = 0; i < bArr2.length; i++) {
            bArr3[i] = (byte) (bArr2[i] ^ beVar.m748a());
        }
        return bArr3;
    }

    public static byte[] a(byte[] bArr, byte[] bArr2, boolean z, int i, int i2) {
        byte[] bArr3;
        int i3;
        if (i < 0 || i > bArr2.length || i + i2 > bArr2.length) {
            throw new IllegalArgumentException("start = " + i + " len = " + i2);
        }
        if (z) {
            bArr3 = bArr2;
            i3 = i;
        } else {
            bArr3 = new byte[i2];
            i3 = 0;
        }
        be beVar = new be();
        beVar.a(bArr);
        beVar.a();
        for (int i4 = 0; i4 < i2; i4++) {
            bArr3[i3 + i4] = (byte) (bArr2[i + i4] ^ beVar.m748a());
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    byte m748a() {
        int i = (this.f19779b + 1) % 256;
        this.f19779b = i;
        int iA = (this.f19780c + a(this.f1068a[i])) % 256;
        this.f19780c = iA;
        a(this.f1068a, this.f19779b, iA);
        byte[] bArr = this.f1068a;
        return bArr[(a(bArr[this.f19779b]) + a(this.f1068a[this.f19780c])) % 256];
    }
}
