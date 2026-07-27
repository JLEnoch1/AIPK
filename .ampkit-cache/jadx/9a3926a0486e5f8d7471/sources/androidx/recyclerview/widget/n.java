package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public abstract class n extends RecyclerView.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    RecyclerView f2514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Scroller f2515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RecyclerView.s f2516c = new a();

    class a extends RecyclerView.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f2517a = false;

        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void a(RecyclerView recyclerView, int i6) {
            super.a(recyclerView, i6);
            if (i6 == 0 && this.f2517a) {
                this.f2517a = false;
                n.this.k();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public void b(RecyclerView recyclerView, int i6, int i7) {
            if (i6 == 0 && i7 == 0) {
                return;
            }
            this.f2517a = true;
        }
    }

    private void f() {
        this.f2514a.X0(this.f2516c);
        this.f2514a.setOnFlingListener(null);
    }

    private void i() {
        if (this.f2514a.getOnFlingListener() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.f2514a.k(this.f2516c);
        this.f2514a.setOnFlingListener(this);
    }

    private boolean j(RecyclerView.o oVar, int i6, int i7) {
        RecyclerView.y yVarD;
        int iH;
        if (!(oVar instanceof RecyclerView.y.b) || (yVarD = d(oVar)) == null || (iH = h(oVar, i6, i7)) == -1) {
            return false;
        }
        yVarD.p(iH);
        oVar.J1(yVarD);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.q
    public boolean a(int i6, int i7) {
        RecyclerView.o layoutManager = this.f2514a.getLayoutManager();
        if (layoutManager == null || this.f2514a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f2514a.getMinFlingVelocity();
        return (Math.abs(i7) > minFlingVelocity || Math.abs(i6) > minFlingVelocity) && j(layoutManager, i6, i7);
    }

    public void b(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f2514a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            f();
        }
        this.f2514a = recyclerView;
        if (recyclerView != null) {
            i();
            this.f2515b = new Scroller(this.f2514a.getContext(), new DecelerateInterpolator());
            k();
        }
    }

    public abstract int[] c(RecyclerView.o oVar, View view);

    protected RecyclerView.y d(RecyclerView.o oVar) {
        return e(oVar);
    }

    protected abstract g e(RecyclerView.o oVar);

    public abstract View g(RecyclerView.o oVar);

    public abstract int h(RecyclerView.o oVar, int i6, int i7);

    void k() {
        RecyclerView.o layoutManager;
        View viewG;
        RecyclerView recyclerView = this.f2514a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewG = g(layoutManager)) == null) {
            return;
        }
        int[] iArrC = c(layoutManager, viewG);
        int i6 = iArrC[0];
        if (i6 == 0 && iArrC[1] == 0) {
            return;
        }
        this.f2514a.k1(i6, iArrC[1]);
    }
}
