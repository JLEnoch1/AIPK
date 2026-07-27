package defpackage;

import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes3.dex */
public final class gy0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseBooleanArray f21683a;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseBooleanArray f21684a = new SparseBooleanArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f21685b;

        @CanIgnoreReturnValue
        public b a(int i) {
            mf.g(!this.f21685b);
            this.f21684a.append(i, true);
            return this;
        }

        @CanIgnoreReturnValue
        public b b(gy0 gy0Var) {
            for (int i = 0; i < gy0Var.c(); i++) {
                a(gy0Var.b(i));
            }
            return this;
        }

        @CanIgnoreReturnValue
        public b c(int... iArr) {
            for (int i : iArr) {
                a(i);
            }
            return this;
        }

        @CanIgnoreReturnValue
        public b d(int i, boolean z) {
            return z ? a(i) : this;
        }

        public gy0 e() {
            mf.g(!this.f21685b);
            this.f21685b = true;
            return new gy0(this.f21684a);
        }
    }

    public boolean a(int i) {
        return this.f21683a.get(i);
    }

    public int b(int i) {
        mf.c(i, 0, c());
        return this.f21683a.keyAt(i);
    }

    public int c() {
        return this.f21683a.size();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gy0)) {
            return false;
        }
        gy0 gy0Var = (gy0) obj;
        if (p54.f25124a >= 24) {
            return this.f21683a.equals(gy0Var.f21683a);
        }
        if (c() != gy0Var.c()) {
            return false;
        }
        for (int i = 0; i < c(); i++) {
            if (b(i) != gy0Var.b(i)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (p54.f25124a >= 24) {
            return this.f21683a.hashCode();
        }
        int iC = c();
        for (int i = 0; i < c(); i++) {
            iC = (iC * 31) + b(i);
        }
        return iC;
    }

    private gy0(SparseBooleanArray sparseBooleanArray) {
        this.f21683a = sparseBooleanArray;
    }
}
