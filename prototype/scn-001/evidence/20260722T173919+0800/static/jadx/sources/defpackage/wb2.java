package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class wb2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f27359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final rl1 f27360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final Executor f27361c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f27362a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private rl1 f27363b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private Executor f27364c;

        @NonNull
        @CanIgnoreReturnValue
        public a a(@NonNull jo2 jo2Var) {
            this.f27362a.add(jo2Var);
            return this;
        }

        @NonNull
        public wb2 b() {
            return new wb2(this.f27362a, this.f27363b, this.f27364c, true, null);
        }
    }

    /* synthetic */ wb2(List list, rl1 rl1Var, Executor executor, boolean z, bn5 bn5Var) {
        mz2.l(list, "APIs must not be null.");
        mz2.b(!list.isEmpty(), "APIs must not be empty.");
        if (executor != null) {
            mz2.l(rl1Var, "Listener must not be null when listener executor is set.");
        }
        this.f27359a = list;
        this.f27360b = rl1Var;
        this.f27361c = executor;
    }

    @NonNull
    public static a d() {
        return new a();
    }

    @NonNull
    public List<jo2> a() {
        return this.f27359a;
    }

    @Nullable
    public rl1 b() {
        return this.f27360b;
    }

    @Nullable
    public Executor c() {
        return this.f27361c;
    }
}
