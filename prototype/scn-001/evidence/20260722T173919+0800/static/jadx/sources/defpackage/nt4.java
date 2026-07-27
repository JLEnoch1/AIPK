package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class nt4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cx4 f24644a;

    public nt4(cx4 cx4Var) {
        this.f24644a = cx4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        cx4 cx4Var = this.f24644a;
        cx4Var.h.release();
        cx4Var.a();
        cx4Var.f19966b = 6;
        int i = cx4Var.k;
        if (12 == i || 13 == i) {
            cx4Var.k = -1;
        } else {
            x25.b(cx4Var.g, i);
        }
    }
}
