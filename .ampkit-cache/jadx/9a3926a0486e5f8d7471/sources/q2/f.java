package q2;

import com.google.android.exoplayer2.util.s0;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class f implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f12978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f12979b = new ArrayList(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private o f12981d;

    protected f(boolean z5) {
        this.f12978a = z5;
    }

    @Override // q2.l
    public /* synthetic */ Map f() {
        return k.a(this);
    }

    @Override // q2.l
    public final void i(i0 i0Var) {
        com.google.android.exoplayer2.util.a.e(i0Var);
        if (this.f12979b.contains(i0Var)) {
            return;
        }
        this.f12979b.add(i0Var);
        this.f12980c++;
    }

    protected final void q(int i6) {
        o oVar = (o) s0.j(this.f12981d);
        for (int i7 = 0; i7 < this.f12980c; i7++) {
            ((i0) this.f12979b.get(i7)).g(this, oVar, this.f12978a, i6);
        }
    }

    protected final void r() {
        o oVar = (o) s0.j(this.f12981d);
        for (int i6 = 0; i6 < this.f12980c; i6++) {
            ((i0) this.f12979b.get(i6)).d(this, oVar, this.f12978a);
        }
        this.f12981d = null;
    }

    protected final void s(o oVar) {
        for (int i6 = 0; i6 < this.f12980c; i6++) {
            ((i0) this.f12979b.get(i6)).f(this, oVar, this.f12978a);
        }
    }

    protected final void t(o oVar) {
        this.f12981d = oVar;
        for (int i6 = 0; i6 < this.f12980c; i6++) {
            ((i0) this.f12979b.get(i6)).a(this, oVar, this.f12978a);
        }
    }
}
