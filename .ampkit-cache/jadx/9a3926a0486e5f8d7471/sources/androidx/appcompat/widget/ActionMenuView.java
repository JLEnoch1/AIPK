package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.j1;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends j1 implements e.b, androidx.appcompat.view.menu.k {
    private int A;
    e B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f697q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Context f698r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f699s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f700t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private androidx.appcompat.widget.c f701u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private j.a f702v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    e.a f703w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f704x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f705y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f706z;

    public interface a {
        boolean a();

        boolean b();
    }

    private static class b implements j.a {
        b() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z5) {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            return false;
        }
    }

    public static class c extends j1.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f707c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f708d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f709e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f710f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f711g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f712h;

        public c(int i6, int i7) {
            super(i6, i7);
            this.f707c = false;
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(c cVar) {
            super(cVar);
            this.f707c = cVar.f707c;
        }
    }

    private class d implements e.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.e.a
        public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
            e eVar2 = ActionMenuView.this.B;
            return eVar2 != null && eVar2.onMenuItemClick(menuItem);
        }

        @Override // androidx.appcompat.view.menu.e.a
        public void b(androidx.appcompat.view.menu.e eVar) {
            e.a aVar = ActionMenuView.this.f703w;
            if (aVar != null) {
                aVar.b(eVar);
            }
        }
    }

    public interface e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static int L(View view, int i6, int i7, int i8, int i9) {
        int i10;
        c cVar = (c) view.getLayoutParams();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i8) - i9, View.MeasureSpec.getMode(i8));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z5 = actionMenuItemView != null && actionMenuItemView.f();
        if (i7 > 0) {
            i10 = 2;
            if (!z5 || i7 >= 2) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i7 * i6, Integer.MIN_VALUE), iMakeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                int i11 = measuredWidth / i6;
                if (measuredWidth % i6 != 0) {
                    i11++;
                }
                if (!z5 || i11 >= 2) {
                    i10 = i11;
                }
            } else {
                i10 = 0;
            }
        }
        cVar.f710f = !cVar.f707c && z5;
        cVar.f708d = i10;
        view.measure(View.MeasureSpec.makeMeasureSpec(i6 * i10, 1073741824), iMakeMeasureSpec);
        return i10;
    }

    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [boolean, int] */
    private void M(int i6, int i7) {
        int i8;
        int i9;
        boolean z5;
        int i10;
        boolean z6;
        boolean z7;
        int i11;
        ?? r14;
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i6);
        int size2 = View.MeasureSpec.getSize(i7);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, paddingTop, -2);
        int i12 = size - paddingLeft;
        int i13 = this.f706z;
        int i14 = i12 / i13;
        int i15 = i12 % i13;
        if (i14 == 0) {
            setMeasuredDimension(i12, 0);
            return;
        }
        int i16 = i13 + (i15 / i14);
        int childCount = getChildCount();
        int iMax = 0;
        int i17 = 0;
        boolean z8 = false;
        int i18 = 0;
        int iMax2 = 0;
        int i19 = 0;
        long j6 = 0;
        while (i17 < childCount) {
            View childAt = getChildAt(i17);
            int i20 = size2;
            if (childAt.getVisibility() != 8) {
                boolean z9 = childAt instanceof ActionMenuItemView;
                int i21 = i18 + 1;
                if (z9) {
                    int i22 = this.A;
                    i11 = i21;
                    r14 = 0;
                    childAt.setPadding(i22, 0, i22, 0);
                } else {
                    i11 = i21;
                    r14 = 0;
                }
                c cVar = (c) childAt.getLayoutParams();
                cVar.f712h = r14;
                cVar.f709e = r14;
                cVar.f708d = r14;
                cVar.f710f = r14;
                ((ViewGroup.MarginLayoutParams) cVar).leftMargin = r14;
                ((ViewGroup.MarginLayoutParams) cVar).rightMargin = r14;
                cVar.f711g = z9 && ((ActionMenuItemView) childAt).f();
                int iL = L(childAt, i16, cVar.f707c ? 1 : i14, childMeasureSpec, paddingTop);
                iMax2 = Math.max(iMax2, iL);
                if (cVar.f710f) {
                    i19++;
                }
                if (cVar.f707c) {
                    z8 = true;
                }
                i14 -= iL;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iL == 1) {
                    j6 |= (long) (1 << i17);
                    iMax = iMax;
                }
                i18 = i11;
            }
            i17++;
            size2 = i20;
        }
        int i23 = size2;
        boolean z10 = z8 && i18 == 2;
        boolean z11 = false;
        while (i19 > 0 && i14 > 0) {
            int i24 = 0;
            int i25 = 0;
            int i26 = Integer.MAX_VALUE;
            long j7 = 0;
            while (i25 < childCount) {
                boolean z12 = z11;
                c cVar2 = (c) getChildAt(i25).getLayoutParams();
                int i27 = iMax;
                if (cVar2.f710f) {
                    int i28 = cVar2.f708d;
                    if (i28 < i26) {
                        j7 = 1 << i25;
                        i26 = i28;
                        i24 = 1;
                    } else if (i28 == i26) {
                        i24++;
                        j7 |= 1 << i25;
                    }
                }
                i25++;
                iMax = i27;
                z11 = z12;
            }
            z5 = z11;
            i10 = iMax;
            j6 |= j7;
            if (i24 > i14) {
                i8 = mode;
                i9 = i12;
                break;
            }
            int i29 = i26 + 1;
            int i30 = 0;
            while (i30 < childCount) {
                View childAt2 = getChildAt(i30);
                c cVar3 = (c) childAt2.getLayoutParams();
                int i31 = i12;
                int i32 = mode;
                long j8 = 1 << i30;
                if ((j7 & j8) == 0) {
                    if (cVar3.f708d == i29) {
                        j6 |= j8;
                    }
                    z7 = z10;
                } else {
                    if (z10 && cVar3.f711g && i14 == 1) {
                        int i33 = this.A;
                        z7 = z10;
                        childAt2.setPadding(i33 + i16, 0, i33, 0);
                    } else {
                        z7 = z10;
                    }
                    cVar3.f708d++;
                    cVar3.f712h = true;
                    i14--;
                }
                i30++;
                mode = i32;
                i12 = i31;
                z10 = z7;
            }
            iMax = i10;
            z11 = true;
        }
        i8 = mode;
        i9 = i12;
        z5 = z11;
        i10 = iMax;
        boolean z13 = !z8 && i18 == 1;
        if (i14 <= 0 || j6 == 0 || (i14 >= i18 - 1 && !z13 && iMax2 <= 1)) {
            z6 = z5;
        } else {
            float fBitCount = Long.bitCount(j6);
            if (!z13) {
                if ((j6 & 1) != 0 && !((c) getChildAt(0).getLayoutParams()).f711g) {
                    fBitCount -= 0.5f;
                }
                int i34 = childCount - 1;
                if ((j6 & ((long) (1 << i34))) != 0 && !((c) getChildAt(i34).getLayoutParams()).f711g) {
                    fBitCount -= 0.5f;
                }
            }
            int i35 = fBitCount > 0.0f ? (int) ((i14 * i16) / fBitCount) : 0;
            z6 = z5;
            for (int i36 = 0; i36 < childCount; i36++) {
                if ((j6 & ((long) (1 << i36))) != 0) {
                    View childAt3 = getChildAt(i36);
                    c cVar4 = (c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        cVar4.f709e = i35;
                        cVar4.f712h = true;
                        if (i36 == 0 && !cVar4.f711g) {
                            ((ViewGroup.MarginLayoutParams) cVar4).leftMargin = (-i35) / 2;
                        }
                    } else if (cVar4.f707c) {
                        cVar4.f709e = i35;
                        cVar4.f712h = true;
                        ((ViewGroup.MarginLayoutParams) cVar4).rightMargin = (-i35) / 2;
                    } else {
                        if (i36 != 0) {
                            ((ViewGroup.MarginLayoutParams) cVar4).leftMargin = i35 / 2;
                        }
                        if (i36 != childCount - 1) {
                            ((ViewGroup.MarginLayoutParams) cVar4).rightMargin = i35 / 2;
                        }
                    }
                    z6 = true;
                }
            }
        }
        if (z6) {
            for (int i37 = 0; i37 < childCount; i37++) {
                View childAt4 = getChildAt(i37);
                c cVar5 = (c) childAt4.getLayoutParams();
                if (cVar5.f712h) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((cVar5.f708d * i16) + cVar5.f709e, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i9, i8 != 1073741824 ? i10 : i23);
    }

    public void B() {
        androidx.appcompat.widget.c cVar = this.f701u;
        if (cVar != null) {
            cVar.y();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.j1
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public c generateDefaultLayoutParams() {
        c cVar = new c(-2, -2);
        cVar.f985b = 16;
        return cVar;
    }

    @Override // androidx.appcompat.widget.j1
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public c generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.j1
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public c generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        c cVar = layoutParams instanceof c ? new c((c) layoutParams) : new c(layoutParams);
        if (cVar.f985b <= 0) {
            cVar.f985b = 16;
        }
        return cVar;
    }

    public c F() {
        c cVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        cVarGenerateDefaultLayoutParams.f707c = true;
        return cVarGenerateDefaultLayoutParams;
    }

    protected boolean G(int i6) {
        boolean zA = false;
        if (i6 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i6 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i6);
        if (i6 < getChildCount() && (childAt instanceof a)) {
            zA = false | ((a) childAt).a();
        }
        return (i6 <= 0 || !(childAt2 instanceof a)) ? zA : zA | ((a) childAt2).b();
    }

    public boolean H() {
        androidx.appcompat.widget.c cVar = this.f701u;
        return cVar != null && cVar.B();
    }

    public boolean I() {
        androidx.appcompat.widget.c cVar = this.f701u;
        return cVar != null && cVar.D();
    }

    public boolean J() {
        androidx.appcompat.widget.c cVar = this.f701u;
        return cVar != null && cVar.E();
    }

    public boolean K() {
        return this.f700t;
    }

    public androidx.appcompat.view.menu.e N() {
        return this.f697q;
    }

    public void O(j.a aVar, e.a aVar2) {
        this.f702v = aVar;
        this.f703w = aVar2;
    }

    public boolean P() {
        androidx.appcompat.widget.c cVar = this.f701u;
        return cVar != null && cVar.K();
    }

    @Override // androidx.appcompat.view.menu.e.b
    public boolean a(androidx.appcompat.view.menu.g gVar) {
        return this.f697q.L(gVar, 0);
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(androidx.appcompat.view.menu.e eVar) {
        this.f697q = eVar;
    }

    @Override // androidx.appcompat.widget.j1, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.f697q == null) {
            Context context = getContext();
            androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
            this.f697q = eVar;
            eVar.R(new d());
            androidx.appcompat.widget.c cVar = new androidx.appcompat.widget.c(context);
            this.f701u = cVar;
            cVar.J(true);
            androidx.appcompat.widget.c cVar2 = this.f701u;
            j.a bVar = this.f702v;
            if (bVar == null) {
                bVar = new b();
            }
            cVar2.k(bVar);
            this.f697q.c(this.f701u, this.f698r);
            this.f701u.H(this);
        }
        return this.f697q;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.f701u.A();
    }

    public int getPopupTheme() {
        return this.f699s;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.widget.c cVar = this.f701u;
        if (cVar != null) {
            cVar.f(false);
            if (this.f701u.E()) {
                this.f701u.B();
                this.f701u.K();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        B();
    }

    @Override // androidx.appcompat.widget.j1, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int width;
        int paddingLeft;
        if (!this.f704x) {
            super.onLayout(z5, i6, i7, i8, i9);
            return;
        }
        int childCount = getChildCount();
        int i10 = (i9 - i7) / 2;
        int dividerWidth = getDividerWidth();
        int i11 = i8 - i6;
        int paddingRight = (i11 - getPaddingRight()) - getPaddingLeft();
        boolean zB = j2.b(this);
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f707c) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (G(i14)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zB) {
                        paddingLeft = getPaddingLeft() + ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) cVar).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i15 = i10 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i15, width, measuredHeight + i15);
                    paddingRight -= measuredWidth;
                    i12 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) cVar).leftMargin) + ((ViewGroup.MarginLayoutParams) cVar).rightMargin;
                    G(i14);
                    i13++;
                }
            }
        }
        if (childCount == 1 && i12 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i16 = (i11 / 2) - (measuredWidth2 / 2);
            int i17 = i10 - (measuredHeight2 / 2);
            childAt2.layout(i16, i17, measuredWidth2 + i16, measuredHeight2 + i17);
            return;
        }
        int i18 = i13 - (i12 ^ 1);
        int iMax = Math.max(0, i18 > 0 ? paddingRight / i18 : 0);
        if (zB) {
            int width2 = getWidth() - getPaddingRight();
            for (int i19 = 0; i19 < childCount; i19++) {
                View childAt3 = getChildAt(i19);
                c cVar2 = (c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !cVar2.f707c) {
                    int i20 = width2 - ((ViewGroup.MarginLayoutParams) cVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i21 = i10 - (measuredHeight3 / 2);
                    childAt3.layout(i20 - measuredWidth3, i21, i20, measuredHeight3 + i21);
                    width2 = i20 - ((measuredWidth3 + ((ViewGroup.MarginLayoutParams) cVar2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i22 = 0; i22 < childCount; i22++) {
            View childAt4 = getChildAt(i22);
            c cVar3 = (c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !cVar3.f707c) {
                int i23 = paddingLeft2 + ((ViewGroup.MarginLayoutParams) cVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i24 = i10 - (measuredHeight4 / 2);
                childAt4.layout(i23, i24, i23 + measuredWidth4, measuredHeight4 + i24);
                paddingLeft2 = i23 + measuredWidth4 + ((ViewGroup.MarginLayoutParams) cVar3).rightMargin + iMax;
            }
        }
    }

    @Override // androidx.appcompat.widget.j1, android.view.View
    protected void onMeasure(int i6, int i7) {
        androidx.appcompat.view.menu.e eVar;
        boolean z5 = this.f704x;
        boolean z6 = View.MeasureSpec.getMode(i6) == 1073741824;
        this.f704x = z6;
        if (z5 != z6) {
            this.f705y = 0;
        }
        int size = View.MeasureSpec.getSize(i6);
        if (this.f704x && (eVar = this.f697q) != null && size != this.f705y) {
            this.f705y = size;
            eVar.K(true);
        }
        int childCount = getChildCount();
        if (this.f704x && childCount > 0) {
            M(i6, i7);
            return;
        }
        for (int i8 = 0; i8 < childCount; i8++) {
            c cVar = (c) getChildAt(i8).getLayoutParams();
            ((ViewGroup.MarginLayoutParams) cVar).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) cVar).leftMargin = 0;
        }
        super.onMeasure(i6, i7);
    }

    public void setExpandedActionViewsExclusive(boolean z5) {
        this.f701u.G(z5);
    }

    public void setOnMenuItemClickListener(e eVar) {
        this.B = eVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.f701u.I(drawable);
    }

    public void setOverflowReserved(boolean z5) {
        this.f700t = z5;
    }

    public void setPopupTheme(int i6) {
        if (this.f699s != i6) {
            this.f699s = i6;
            if (i6 == 0) {
                this.f698r = getContext();
            } else {
                this.f698r = new ContextThemeWrapper(getContext(), i6);
            }
        }
    }

    public void setPresenter(androidx.appcompat.widget.c cVar) {
        this.f701u = cVar;
        cVar.H(this);
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f6 = context.getResources().getDisplayMetrics().density;
        this.f706z = (int) (56.0f * f6);
        this.A = (int) (f6 * 4.0f);
        this.f698r = context;
        this.f699s = 0;
    }
}
