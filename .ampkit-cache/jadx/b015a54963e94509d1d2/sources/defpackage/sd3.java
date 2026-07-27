package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface sd3 {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ud3 f26159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ud3 f26160b;

        public a(ud3 ud3Var) {
            this(ud3Var, ud3Var);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f26159a.equals(aVar.f26159a) && this.f26160b.equals(aVar.f26160b);
        }

        public int hashCode() {
            return (this.f26159a.hashCode() * 31) + this.f26160b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(this.f26159a);
            if (this.f26159a.equals(this.f26160b)) {
                str = "";
            } else {
                str = ", " + this.f26160b;
            }
            sb.append(str);
            sb.append("]");
            return sb.toString();
        }

        public a(ud3 ud3Var, ud3 ud3Var2) {
            this.f26159a = (ud3) mf.e(ud3Var);
            this.f26160b = (ud3) mf.e(ud3Var2);
        }
    }

    public static class b implements sd3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f26161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f26162b;

        public b(long j) {
            this(j, 0L);
        }

        @Override // defpackage.sd3
        public a f(long j) {
            return this.f26162b;
        }

        @Override // defpackage.sd3
        public boolean h() {
            return false;
        }

        @Override // defpackage.sd3
        public long i() {
            return this.f26161a;
        }

        public b(long j, long j2) {
            this.f26161a = j;
            this.f26162b = new a(j2 == 0 ? ud3.f26768c : new ud3(0L, j2));
        }
    }

    a f(long j);

    boolean h();

    long i();
}
