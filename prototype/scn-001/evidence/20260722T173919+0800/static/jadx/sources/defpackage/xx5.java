package defpackage;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class xx5 implements kn6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f27901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n40 f27902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final hv6 f27903c;

    public xx5(@NonNull Executor executor, @NonNull n40 n40Var, @NonNull hv6 hv6Var) {
        this.f27901a = executor;
        this.f27902b = n40Var;
        this.f27903c = hv6Var;
    }

    @Override // defpackage.kn6
    public final void a(@NonNull Task1 task1) {
        this.f27901a.execute(new fw5(this, task1));
    }
}
