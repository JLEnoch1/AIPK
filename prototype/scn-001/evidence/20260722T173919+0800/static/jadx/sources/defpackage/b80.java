package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class b80 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    static class a<T> implements er3<y70<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Throwable f2030a;

        a(Throwable th) {
            this.f2030a = th;
        }

        @Override // defpackage.er3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public y70<T> get() {
            return b80.b(this.f2030a);
        }
    }

    public static <T> er3<y70<T>> a(Throwable th) {
        return new a(th);
    }

    public static <T> y70<T> b(Throwable th) {
        ql3 ql3VarQ = ql3.q();
        ql3VarQ.k(th);
        return ql3VarQ;
    }
}
