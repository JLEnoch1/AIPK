package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;

/* JADX INFO: loaded from: classes4.dex */
final class o extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11851c;

    o(int i, int i2, int i3) throws FormatException {
        super(i);
        if (i2 < 0 || i2 > 10 || i3 < 0 || i3 > 10) {
            throw FormatException.getFormatInstance();
        }
        this.f11850b = i2;
        this.f11851c = i3;
    }

    int b() {
        return this.f11850b;
    }

    int c() {
        return this.f11851c;
    }

    boolean d() {
        return this.f11850b == 10;
    }

    boolean e() {
        return this.f11851c == 10;
    }
}
