package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class yl1<K, V> implements t62<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t62<K, V> f28452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v62 f28453b;

    public yl1(t62<K, V> t62Var, v62 v62Var) {
        this.f28452a = t62Var;
        this.f28453b = v62Var;
    }

    @Override // defpackage.t62
    public yx<V> a(K k, yx<V> yxVar) {
        this.f28453b.b();
        return this.f28452a.a(k, yxVar);
    }

    @Override // defpackage.t62
    public yx<V> get(K k) {
        yx<V> yxVar = this.f28452a.get(k);
        if (yxVar == null) {
            this.f28453b.c();
        } else {
            this.f28453b.a(k);
        }
        return yxVar;
    }
}
