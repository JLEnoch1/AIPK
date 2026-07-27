package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class yp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f28480a;

    public final void f(int i) {
        this.f28480a = i | this.f28480a;
    }

    public void g() {
        this.f28480a = 0;
    }

    public final void h(int i) {
        this.f28480a = (~i) & this.f28480a;
    }

    protected final boolean i(int i) {
        return (this.f28480a & i) == i;
    }

    public final boolean j() {
        return i(268435456);
    }

    public final boolean k() {
        return i(Integer.MIN_VALUE);
    }

    public final boolean l() {
        return i(4);
    }

    public final boolean m() {
        return i(134217728);
    }

    public final boolean n() {
        return i(1);
    }

    public final void o(int i) {
        this.f28480a = i;
    }
}
