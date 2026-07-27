package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public abstract class tg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public wg<?> f26488a;

    public abstract void a(wg<?> wgVar, Object obj);

    public final wg<?> b() {
        wg<?> wgVar = this.f26488a;
        if (wgVar != null) {
            return wgVar;
        }
        pn1.x("atomicOp");
        return null;
    }

    public abstract Object c(wg<?> wgVar);

    public final void d(wg<?> wgVar) {
        this.f26488a = wgVar;
    }
}
