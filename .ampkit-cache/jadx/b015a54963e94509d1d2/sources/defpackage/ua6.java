package defpackage;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class ua6 implements kn6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f26745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f26746b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private hm2 f26747c;

    public ua6(@NonNull Executor executor, @NonNull hm2 hm2Var) {
        this.f26745a = executor;
        this.f26747c = hm2Var;
    }

    @Override // defpackage.kn6
    public final void a(@NonNull Task1 task1) {
        synchronized (this.f26746b) {
            if (this.f26747c == null) {
                return;
            }
            this.f26745a.execute(new p86(this, task1));
        }
    }
}
