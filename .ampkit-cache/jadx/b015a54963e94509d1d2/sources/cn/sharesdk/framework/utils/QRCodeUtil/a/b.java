package cn.sharesdk.framework.utils.QRCodeUtil.a;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[][] f2820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2822c;

    public b(int i, int i2) {
        this.f2820a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i2, i);
        this.f2821b = i;
        this.f2822c = i2;
    }

    public int a() {
        return this.f2822c;
    }

    public int b() {
        return this.f2821b;
    }

    public byte[][] c() {
        return this.f2820a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.f2821b * 2 * this.f2822c) + 2);
        for (int i = 0; i < this.f2822c; i++) {
            byte[] bArr = this.f2820a[i];
            for (int i2 = 0; i2 < this.f2821b; i2++) {
                byte b2 = bArr[i2];
                if (b2 == 0) {
                    sb.append(" 0");
                } else if (b2 != 1) {
                    sb.append("\t");
                } else {
                    sb.append(" 1");
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public byte a(int i, int i2) {
        return this.f2820a[i2][i];
    }

    public void a(int i, int i2, int i3) {
        this.f2820a[i2][i] = (byte) i3;
    }

    public void a(int i, int i2, boolean z) {
        this.f2820a[i2][i] = z ? (byte) 1 : (byte) 0;
    }

    public void a(byte b2) {
        for (byte[] bArr : this.f2820a) {
            Arrays.fill(bArr, b2);
        }
    }
}
