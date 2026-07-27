package defpackage;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class cf6 implements kn6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f2476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f2477b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private lm2 f2478c;

    public cf6(@NonNull Executor executor, @NonNull lm2 lm2Var) {
        this.f2476a = executor;
        this.f2478c = lm2Var;
    }

    @Override // defpackage.kn6
    public final void a(@NonNull Task1 task1) {
        if (task1.n() || task1.l()) {
            return;
        }
        synchronized (this.f2477b) {
            if (this.f2478c == null) {
                return;
            }
            this.f2476a.execute(new vc6(this, task1));
        }
    }
}
