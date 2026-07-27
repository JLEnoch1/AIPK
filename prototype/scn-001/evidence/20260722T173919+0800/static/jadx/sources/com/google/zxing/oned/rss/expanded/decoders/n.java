package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: loaded from: classes4.dex */
final class n extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11849c;
    private final boolean d;

    n(int i, String str) {
        super(i);
        this.f11848b = str;
        this.d = false;
        this.f11849c = 0;
    }

    String b() {
        return this.f11848b;
    }

    int c() {
        return this.f11849c;
    }

    boolean d() {
        return this.d;
    }

    n(int i, String str, int i2) {
        super(i);
        this.d = true;
        this.f11849c = i2;
        this.f11848b = str;
    }
}
