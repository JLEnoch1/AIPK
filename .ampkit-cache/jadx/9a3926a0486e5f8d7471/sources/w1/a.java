package w1;

import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.drm.t;
import com.google.android.exoplayer2.y1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import w1.e0;
import w1.v;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f14185a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashSet f14186b = new HashSet(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e0.a f14187c = new e0.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t.a f14188d = new t.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Looper f14189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private y1 f14190f;

    protected abstract void A(q2.i0 i0Var);

    protected final void B(y1 y1Var) {
        this.f14190f = y1Var;
        Iterator it = this.f14185a.iterator();
        while (it.hasNext()) {
            ((v.b) it.next()).a(this, y1Var);
        }
    }

    protected abstract void C();

    @Override // w1.v
    public final void b(v.b bVar) {
        com.google.android.exoplayer2.util.a.e(this.f14189e);
        boolean zIsEmpty = this.f14186b.isEmpty();
        this.f14186b.add(bVar);
        if (zIsEmpty) {
            y();
        }
    }

    @Override // w1.v
    public final void c(v.b bVar) {
        this.f14185a.remove(bVar);
        if (!this.f14185a.isEmpty()) {
            j(bVar);
            return;
        }
        this.f14189e = null;
        this.f14190f = null;
        this.f14186b.clear();
        C();
    }

    @Override // w1.v
    public final void d(Handler handler, com.google.android.exoplayer2.drm.t tVar) {
        com.google.android.exoplayer2.util.a.e(handler);
        com.google.android.exoplayer2.util.a.e(tVar);
        this.f14188d.g(handler, tVar);
    }

    @Override // w1.v
    public /* synthetic */ boolean f() {
        return u.b(this);
    }

    @Override // w1.v
    public /* synthetic */ y1 g() {
        return u.a(this);
    }

    @Override // w1.v
    public final void j(v.b bVar) {
        boolean z5 = !this.f14186b.isEmpty();
        this.f14186b.remove(bVar);
        if (z5 && this.f14186b.isEmpty()) {
            x();
        }
    }

    @Override // w1.v
    public final void l(v.b bVar, q2.i0 i0Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f14189e;
        com.google.android.exoplayer2.util.a.a(looper == null || looper == looperMyLooper);
        y1 y1Var = this.f14190f;
        this.f14185a.add(bVar);
        if (this.f14189e == null) {
            this.f14189e = looperMyLooper;
            this.f14186b.add(bVar);
            A(i0Var);
        } else if (y1Var != null) {
            b(bVar);
            bVar.a(this, y1Var);
        }
    }

    @Override // w1.v
    public final void n(Handler handler, e0 e0Var) {
        com.google.android.exoplayer2.util.a.e(handler);
        com.google.android.exoplayer2.util.a.e(e0Var);
        this.f14187c.g(handler, e0Var);
    }

    @Override // w1.v
    public final void r(e0 e0Var) {
        this.f14187c.C(e0Var);
    }

    protected final t.a s(int i6, v.a aVar) {
        return this.f14188d.t(i6, aVar);
    }

    protected final t.a t(v.a aVar) {
        return this.f14188d.t(0, aVar);
    }

    protected final e0.a u(int i6, v.a aVar, long j6) {
        return this.f14187c.F(i6, aVar, j6);
    }

    protected final e0.a v(v.a aVar) {
        return this.f14187c.F(0, aVar, 0L);
    }

    protected final e0.a w(v.a aVar, long j6) {
        com.google.android.exoplayer2.util.a.e(aVar);
        return this.f14187c.F(0, aVar, j6);
    }

    protected void x() {
    }

    protected void y() {
    }

    protected final boolean z() {
        return !this.f14186b.isEmpty();
    }
}
