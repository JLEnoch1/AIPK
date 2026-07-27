package com.huawei.updatesdk.a.a.d;

import com.umeng.analytics.pro.ei;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12763b = 1024;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12764c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f12762a = new byte[1024];

    public static String a(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[bArr.length * 2];
        int i = 0;
        for (byte b2 : bArr) {
            int i2 = i + 1;
            cArr2[i] = cArr[(b2 >>> 4) & 15];
            i = i2 + 1;
            cArr2[i2] = cArr[b2 & ei.m];
        }
        return String.valueOf(cArr2);
    }

    public String a() {
        int i = this.f12764c;
        if (i <= 0) {
            return null;
        }
        try {
            return new String(this.f12762a, 0, i, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public void a(byte[] bArr, int i) {
        if (i <= 0) {
            return;
        }
        byte[] bArr2 = this.f12762a;
        int length = bArr2.length;
        int i2 = this.f12764c;
        if (length - i2 >= i) {
            System.arraycopy(bArr, 0, bArr2, i2, i);
        } else {
            byte[] bArr3 = new byte[(bArr2.length + i) << 1];
            System.arraycopy(bArr2, 0, bArr3, 0, i2);
            System.arraycopy(bArr, 0, bArr3, this.f12764c, i);
            this.f12762a = bArr3;
        }
        this.f12764c += i;
    }
}
