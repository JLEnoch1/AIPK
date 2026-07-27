package defpackage;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class bm6<TResult, TContinuationResult> implements bn2<TContinuationResult>, lm2, gm2, kn6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f2189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ar3 f2190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final hv6 f2191c;

    public bm6(@NonNull Executor executor, @NonNull ar3 ar3Var, @NonNull hv6 hv6Var) {
        this.f2189a = executor;
        this.f2190b = ar3Var;
        this.f2191c = hv6Var;
    }

    @Override // defpackage.kn6
    public final void a(@NonNull Task1 task1) {
        this.f2189a.execute(new sk6(this, task1));
    }

    @Override // defpackage.gm2
    public final void onCanceled() {
        this.f2191c.r();
    }

    @Override // defpackage.lm2
    public final void onFailure(@NonNull Exception exc) {
        this.f2191c.p(exc);
    }

    @Override // defpackage.bn2
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.f2191c.q(tcontinuationresult);
    }
}
