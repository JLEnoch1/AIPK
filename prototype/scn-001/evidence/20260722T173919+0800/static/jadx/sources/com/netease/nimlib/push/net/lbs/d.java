package com.netease.nimlib.push.net.lbs;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f16034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String[] f16035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String[] f16036c;
    private int d;
    private int e;
    private int f;
    private boolean g;

    public d(String str, String[] strArr, String[] strArr2, int i) {
        this.f16034a = str;
        this.f16035b = strArr;
        this.f16036c = strArr2;
        this.d = i;
    }

    public void a(String[] strArr) {
        this.f16035b = strArr;
        this.f = 0;
        this.e = 0;
    }

    void b(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        this.f16036c = strArr;
    }

    int c() {
        String[] strArr = this.f16036c;
        if (strArr != null) {
            return strArr.length;
        }
        return 0;
    }

    int d() {
        String[] strArr = this.f16035b;
        if (strArr != null) {
            return strArr.length;
        }
        return 0;
    }

    public String toString() {
        return "ServerData{moveIndex=" + this.f + ", linkCount=" + d() + ", defLinkCount=" + c() + ", useDef=" + this.g + ", retryCount=" + this.e + ", retryLimit=" + this.d + ", key=" + this.f16034a + '}';
    }

    public String b() {
        String[] strArr = this.f16035b;
        if (strArr != null && strArr.length > 0) {
            this.g = false;
            return strArr[this.f];
        }
        String[] strArr2 = this.f16036c;
        if (strArr2 == null || strArr2.length <= 0) {
            return null;
        }
        this.g = true;
        return strArr2[this.f % strArr2.length];
    }

    public boolean a() {
        String[] strArr = this.f16035b;
        boolean z = strArr != null && strArr.length > 0;
        if (this.g) {
            return z;
        }
        if (z) {
            int i = this.e + 1;
            this.e = i;
            if (i >= this.d) {
                this.e = 0;
                int i2 = this.f;
                if (i2 >= strArr.length - 1) {
                    this.f16035b = null;
                    return false;
                }
                this.f = (i2 + 1) % strArr.length;
            }
            return true;
        }
        this.f16035b = null;
        return false;
    }
}
