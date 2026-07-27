package defpackage;

import defpackage.ej;

/* JADX INFO: loaded from: classes3.dex */
abstract class te3 {

    public static abstract class a {
        public abstract te3 a();

        abstract a b(qo0 qo0Var);

        abstract a c(kp0<?> kp0Var);

        abstract a d(d04<?, byte[]> d04Var);

        public abstract a e(k04 k04Var);

        public abstract a f(String str);
    }

    te3() {
    }

    public static a a() {
        return new ej.b();
    }

    public abstract qo0 b();

    abstract kp0<?> c();

    public byte[] d() {
        return e().apply(c().b());
    }

    abstract d04<?, byte[]> e();

    public abstract k04 f();

    public abstract String g();
}
