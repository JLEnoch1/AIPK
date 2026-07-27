package com.netease.nimlib.net.a.b.a;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
final class d implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String[] f15719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String[] f15720b;

    d(String[] strArr, String[] strArr2) {
        this.f15719a = strArr;
        this.f15720b = strArr2;
    }

    String[] a() {
        int i;
        String[] strArr = this.f15719a;
        int i2 = 0;
        int length = strArr == null ? 0 : strArr.length;
        String[] strArr2 = this.f15720b;
        String[] strArr3 = new String[length + (strArr2 == null ? 0 : strArr2.length)];
        if (strArr != null) {
            int length2 = strArr.length;
            int i3 = 0;
            i = 0;
            while (i3 < length2) {
                strArr3[i] = strArr[i3];
                i3++;
                i++;
            }
        } else {
            i = 0;
        }
        String[] strArr4 = this.f15720b;
        if (strArr4 != null) {
            int length3 = strArr4.length;
            while (i2 < length3) {
                strArr3[i] = strArr4[i2];
                i2++;
                i++;
            }
        }
        return strArr3;
    }

    int b() {
        String[] strArr = this.f15720b;
        if (strArr != null) {
            return strArr.length;
        }
        return 0;
    }

    int c() {
        String[] strArr = this.f15719a;
        if (strArr != null) {
            return strArr.length;
        }
        return 0;
    }
}
