package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class fr3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final er3<Boolean> f20890a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final er3<Boolean> f20891b = new c();

    /* JADX INFO: Add missing generic type declarations: [T] */
    static class a<T> implements er3<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f20892a;

        a(Object obj) {
            this.f20892a = obj;
        }

        @Override // defpackage.er3
        public T get() {
            return (T) this.f20892a;
        }
    }

    static class b implements er3<Boolean> {
        b() {
        }

        @Override // defpackage.er3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean get() {
            return Boolean.TRUE;
        }
    }

    static class c implements er3<Boolean> {
        c() {
        }

        @Override // defpackage.er3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean get() {
            return Boolean.FALSE;
        }
    }

    public static <T> er3<T> a(T t) {
        return new a(t);
    }
}
