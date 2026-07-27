package com.umeng.analytics.pro;

/* JADX INFO: loaded from: classes5.dex */
public class da {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private short[] f18401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f18402b = -1;

    public da(int i) {
        this.f18401a = new short[i];
    }

    private void d() {
        short[] sArr = this.f18401a;
        short[] sArr2 = new short[sArr.length * 2];
        System.arraycopy(sArr, 0, sArr2, 0, sArr.length);
        this.f18401a = sArr2;
    }

    public short a() {
        short[] sArr = this.f18401a;
        int i = this.f18402b;
        this.f18402b = i - 1;
        return sArr[i];
    }

    public short b() {
        return this.f18401a[this.f18402b];
    }

    public void c() {
        this.f18402b = -1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<ShortStack vector:[");
        for (int i = 0; i < this.f18401a.length; i++) {
            if (i != 0) {
                sb.append(" ");
            }
            if (i == this.f18402b) {
                sb.append(">>");
            }
            sb.append((int) this.f18401a[i]);
            if (i == this.f18402b) {
                sb.append("<<");
            }
        }
        sb.append("]>");
        return sb.toString();
    }

    public void a(short s) {
        if (this.f18401a.length == this.f18402b + 1) {
            d();
        }
        short[] sArr = this.f18401a;
        int i = this.f18402b + 1;
        this.f18402b = i;
        sArr[i] = s;
    }
}
