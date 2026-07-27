package defpackage;

import io.sentry.b;
import io.sentry.p1;
import io.sentry.r1;
import io.sentry.t1;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class w13 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private mg3 f27271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private r1 f27272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private r1 f27273c;
    private Boolean d;
    private b e;

    public w13() {
        this(new mg3(), new r1(), null, null, null);
    }

    private static b a(b bVar) {
        if (bVar != null) {
            return new b(bVar);
        }
        return null;
    }

    public b b() {
        return this.e;
    }

    public r1 c() {
        return this.f27273c;
    }

    public r1 d() {
        return this.f27272b;
    }

    public mg3 e() {
        return this.f27271a;
    }

    public Boolean f() {
        return this.d;
    }

    public void g(b bVar) {
        this.e = bVar;
    }

    public p1 h() {
        p1 p1Var = new p1(this.f27271a, this.f27272b, "default", null, null);
        p1Var.m("auto");
        return p1Var;
    }

    public t1 i() {
        b bVar = this.e;
        if (bVar != null) {
            return bVar.H();
        }
        return null;
    }

    public w13(w13 w13Var) {
        this(w13Var.e(), w13Var.d(), w13Var.c(), a(w13Var.b()), w13Var.f());
    }

    public w13(mg3 mg3Var, r1 r1Var, r1 r1Var2, b bVar, Boolean bool) {
        this.f27271a = mg3Var;
        this.f27272b = r1Var;
        this.f27273c = r1Var2;
        this.e = bVar;
        this.d = bool;
    }
}
