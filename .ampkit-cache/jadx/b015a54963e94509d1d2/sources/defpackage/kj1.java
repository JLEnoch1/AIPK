package defpackage;

import android.graphics.Rect;
import com.facebook.drawee.backends.pipeline.a;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class kj1 extends fl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f23382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bc2 f23383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final mj1 f23384c = new mj1();

    @Nullable
    private dj1 d;

    @Nullable
    private cj1 e;

    @Nullable
    private lj1 f;

    @Nullable
    private gj1 g;

    @Nullable
    private e21 h;

    @Nullable
    private List<ij1> i;
    private boolean j;

    public kj1(bc2 bc2Var, a aVar) {
        this.f23383b = bc2Var;
        this.f23382a = aVar;
    }

    private void s() {
        if (this.g == null) {
            this.g = new gj1(this.f23383b, this.f23384c, this);
        }
        if (this.f == null) {
            this.f = new lj1(this.f23383b, this.f23384c);
        }
        if (this.e == null) {
            this.e = new jj1(this.f23384c, this);
        }
        dj1 dj1Var = this.d;
        if (dj1Var == null) {
            this.d = new dj1(this.f23382a.o(), this.e);
        } else {
            dj1Var.l(this.f23382a.o());
        }
        if (this.h == null) {
            this.h = new e21(this.f, this.d);
        }
    }

    public void l(@Nullable ij1 ij1Var) {
        if (ij1Var == null) {
            return;
        }
        if (this.i == null) {
            this.i = new LinkedList();
        }
        this.i.add(ij1Var);
    }

    public void m() {
        xl0 xl0VarC = this.f23382a.c();
        if (xl0VarC == null || xl0VarC.d() == null) {
            return;
        }
        Rect bounds = xl0VarC.d().getBounds();
        this.f23384c.r(bounds.width());
        this.f23384c.q(bounds.height());
    }

    public void n() {
        List<ij1> list = this.i;
        if (list != null) {
            list.clear();
        }
    }

    public void o(mj1 mj1Var, int i) {
        List<ij1> list;
        if (!this.j || (list = this.i) == null || list.isEmpty()) {
            return;
        }
        hj1 hj1VarW = mj1Var.w();
        Iterator<ij1> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().a(hj1VarW, i);
        }
    }

    public void p(mj1 mj1Var, int i) {
        List<ij1> list;
        mj1Var.k(i);
        if (!this.j || (list = this.i) == null || list.isEmpty()) {
            return;
        }
        if (i == 3) {
            m();
        }
        hj1 hj1VarW = mj1Var.w();
        Iterator<ij1> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().b(hj1VarW, i);
        }
    }

    public void q() {
        n();
        r(false);
        this.f23384c.b();
    }

    public void r(boolean z) {
        this.j = z;
        if (!z) {
            cj1 cj1Var = this.e;
            if (cj1Var != null) {
                this.f23382a.d0(cj1Var);
            }
            gj1 gj1Var = this.g;
            if (gj1Var != null) {
                this.f23382a.F(gj1Var);
            }
            e21 e21Var = this.h;
            if (e21Var != null) {
                this.f23382a.e0(e21Var);
                return;
            }
            return;
        }
        s();
        cj1 cj1Var2 = this.e;
        if (cj1Var2 != null) {
            this.f23382a.O(cj1Var2);
        }
        gj1 gj1Var2 = this.g;
        if (gj1Var2 != null) {
            this.f23382a.g(gj1Var2);
        }
        e21 e21Var2 = this.h;
        if (e21Var2 != null) {
            this.f23382a.P(e21Var2);
        }
    }
}
