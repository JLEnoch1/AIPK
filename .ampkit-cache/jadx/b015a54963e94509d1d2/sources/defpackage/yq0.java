package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class yq0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g23 f28484a;

    public yq0(@NonNull g23 g23Var) {
        this.f28484a = g23Var;
    }

    @NonNull
    public Executor a(@Nullable Executor executor) {
        return executor != null ? executor : (Executor) this.f28484a.get();
    }
}
