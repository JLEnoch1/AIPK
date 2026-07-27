package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: loaded from: classes4.dex */
final class CurrentParsingState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11840a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private State f11841b = State.NUMERIC;

    private enum State {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    CurrentParsingState() {
    }

    int a() {
        return this.f11840a;
    }

    void b(int i) {
        this.f11840a += i;
    }

    boolean c() {
        return this.f11841b == State.ALPHA;
    }

    boolean d() {
        return this.f11841b == State.ISO_IEC_646;
    }

    void e() {
        this.f11841b = State.ALPHA;
    }

    void f() {
        this.f11841b = State.ISO_IEC_646;
    }

    void g() {
        this.f11841b = State.NUMERIC;
    }

    void h(int i) {
        this.f11840a = i;
    }
}
