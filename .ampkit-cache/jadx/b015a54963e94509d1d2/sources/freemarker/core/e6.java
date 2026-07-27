package freemarker.core;

import defpackage.du3;

/* JADX INFO: loaded from: classes5.dex */
abstract class e6 extends q7 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f21055b;

    protected e6(du3 du3Var, boolean z) {
        super(du3Var);
        this.f21055b = z;
    }

    final boolean d() {
        return this.f21055b;
    }

    protected abstract e6 e();

    final e6 g() {
        return d() ? this : e();
    }
}
