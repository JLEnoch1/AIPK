package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class c33<T> extends g0<T> {
    private final b<T> h;

    private static final class b<T2> extends f0<T2, c33<T2>> {
        private final int e;
        private final int f;

        b(org.greenrobot.greendao.a<T2, ?> aVar, String str, String[] strArr, int i, int i2) {
            super(aVar, str, strArr);
            this.e = i;
            this.f = i2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.f0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public c33<T2> a() {
            return new c33<>(this, this.f20655b, this.f20654a, (String[]) this.f20656c.clone(), this.e, this.f);
        }
    }

    static <T2> c33<T2> c(org.greenrobot.greendao.a<T2, ?> aVar, String str, Object[] objArr, int i, int i2) {
        return new b(aVar, str, e0.b(objArr), i, i2).b();
    }

    public static <T2> c33<T2> e(org.greenrobot.greendao.a<T2, ?> aVar, String str, Object[] objArr) {
        return c(aVar, str, objArr, -1, -1);
    }

    public c33<T> d() {
        return (c33) this.h.c(this);
    }

    public List<T> f() {
        a();
        return this.f20322b.a(this.f20321a.getDatabase().g(this.f20323c, this.d));
    }

    public T g() {
        a();
        return this.f20322b.b(this.f20321a.getDatabase().g(this.f20323c, this.d));
    }

    private c33(b<T> bVar, org.greenrobot.greendao.a<T, ?> aVar, String str, String[] strArr, int i, int i2) {
        super(aVar, str, strArr, i, i2);
        this.h = bVar;
    }
}
