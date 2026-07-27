package com.google.zxing;

import io.jsonwebtoken.JwtParser;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5962b;

    protected i(int i6, int i7) {
        this.f5961a = i6;
        this.f5962b = i7;
    }

    public final int a() {
        return this.f5962b;
    }

    public abstract byte[] b();

    public abstract byte[] c(int i6, byte[] bArr);

    public final int d() {
        return this.f5961a;
    }

    public final String toString() {
        int i6 = this.f5961a;
        byte[] bArrC = new byte[i6];
        StringBuilder sb = new StringBuilder(this.f5962b * (i6 + 1));
        for (int i7 = 0; i7 < this.f5962b; i7++) {
            bArrC = c(i7, bArrC);
            for (int i8 = 0; i8 < this.f5961a; i8++) {
                int i9 = bArrC[i8] & 255;
                sb.append(i9 < 64 ? '#' : i9 < 128 ? '+' : i9 < 192 ? JwtParser.SEPARATOR_CHAR : ' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
