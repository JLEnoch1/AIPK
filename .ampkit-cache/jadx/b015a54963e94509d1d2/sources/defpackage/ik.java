package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class ik {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f22258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final Executor f22259c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f22260a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f22261b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private Executor f22262c;

        @NonNull
        public ik a() {
            return new ik(this.f22260a, this.f22261b, this.f22262c, null, null);
        }

        @NonNull
        public a b(int i, @NonNull int... iArr) {
            this.f22260a = i;
            if (iArr != null) {
                for (int i2 : iArr) {
                    this.f22260a = i2 | this.f22260a;
                }
            }
            return this;
        }
    }

    /* synthetic */ ik(int i, boolean z, Executor executor, ui4 ui4Var, np5 np5Var) {
        this.f22257a = i;
        this.f22258b = z;
        this.f22259c = executor;
    }

    public final int a() {
        return this.f22257a;
    }

    @Nullable
    public final ui4 b() {
        return null;
    }

    @Nullable
    public final Executor c() {
        return this.f22259c;
    }

    public final boolean d() {
        return this.f22258b;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ik)) {
            return false;
        }
        ik ikVar = (ik) obj;
        return this.f22257a == ikVar.f22257a && this.f22258b == ikVar.f22258b && rl2.a(this.f22259c, ikVar.f22259c) && rl2.a(null, null);
    }

    public int hashCode() {
        return rl2.b(Integer.valueOf(this.f22257a), Boolean.valueOf(this.f22258b), this.f22259c, null);
    }
}
