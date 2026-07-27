package defpackage;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class i66 implements kn6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f22117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f22118b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private gm2 f22119c;

    public i66(@NonNull Executor executor, @NonNull gm2 gm2Var) {
        this.f22117a = executor;
        this.f22119c = gm2Var;
    }

    @Override // defpackage.kn6
    public final void a(@NonNull Task1 task1) {
        if (task1.l()) {
            synchronized (this.f22118b) {
                if (this.f22119c == null) {
                    return;
                }
                this.f22117a.execute(new w36(this));
            }
        }
    }
}
