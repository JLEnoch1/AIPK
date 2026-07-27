package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public abstract class gn2 {
    public abstract wg<?> a();

    public final boolean b(gn2 gn2Var) {
        wg<?> wgVarA;
        wg<?> wgVarA2 = a();
        return (wgVarA2 == null || (wgVarA = gn2Var.a()) == null || wgVarA2.g() >= wgVarA.g()) ? false : true;
    }

    public abstract Object c(Object obj);

    public String toString() {
        return n90.a(this) + '@' + n90.b(this);
    }
}
