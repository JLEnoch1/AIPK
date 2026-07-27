package w1;

import android.os.Handler;
import com.google.android.exoplayer2.y1;

/* JADX INFO: loaded from: classes.dex */
public interface v {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f14464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f14465b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f14466c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f14467d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f14468e;

        public a(Object obj) {
            this(obj, -1L);
        }

        public a a(Object obj) {
            return this.f14464a.equals(obj) ? this : new a(obj, this.f14465b, this.f14466c, this.f14467d, this.f14468e);
        }

        public boolean b() {
            return this.f14465b != -1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f14464a.equals(aVar.f14464a) && this.f14465b == aVar.f14465b && this.f14466c == aVar.f14466c && this.f14467d == aVar.f14467d && this.f14468e == aVar.f14468e;
        }

        public int hashCode() {
            return ((((((((527 + this.f14464a.hashCode()) * 31) + this.f14465b) * 31) + this.f14466c) * 31) + ((int) this.f14467d)) * 31) + this.f14468e;
        }

        public a(Object obj, int i6, int i7, long j6) {
            this(obj, i6, i7, j6, -1);
        }

        private a(Object obj, int i6, int i7, long j6, int i8) {
            this.f14464a = obj;
            this.f14465b = i6;
            this.f14466c = i7;
            this.f14467d = j6;
            this.f14468e = i8;
        }

        public a(Object obj, long j6) {
            this(obj, -1, -1, j6, -1);
        }

        public a(Object obj, long j6, int i6) {
            this(obj, -1, -1, j6, i6);
        }
    }

    public interface b {
        void a(v vVar, y1 y1Var);
    }

    com.google.android.exoplayer2.w0 a();

    void b(b bVar);

    void c(b bVar);

    void d(Handler handler, com.google.android.exoplayer2.drm.t tVar);

    void e();

    boolean f();

    y1 g();

    void i(t tVar);

    void j(b bVar);

    void l(b bVar, q2.i0 i0Var);

    void n(Handler handler, e0 e0Var);

    t o(a aVar, q2.b bVar, long j6);

    void r(e0 e0Var);
}
