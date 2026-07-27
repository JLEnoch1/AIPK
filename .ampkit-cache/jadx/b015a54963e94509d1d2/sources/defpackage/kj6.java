package defpackage;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class kj6 implements kn6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f23386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f23387b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private bn2 f23388c;

    public kj6(@NonNull Executor executor, @NonNull bn2 bn2Var) {
        this.f23386a = executor;
        this.f23388c = bn2Var;
    }

    @Override // defpackage.kn6
    public final void a(@NonNull Task1 task1) {
        if (task1.n()) {
            synchronized (this.f23387b) {
                if (this.f23388c == null) {
                    return;
                }
                this.f23386a.execute(new ih6(this, task1));
            }
        }
    }
}
