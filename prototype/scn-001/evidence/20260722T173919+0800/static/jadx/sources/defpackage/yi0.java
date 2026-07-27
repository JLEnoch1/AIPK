package defpackage;

import com.facebook.cache.disk.b;
import com.facebook.cache.disk.c;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public class yi0 implements jv0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private zi0 f28421a;

    public yi0(zi0 zi0Var) {
        this.f28421a = zi0Var;
    }

    public static c b(oi0 oi0Var, b bVar) {
        return c(oi0Var, bVar, Executors.newSingleThreadExecutor());
    }

    public static c c(oi0 oi0Var, b bVar, Executor executor) {
        return new c(bVar, oi0Var.g(), new c.C0407c(oi0Var.j(), oi0Var.i(), oi0Var.e()), oi0Var.d(), oi0Var.c(), oi0Var.f(), oi0Var.getContext(), executor, oi0Var.h());
    }

    @Override // defpackage.jv0
    public iv0 a(oi0 oi0Var) {
        return b(oi0Var, this.f28421a.a(oi0Var));
    }
}
