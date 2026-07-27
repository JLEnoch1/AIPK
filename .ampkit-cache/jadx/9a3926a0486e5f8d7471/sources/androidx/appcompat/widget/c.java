package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.ActionMenuView;
import e0.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class c extends androidx.appcompat.view.menu.a implements b.a {
    a A;
    RunnableC0012c B;
    private b C;
    final f D;
    int E;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    d f833l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Drawable f834m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f835n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f836o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f837p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f838q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f839r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f840s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f841t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f842u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f843v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f844w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f845x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final SparseBooleanArray f846y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    e f847z;

    private class a extends androidx.appcompat.view.menu.i {
        public a(Context context, androidx.appcompat.view.menu.m mVar, View view) {
            super(context, mVar, view, false, b.a.f2715i);
            if (!((androidx.appcompat.view.menu.g) mVar.getItem()).l()) {
                View view2 = c.this.f833l;
                f(view2 == null ? (View) ((androidx.appcompat.view.menu.a) c.this).f499j : view2);
            }
            j(c.this.D);
        }

        @Override // androidx.appcompat.view.menu.i
        protected void e() {
            c cVar = c.this;
            cVar.A = null;
            cVar.E = 0;
            super.e();
        }
    }

    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public i.e a() {
            a aVar = c.this.A;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$c, reason: collision with other inner class name */
    private class RunnableC0012c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f850a;

        public RunnableC0012c(e eVar) {
            this.f850a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((androidx.appcompat.view.menu.a) c.this).f493d != null) {
                ((androidx.appcompat.view.menu.a) c.this).f493d.d();
            }
            View view = (View) ((androidx.appcompat.view.menu.a) c.this).f499j;
            if (view != null && view.getWindowToken() != null && this.f850a.m()) {
                c.this.f847z = this.f850a;
            }
            c.this.B = null;
        }
    }

    private class d extends o implements ActionMenuView.a {

        class a extends i1 {

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ c f853k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, c cVar) {
                super(view);
                this.f853k = cVar;
            }

            @Override // androidx.appcompat.widget.i1
            public i.e b() {
                e eVar = c.this.f847z;
                if (eVar == null) {
                    return null;
                }
                return eVar.c();
            }

            @Override // androidx.appcompat.widget.i1
            public boolean c() {
                c.this.K();
                return true;
            }

            @Override // androidx.appcompat.widget.i1
            public boolean d() {
                c cVar = c.this;
                if (cVar.B != null) {
                    return false;
                }
                cVar.B();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, b.a.f2714h);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            f2.a(this, getContentDescription());
            setOnTouchListener(new a(this, c.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            c.this.K();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i6, int i7, int i8, int i9) {
            boolean frame = super.setFrame(i6, i7, i8, i9);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                x.b.l(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    private class e extends androidx.appcompat.view.menu.i {
        public e(Context context, androidx.appcompat.view.menu.e eVar, View view, boolean z5) {
            super(context, eVar, view, z5, b.a.f2715i);
            h(8388613);
            j(c.this.D);
        }

        @Override // androidx.appcompat.view.menu.i
        protected void e() {
            if (((androidx.appcompat.view.menu.a) c.this).f493d != null) {
                ((androidx.appcompat.view.menu.a) c.this).f493d.close();
            }
            c.this.f847z = null;
            super.e();
        }
    }

    private class f implements j.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z5) {
            if (eVar instanceof androidx.appcompat.view.menu.m) {
                eVar.D().e(false);
            }
            j.a aVarM = c.this.m();
            if (aVarM != null) {
                aVarM.b(eVar, z5);
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            if (eVar == ((androidx.appcompat.view.menu.a) c.this).f493d) {
                return false;
            }
            c.this.E = ((androidx.appcompat.view.menu.m) eVar).getItem().getItemId();
            j.a aVarM = c.this.m();
            if (aVarM != null) {
                return aVarM.c(eVar);
            }
            return false;
        }
    }

    public c(Context context) {
        super(context, b.g.f2806c, b.g.f2805b);
        this.f846y = new SparseBooleanArray();
        this.D = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View z(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f499j;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = viewGroup.getChildAt(i6);
            if ((childAt instanceof k.a) && ((k.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public Drawable A() {
        d dVar = this.f833l;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f835n) {
            return this.f834m;
        }
        return null;
    }

    public boolean B() {
        Object obj;
        RunnableC0012c runnableC0012c = this.B;
        if (runnableC0012c != null && (obj = this.f499j) != null) {
            ((View) obj).removeCallbacks(runnableC0012c);
            this.B = null;
            return true;
        }
        e eVar = this.f847z;
        if (eVar == null) {
            return false;
        }
        eVar.b();
        return true;
    }

    public boolean C() {
        a aVar = this.A;
        if (aVar == null) {
            return false;
        }
        aVar.b();
        return true;
    }

    public boolean D() {
        return this.B != null || E();
    }

    public boolean E() {
        e eVar = this.f847z;
        return eVar != null && eVar.d();
    }

    public void F(Configuration configuration) {
        if (!this.f841t) {
            this.f840s = h.a.b(this.f492c).d();
        }
        androidx.appcompat.view.menu.e eVar = this.f493d;
        if (eVar != null) {
            eVar.K(true);
        }
    }

    public void G(boolean z5) {
        this.f844w = z5;
    }

    public void H(ActionMenuView actionMenuView) {
        this.f499j = actionMenuView;
        actionMenuView.b(this.f493d);
    }

    public void I(Drawable drawable) {
        d dVar = this.f833l;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.f835n = true;
            this.f834m = drawable;
        }
    }

    public void J(boolean z5) {
        this.f836o = z5;
        this.f837p = true;
    }

    public boolean K() {
        androidx.appcompat.view.menu.e eVar;
        if (!this.f836o || E() || (eVar = this.f493d) == null || this.f499j == null || this.B != null || eVar.z().isEmpty()) {
            return false;
        }
        RunnableC0012c runnableC0012c = new RunnableC0012c(new e(this.f492c, this.f493d, this.f833l, true));
        this.B = runnableC0012c;
        ((View) this.f499j).post(runnableC0012c);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void b(androidx.appcompat.view.menu.e eVar, boolean z5) {
        y();
        super.b(eVar, z5);
    }

    @Override // androidx.appcompat.view.menu.a
    public void c(androidx.appcompat.view.menu.g gVar, k.a aVar) {
        aVar.e(gVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f499j);
        if (this.C == null) {
            this.C = new b();
        }
        actionMenuItemView.setPopupCallback(this.C);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void d(Context context, androidx.appcompat.view.menu.e eVar) {
        super.d(context, eVar);
        Resources resources = context.getResources();
        h.a aVarB = h.a.b(context);
        if (!this.f837p) {
            this.f836o = aVarB.f();
        }
        if (!this.f843v) {
            this.f838q = aVarB.c();
        }
        if (!this.f841t) {
            this.f840s = aVarB.d();
        }
        int measuredWidth = this.f838q;
        if (this.f836o) {
            if (this.f833l == null) {
                d dVar = new d(this.f491b);
                this.f833l = dVar;
                if (this.f835n) {
                    dVar.setImageDrawable(this.f834m);
                    this.f834m = null;
                    this.f835n = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f833l.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f833l.getMeasuredWidth();
        } else {
            this.f833l = null;
        }
        this.f839r = measuredWidth;
        this.f845x = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public boolean e(androidx.appcompat.view.menu.m mVar) {
        boolean z5 = false;
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.m mVar2 = mVar;
        while (mVar2.e0() != this.f493d) {
            mVar2 = (androidx.appcompat.view.menu.m) mVar2.e0();
        }
        View viewZ = z(mVar2.getItem());
        if (viewZ == null) {
            return false;
        }
        this.E = mVar.getItem().getItemId();
        int size = mVar.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                break;
            }
            MenuItem item = mVar.getItem(i6);
            if (item.isVisible() && item.getIcon() != null) {
                z5 = true;
                break;
            }
            i6++;
        }
        a aVar = new a(this.f492c, mVar, viewZ);
        this.A = aVar;
        aVar.g(z5);
        this.A.k();
        super.e(mVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void f(boolean z5) {
        super.f(z5);
        ((View) this.f499j).requestLayout();
        androidx.appcompat.view.menu.e eVar = this.f493d;
        boolean z6 = false;
        if (eVar != null) {
            ArrayList arrayListS = eVar.s();
            int size = arrayListS.size();
            for (int i6 = 0; i6 < size; i6++) {
                e0.b bVarB = ((androidx.appcompat.view.menu.g) arrayListS.get(i6)).b();
                if (bVarB != null) {
                    bVarB.h(this);
                }
            }
        }
        androidx.appcompat.view.menu.e eVar2 = this.f493d;
        ArrayList arrayListZ = eVar2 != null ? eVar2.z() : null;
        if (this.f836o && arrayListZ != null) {
            int size2 = arrayListZ.size();
            if (size2 == 1) {
                z6 = !((androidx.appcompat.view.menu.g) arrayListZ.get(0)).isActionViewExpanded();
            } else if (size2 > 0) {
                z6 = true;
            }
        }
        d dVar = this.f833l;
        if (z6) {
            if (dVar == null) {
                this.f833l = new d(this.f491b);
            }
            ViewGroup viewGroup = (ViewGroup) this.f833l.getParent();
            if (viewGroup != this.f499j) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f833l);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f499j;
                actionMenuView.addView(this.f833l, actionMenuView.F());
            }
        } else if (dVar != null) {
            Object parent = dVar.getParent();
            Object obj = this.f499j;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.f833l);
            }
        }
        ((ActionMenuView) this.f499j).setOverflowReserved(this.f836o);
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean h() {
        ArrayList arrayListE;
        int size;
        int i6;
        int iL;
        int i7;
        c cVar = this;
        androidx.appcompat.view.menu.e eVar = cVar.f493d;
        View view = null;
        int i8 = 0;
        if (eVar != null) {
            arrayListE = eVar.E();
            size = arrayListE.size();
        } else {
            arrayListE = null;
            size = 0;
        }
        int i9 = cVar.f840s;
        int i10 = cVar.f839r;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) cVar.f499j;
        boolean z5 = false;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) arrayListE.get(i13);
            if (gVar.o()) {
                i11++;
            } else if (gVar.n()) {
                i12++;
            } else {
                z5 = true;
            }
            if (cVar.f844w && gVar.isActionViewExpanded()) {
                i9 = 0;
            }
        }
        if (cVar.f836o && (z5 || i12 + i11 > i9)) {
            i9--;
        }
        int i14 = i9 - i11;
        SparseBooleanArray sparseBooleanArray = cVar.f846y;
        sparseBooleanArray.clear();
        if (cVar.f842u) {
            int i15 = cVar.f845x;
            iL = i10 / i15;
            i6 = i15 + ((i10 % i15) / iL);
        } else {
            i6 = 0;
            iL = 0;
        }
        int i16 = 0;
        int i17 = 0;
        while (i16 < size) {
            androidx.appcompat.view.menu.g gVar2 = (androidx.appcompat.view.menu.g) arrayListE.get(i16);
            if (gVar2.o()) {
                View viewN = cVar.n(gVar2, view, viewGroup);
                if (cVar.f842u) {
                    iL -= ActionMenuView.L(viewN, i6, iL, iMakeMeasureSpec, i8);
                } else {
                    viewN.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewN.getMeasuredWidth();
                i10 -= measuredWidth;
                if (i17 == 0) {
                    i17 = measuredWidth;
                }
                int groupId = gVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                gVar2.u(true);
                i7 = size;
            } else if (gVar2.n()) {
                int groupId2 = gVar2.getGroupId();
                boolean z6 = sparseBooleanArray.get(groupId2);
                boolean z7 = (i14 > 0 || z6) && i10 > 0 && (!cVar.f842u || iL > 0);
                boolean z8 = z7;
                i7 = size;
                if (z7) {
                    View viewN2 = cVar.n(gVar2, null, viewGroup);
                    if (cVar.f842u) {
                        int iL2 = ActionMenuView.L(viewN2, i6, iL, iMakeMeasureSpec, 0);
                        iL -= iL2;
                        if (iL2 == 0) {
                            z8 = false;
                        }
                    } else {
                        viewN2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z9 = z8;
                    int measuredWidth2 = viewN2.getMeasuredWidth();
                    i10 -= measuredWidth2;
                    if (i17 == 0) {
                        i17 = measuredWidth2;
                    }
                    z7 = z9 & (!cVar.f842u ? i10 + i17 <= 0 : i10 < 0);
                }
                if (z7 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z6) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i18 = 0; i18 < i16; i18++) {
                        androidx.appcompat.view.menu.g gVar3 = (androidx.appcompat.view.menu.g) arrayListE.get(i18);
                        if (gVar3.getGroupId() == groupId2) {
                            if (gVar3.l()) {
                                i14++;
                            }
                            gVar3.u(false);
                        }
                    }
                }
                if (z7) {
                    i14--;
                }
                gVar2.u(z7);
            } else {
                i7 = size;
                gVar2.u(false);
                i16++;
                view = null;
                cVar = this;
                size = i7;
                i8 = 0;
            }
            i16++;
            view = null;
            cVar = this;
            size = i7;
            i8 = 0;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean l(ViewGroup viewGroup, int i6) {
        if (viewGroup.getChildAt(i6) == this.f833l) {
            return false;
        }
        return super.l(viewGroup, i6);
    }

    @Override // androidx.appcompat.view.menu.a
    public View n(androidx.appcompat.view.menu.g gVar, View view, ViewGroup viewGroup) {
        View actionView = gVar.getActionView();
        if (actionView == null || gVar.j()) {
            actionView = super.n(gVar, view, viewGroup);
        }
        actionView.setVisibility(gVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.a
    public androidx.appcompat.view.menu.k o(ViewGroup viewGroup) {
        androidx.appcompat.view.menu.k kVar = this.f499j;
        androidx.appcompat.view.menu.k kVarO = super.o(viewGroup);
        if (kVar != kVarO) {
            ((ActionMenuView) kVarO).setPresenter(this);
        }
        return kVarO;
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean q(int i6, androidx.appcompat.view.menu.g gVar) {
        return gVar.l();
    }

    public boolean y() {
        return B() | C();
    }
}
