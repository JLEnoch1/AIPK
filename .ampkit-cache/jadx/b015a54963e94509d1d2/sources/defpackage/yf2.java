package defpackage;

/* JADX INFO: loaded from: classes5.dex */
final class yf2<T> implements h43<Object, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private T f28403a;

    @Override // defpackage.h43
    public T a(Object obj, ws1<?> ws1Var) {
        pn1.f(ws1Var, "property");
        T t = this.f28403a;
        if (t != null) {
            return t;
        }
        throw new IllegalStateException("Property " + ws1Var.getName() + " should be initialized before get.");
    }

    @Override // defpackage.h43
    public void b(Object obj, ws1<?> ws1Var, T t) {
        pn1.f(ws1Var, "property");
        pn1.f(t, "value");
        this.f28403a = t;
    }
}
