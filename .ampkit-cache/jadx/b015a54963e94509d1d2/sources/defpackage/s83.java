package defpackage;

import kotlin.Result;

/* JADX INFO: loaded from: classes5.dex */
final class s83 extends hq1 {
    private final o40<k34> e;

    /* JADX WARN: Multi-variable type inference failed */
    public s83(o40<? super k34> o40Var) {
        this.e = o40Var;
    }

    @Override // defpackage.o00
    public void P(Throwable th) {
        o40<k34> o40Var = this.e;
        Result.a aVar = Result.Companion;
        o40Var.resumeWith(Result.m788constructorimpl(k34.f23233a));
    }

    @Override // defpackage.e31
    public /* bridge */ /* synthetic */ k34 invoke(Throwable th) {
        P(th);
        return k34.f23233a;
    }
}
