package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public interface qe3<E> {

    public static final class a {
        public static /* synthetic */ boolean a(qe3 qe3Var, Throwable th, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
            }
            if ((i & 1) != 0) {
                th = null;
            }
            return qe3Var.n(th);
        }
    }

    void a(e31<? super Throwable, k34> e31Var);

    Object f(E e);

    Object m(E e, o40<? super k34> o40Var);

    boolean n(Throwable th);

    boolean u();
}
