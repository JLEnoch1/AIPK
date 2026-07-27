package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.a;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionMenuView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    private ColorStateList A;
    private ColorStateList B;
    private boolean C;
    private boolean D;
    private final ArrayList E;
    private final ArrayList F;
    private final int[] G;
    private final ActionMenuView.e H;
    private d2 I;
    private androidx.appcompat.widget.c J;
    private d K;
    private j.a L;
    private e.a M;
    private boolean N;
    private final Runnable O;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ActionMenuView f778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageButton f781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private CharSequence f784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ImageButton f785i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    View f786j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Context f787k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f788l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f789m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f790n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f791o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f792p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f793q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f794r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f795s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f796t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private v1 f797u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f798v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f799w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f800x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CharSequence f801y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private CharSequence f802z;

    class a implements ActionMenuView.e {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.e
        public boolean onMenuItemClick(MenuItem menuItem) {
            Toolbar.this.getClass();
            return false;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.N();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.e();
        }
    }

    private class d implements androidx.appcompat.view.menu.j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.appcompat.view.menu.e f806b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        androidx.appcompat.view.menu.g f807c;

        d() {
        }

        @Override // androidx.appcompat.view.menu.j
        public void b(androidx.appcompat.view.menu.e eVar, boolean z5) {
        }

        @Override // androidx.appcompat.view.menu.j
        public void d(Context context, androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.g gVar;
            androidx.appcompat.view.menu.e eVar2 = this.f806b;
            if (eVar2 != null && (gVar = this.f807c) != null) {
                eVar2.f(gVar);
            }
            this.f806b = eVar;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean e(androidx.appcompat.view.menu.m mVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public void f(boolean z5) {
            if (this.f807c != null) {
                androidx.appcompat.view.menu.e eVar = this.f806b;
                boolean z6 = false;
                if (eVar != null) {
                    int size = eVar.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= size) {
                            break;
                        }
                        if (this.f806b.getItem(i6) == this.f807c) {
                            z6 = true;
                            break;
                        }
                        i6++;
                    }
                }
                if (z6) {
                    return;
                }
                i(this.f806b, this.f807c);
            }
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean h() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean i(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            KeyEvent.Callback callback = Toolbar.this.f786j;
            if (callback instanceof h.c) {
                ((h.c) callback).f();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f786j);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f785i);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f786j = null;
            toolbar3.a();
            this.f807c = null;
            Toolbar.this.requestLayout();
            gVar.r(false);
            return true;
        }

        @Override // androidx.appcompat.view.menu.j
        public boolean j(androidx.appcompat.view.menu.e eVar, androidx.appcompat.view.menu.g gVar) {
            Toolbar.this.g();
            ViewParent parent = Toolbar.this.f785i.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f785i);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f785i);
            }
            Toolbar.this.f786j = gVar.getActionView();
            this.f807c = gVar;
            ViewParent parent2 = Toolbar.this.f786j.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f786j);
                }
                e eVarGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                eVarGenerateDefaultLayoutParams.f320a = (toolbar4.f791o & 112) | 8388611;
                eVarGenerateDefaultLayoutParams.f809b = 2;
                toolbar4.f786j.setLayoutParams(eVarGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f786j);
            }
            Toolbar.this.G();
            Toolbar.this.requestLayout();
            gVar.r(true);
            KeyEvent.Callback callback = Toolbar.this.f786j;
            if (callback instanceof h.c) {
                ((h.c) callback).c();
            }
            return true;
        }
    }

    public static class e extends a.C0008a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f809b;

        public e(int i6, int i7) {
            super(i6, i7);
            this.f809b = 0;
            this.f320a = 8388627;
        }

        void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f809b = 0;
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f809b = 0;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f809b = 0;
            a(marginLayoutParams);
        }

        public e(a.C0008a c0008a) {
            super(c0008a);
            this.f809b = 0;
        }

        public e(e eVar) {
            super((a.C0008a) eVar);
            this.f809b = 0;
            this.f809b = eVar.f809b;
        }
    }

    public interface f {
    }

    public static class g extends h0.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f810c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f811d;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public g[] newArray(int i6) {
                return new g[i6];
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f810c = parcel.readInt();
            this.f811d = parcel.readInt() != 0;
        }

        @Override // h0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f810c);
            parcel.writeInt(this.f811d ? 1 : 0);
        }

        public g(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.a.J);
    }

    private int B(View view, int i6, int[] iArr, int i7) {
        e eVar = (e) view.getLayoutParams();
        int i8 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin - iArr[0];
        int iMax = i6 + Math.max(0, i8);
        iArr[0] = Math.max(0, -i8);
        int iQ = q(view, i7);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iQ, iMax + measuredWidth, view.getMeasuredHeight() + iQ);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
    }

    private int C(View view, int i6, int[] iArr, int i7) {
        e eVar = (e) view.getLayoutParams();
        int i8 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin - iArr[1];
        int iMax = i6 - Math.max(0, i8);
        iArr[1] = Math.max(0, -i8);
        int iQ = q(view, i7);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iQ, iMax, view.getMeasuredHeight() + iQ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) eVar).leftMargin);
    }

    private int D(View view, int i6, int i7, int i8, int i9, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i10 = marginLayoutParams.leftMargin - iArr[0];
        int i11 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i10) + Math.max(0, i11);
        iArr[0] = Math.max(0, -i10);
        iArr[1] = Math.max(0, -i11);
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingLeft() + getPaddingRight() + iMax + i7, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i8, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i9, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    private void E(View view, int i6, int i7, int i8, int i9, int i10) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i7, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i8, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i9, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i10 >= 0) {
            if (mode != 0) {
                i10 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i10);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void F() {
        removeCallbacks(this.O);
        post(this.O);
    }

    private boolean L() {
        if (!this.N) {
            return false;
        }
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (M(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean M(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private void b(List list, int i6) {
        boolean z5 = e0.b0.B(this) == 1;
        int childCount = getChildCount();
        int iB = e0.d.b(i6, e0.b0.B(this));
        list.clear();
        if (!z5) {
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                e eVar = (e) childAt.getLayoutParams();
                if (eVar.f809b == 0 && M(childAt) && p(eVar.f320a) == iB) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i8 = childCount - 1; i8 >= 0; i8--) {
            View childAt2 = getChildAt(i8);
            e eVar2 = (e) childAt2.getLayoutParams();
            if (eVar2.f809b == 0 && M(childAt2) && p(eVar2.f320a) == iB) {
                list.add(childAt2);
            }
        }
    }

    private void c(View view, boolean z5) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        e eVarGenerateDefaultLayoutParams = layoutParams == null ? generateDefaultLayoutParams() : !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (e) layoutParams;
        eVarGenerateDefaultLayoutParams.f809b = 1;
        if (!z5 || this.f786j == null) {
            addView(view, eVarGenerateDefaultLayoutParams);
        } else {
            view.setLayoutParams(eVarGenerateDefaultLayoutParams);
            this.F.add(view);
        }
    }

    private MenuInflater getMenuInflater() {
        return new h.g(getContext());
    }

    private void h() {
        if (this.f797u == null) {
            this.f797u = new v1();
        }
    }

    private void i() {
        if (this.f782f == null) {
            this.f782f = new o(getContext());
        }
    }

    private void j() {
        k();
        if (this.f778b.N() == null) {
            androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) this.f778b.getMenu();
            if (this.K == null) {
                this.K = new d();
            }
            this.f778b.setExpandedActionViewsExclusive(true);
            eVar.c(this.K, this.f787k);
        }
    }

    private void k() {
        if (this.f778b == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f778b = actionMenuView;
            actionMenuView.setPopupTheme(this.f788l);
            this.f778b.setOnMenuItemClickListener(this.H);
            this.f778b.O(this.L, this.M);
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.f320a = (this.f791o & 112) | 8388613;
            this.f778b.setLayoutParams(eVarGenerateDefaultLayoutParams);
            c(this.f778b, false);
        }
    }

    private void l() {
        if (this.f781e == null) {
            this.f781e = new m(getContext(), null, b.a.I);
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.f320a = (this.f791o & 112) | 8388611;
            this.f781e.setLayoutParams(eVarGenerateDefaultLayoutParams);
        }
    }

    private int p(int i6) {
        int iB = e0.b0.B(this);
        int iB2 = e0.d.b(i6, iB) & 7;
        return (iB2 == 1 || iB2 == 3 || iB2 == 5) ? iB2 : iB == 1 ? 5 : 3;
    }

    private int q(View view, int i6) {
        e eVar = (e) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i7 = i6 > 0 ? (measuredHeight - i6) / 2 : 0;
        int iR = r(eVar.f320a);
        if (iR == 48) {
            return getPaddingTop() - i7;
        }
        if (iR == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin) - i7;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i8 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        if (iMax < i8) {
            iMax = i8;
        } else {
            int i9 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i10 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            if (i9 < i10) {
                iMax = Math.max(0, iMax - (i10 - i9));
            }
        }
        return paddingTop + iMax;
    }

    private int r(int i6) {
        int i7 = i6 & 112;
        return (i7 == 16 || i7 == 48 || i7 == 80) ? i7 : this.f800x & 112;
    }

    private int s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return e0.g.b(marginLayoutParams) + e0.g.a(marginLayoutParams);
    }

    private int t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int u(List list, int[] iArr) {
        int i6 = iArr[0];
        int i7 = iArr[1];
        int size = list.size();
        int i8 = 0;
        int measuredWidth = 0;
        while (i8 < size) {
            View view = (View) list.get(i8);
            e eVar = (e) view.getLayoutParams();
            int i9 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin - i6;
            int i10 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin - i7;
            int iMax = Math.max(0, i9);
            int iMax2 = Math.max(0, i10);
            int iMax3 = Math.max(0, -i9);
            int iMax4 = Math.max(0, -i10);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i8++;
            i7 = iMax4;
            i6 = iMax3;
        }
        return measuredWidth;
    }

    private boolean y(View view) {
        return view.getParent() == this || this.F.contains(view);
    }

    public boolean A() {
        ActionMenuView actionMenuView = this.f778b;
        return actionMenuView != null && actionMenuView.J();
    }

    void G() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((e) childAt.getLayoutParams()).f809b != 2 && childAt != this.f778b) {
                removeViewAt(childCount);
                this.F.add(childAt);
            }
        }
    }

    public void H(int i6, int i7) {
        h();
        this.f797u.g(i6, i7);
    }

    public void I(androidx.appcompat.view.menu.e eVar, androidx.appcompat.widget.c cVar) {
        if (eVar == null && this.f778b == null) {
            return;
        }
        k();
        androidx.appcompat.view.menu.e eVarN = this.f778b.N();
        if (eVarN == eVar) {
            return;
        }
        if (eVarN != null) {
            eVarN.O(this.J);
            eVarN.O(this.K);
        }
        if (this.K == null) {
            this.K = new d();
        }
        cVar.G(true);
        if (eVar != null) {
            eVar.c(cVar, this.f787k);
            eVar.c(this.K, this.f787k);
        } else {
            cVar.d(this.f787k, null);
            this.K.d(this.f787k, null);
            cVar.f(true);
            this.K.f(true);
        }
        this.f778b.setPopupTheme(this.f788l);
        this.f778b.setPresenter(cVar);
        this.J = cVar;
    }

    public void J(Context context, int i6) {
        this.f790n = i6;
        TextView textView = this.f780d;
        if (textView != null) {
            textView.setTextAppearance(context, i6);
        }
    }

    public void K(Context context, int i6) {
        this.f789m = i6;
        TextView textView = this.f779c;
        if (textView != null) {
            textView.setTextAppearance(context, i6);
        }
    }

    public boolean N() {
        ActionMenuView actionMenuView = this.f778b;
        return actionMenuView != null && actionMenuView.P();
    }

    void a() {
        for (int size = this.F.size() - 1; size >= 0; size--) {
            addView((View) this.F.get(size));
        }
        this.F.clear();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof e);
    }

    public boolean d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f778b) != null && actionMenuView.K();
    }

    public void e() {
        d dVar = this.K;
        androidx.appcompat.view.menu.g gVar = dVar == null ? null : dVar.f807c;
        if (gVar != null) {
            gVar.collapseActionView();
        }
    }

    public void f() {
        ActionMenuView actionMenuView = this.f778b;
        if (actionMenuView != null) {
            actionMenuView.B();
        }
    }

    void g() {
        if (this.f785i == null) {
            m mVar = new m(getContext(), null, b.a.I);
            this.f785i = mVar;
            mVar.setImageDrawable(this.f783g);
            this.f785i.setContentDescription(this.f784h);
            e eVarGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            eVarGenerateDefaultLayoutParams.f320a = (this.f791o & 112) | 8388611;
            eVarGenerateDefaultLayoutParams.f809b = 2;
            this.f785i.setLayoutParams(eVarGenerateDefaultLayoutParams);
            this.f785i.setOnClickListener(new c());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f785i;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f785i;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        v1 v1Var = this.f797u;
        if (v1Var != null) {
            return v1Var.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i6 = this.f799w;
        return i6 != Integer.MIN_VALUE ? i6 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        v1 v1Var = this.f797u;
        if (v1Var != null) {
            return v1Var.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        v1 v1Var = this.f797u;
        if (v1Var != null) {
            return v1Var.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        v1 v1Var = this.f797u;
        if (v1Var != null) {
            return v1Var.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i6 = this.f798v;
        return i6 != Integer.MIN_VALUE ? i6 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        androidx.appcompat.view.menu.e eVarN;
        ActionMenuView actionMenuView = this.f778b;
        return actionMenuView != null && (eVarN = actionMenuView.N()) != null && eVarN.hasVisibleItems() ? Math.max(getContentInsetEnd(), Math.max(this.f799w, 0)) : getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        return e0.b0.B(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return e0.b0.B(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f798v, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f782f;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f782f;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        j();
        return this.f778b.getMenu();
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f781e;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f781e;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    androidx.appcompat.widget.c getOuterActionMenuPresenter() {
        return this.J;
    }

    public Drawable getOverflowIcon() {
        j();
        return this.f778b.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f787k;
    }

    public int getPopupTheme() {
        return this.f788l;
    }

    public CharSequence getSubtitle() {
        return this.f802z;
    }

    final TextView getSubtitleTextView() {
        return this.f780d;
    }

    public CharSequence getTitle() {
        return this.f801y;
    }

    public int getTitleMarginBottom() {
        return this.f796t;
    }

    public int getTitleMarginEnd() {
        return this.f794r;
    }

    public int getTitleMarginStart() {
        return this.f793q;
    }

    public int getTitleMarginTop() {
        return this.f795s;
    }

    final TextView getTitleTextView() {
        return this.f779c;
    }

    public e1 getWrapper() {
        if (this.I == null) {
            this.I = new d2(this, true);
        }
        return this.I;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e ? new e((e) layoutParams) : layoutParams instanceof a.C0008a ? new e((a.C0008a) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.O);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.D = false;
        }
        if (!this.D) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.D = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.D = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0295 A[LOOP:0: B:109:0x0293->B:110:0x0295, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02b7 A[LOOP:1: B:112:0x02b5->B:113:0x02b7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02f0 A[LOOP:2: B:121:0x02ee->B:122:0x02f0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x021d  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int iB;
        int iC;
        int iMax;
        boolean zM;
        boolean zM2;
        int i10;
        int measuredHeight;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int paddingTop;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int size;
        int i22;
        int size2;
        int i23;
        int i24;
        int size3;
        boolean z6 = e0.b0.B(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i25 = width - paddingRight;
        int[] iArr = this.G;
        iArr[1] = 0;
        iArr[0] = 0;
        int iC2 = e0.b0.C(this);
        int iMin = iC2 >= 0 ? Math.min(iC2, i9 - i7) : 0;
        if (M(this.f781e)) {
            ImageButton imageButton = this.f781e;
            if (z6) {
                iC = C(imageButton, i25, iArr, iMin);
                iB = paddingLeft;
                if (M(this.f785i)) {
                    ImageButton imageButton2 = this.f785i;
                    if (z6) {
                        iC = C(imageButton2, iC, iArr, iMin);
                    } else {
                        iB = B(imageButton2, iB, iArr, iMin);
                    }
                }
                if (M(this.f778b)) {
                    ActionMenuView actionMenuView = this.f778b;
                    if (z6) {
                        iB = B(actionMenuView, iB, iArr, iMin);
                    } else {
                        iC = C(actionMenuView, iC, iArr, iMin);
                    }
                }
                int currentContentInsetLeft = getCurrentContentInsetLeft();
                int currentContentInsetRight = getCurrentContentInsetRight();
                iArr[0] = Math.max(0, currentContentInsetLeft - iB);
                iArr[1] = Math.max(0, currentContentInsetRight - (i25 - iC));
                iMax = Math.max(iB, currentContentInsetLeft);
                int iMin2 = Math.min(iC, i25 - currentContentInsetRight);
                if (M(this.f786j)) {
                    View view = this.f786j;
                    if (z6) {
                        iMin2 = C(view, iMin2, iArr, iMin);
                    } else {
                        iMax = B(view, iMax, iArr, iMin);
                    }
                }
                if (M(this.f782f)) {
                    ImageView imageView = this.f782f;
                    if (z6) {
                        iMin2 = C(imageView, iMin2, iArr, iMin);
                    } else {
                        iMax = B(imageView, iMax, iArr, iMin);
                    }
                }
                zM = M(this.f779c);
                zM2 = M(this.f780d);
                if (zM) {
                    i10 = paddingRight;
                    measuredHeight = 0;
                } else {
                    e eVar = (e) this.f779c.getLayoutParams();
                    i10 = paddingRight;
                    measuredHeight = ((ViewGroup.MarginLayoutParams) eVar).topMargin + this.f779c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin + 0;
                }
                if (zM2) {
                    i11 = width;
                } else {
                    e eVar2 = (e) this.f780d.getLayoutParams();
                    i11 = width;
                    measuredHeight += ((ViewGroup.MarginLayoutParams) eVar2).topMargin + this.f780d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin;
                }
                if (!zM || zM2) {
                    TextView textView = !zM ? this.f779c : this.f780d;
                    TextView textView2 = !zM2 ? this.f780d : this.f779c;
                    e eVar3 = (e) textView.getLayoutParams();
                    e eVar4 = (e) textView2.getLayoutParams();
                    boolean z7 = (zM && this.f779c.getMeasuredWidth() > 0) || (zM2 && this.f780d.getMeasuredWidth() > 0);
                    i12 = this.f800x & 112;
                    i13 = paddingLeft;
                    if (i12 == 48) {
                        i14 = iMax;
                        i15 = iMin;
                        paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) eVar3).topMargin + this.f795s;
                    } else if (i12 != 80) {
                        int iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                        int i26 = ((ViewGroup.MarginLayoutParams) eVar3).topMargin;
                        i15 = iMin;
                        int i27 = this.f795s;
                        i14 = iMax;
                        if (iMax2 < i26 + i27) {
                            iMax2 = i26 + i27;
                        } else {
                            int i28 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                            int i29 = ((ViewGroup.MarginLayoutParams) eVar3).bottomMargin;
                            int i30 = this.f796t;
                            if (i28 < i29 + i30) {
                                iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) eVar4).bottomMargin + i30) - i28));
                            }
                        }
                        paddingTop = paddingTop2 + iMax2;
                    } else {
                        i14 = iMax;
                        i15 = iMin;
                        paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) eVar4).bottomMargin) - this.f796t) - measuredHeight;
                    }
                    if (!z6) {
                        if (z7) {
                            i17 = this.f793q;
                            i16 = 0;
                        } else {
                            i16 = 0;
                            i17 = 0;
                        }
                        int i31 = i17 - iArr[i16];
                        iMax = i14 + Math.max(i16, i31);
                        iArr[i16] = Math.max(i16, -i31);
                        if (zM) {
                            e eVar5 = (e) this.f779c.getLayoutParams();
                            int measuredWidth = this.f779c.getMeasuredWidth() + iMax;
                            int measuredHeight2 = this.f779c.getMeasuredHeight() + paddingTop;
                            this.f779c.layout(iMax, paddingTop, measuredWidth, measuredHeight2);
                            i18 = measuredWidth + this.f794r;
                            paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) eVar5).bottomMargin;
                        } else {
                            i18 = iMax;
                        }
                        if (zM2) {
                            int i32 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f780d.getLayoutParams())).topMargin;
                            int measuredWidth2 = this.f780d.getMeasuredWidth() + iMax;
                            this.f780d.layout(iMax, i32, measuredWidth2, this.f780d.getMeasuredHeight() + i32);
                            i19 = measuredWidth2 + this.f794r;
                        } else {
                            i19 = iMax;
                        }
                        if (z7) {
                            iMax = Math.max(i18, i19);
                        }
                        b(this.E, 3);
                        size = this.E.size();
                        for (i22 = 0; i22 < size; i22++) {
                            iMax = B((View) this.E.get(i22), iMax, iArr, i15);
                        }
                        int i33 = i15;
                        b(this.E, 5);
                        size2 = this.E.size();
                        for (i23 = 0; i23 < size2; i23++) {
                            iMin2 = C((View) this.E.get(i23), iMin2, iArr, i33);
                        }
                        b(this.E, 1);
                        int iU = u(this.E, iArr);
                        i24 = (i13 + (((i11 - i13) - i10) / 2)) - (iU / 2);
                        int i34 = iU + i24;
                        if (i24 >= iMax) {
                            iMax = i34 > iMin2 ? i24 - (i34 - iMin2) : i24;
                        }
                        size3 = this.E.size();
                        while (i16 < size3) {
                            iMax = B((View) this.E.get(i16), iMax, iArr, i33);
                            i16++;
                        }
                        this.E.clear();
                    }
                    int i35 = (z7 ? this.f793q : 0) - iArr[1];
                    iMin2 -= Math.max(0, i35);
                    iArr[1] = Math.max(0, -i35);
                    if (zM) {
                        e eVar6 = (e) this.f779c.getLayoutParams();
                        int measuredWidth3 = iMin2 - this.f779c.getMeasuredWidth();
                        int measuredHeight3 = this.f779c.getMeasuredHeight() + paddingTop;
                        this.f779c.layout(measuredWidth3, paddingTop, iMin2, measuredHeight3);
                        i20 = measuredWidth3 - this.f794r;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) eVar6).bottomMargin;
                    } else {
                        i20 = iMin2;
                    }
                    if (zM2) {
                        int i36 = paddingTop + ((ViewGroup.MarginLayoutParams) ((e) this.f780d.getLayoutParams())).topMargin;
                        this.f780d.layout(iMin2 - this.f780d.getMeasuredWidth(), i36, iMin2, this.f780d.getMeasuredHeight() + i36);
                        i21 = iMin2 - this.f794r;
                    } else {
                        i21 = iMin2;
                    }
                    if (z7) {
                        iMin2 = Math.min(i20, i21);
                    }
                    iMax = i14;
                } else {
                    i13 = paddingLeft;
                    i15 = iMin;
                }
                i16 = 0;
                b(this.E, 3);
                size = this.E.size();
                while (i22 < size) {
                }
                int i332 = i15;
                b(this.E, 5);
                size2 = this.E.size();
                while (i23 < size2) {
                }
                b(this.E, 1);
                int iU2 = u(this.E, iArr);
                i24 = (i13 + (((i11 - i13) - i10) / 2)) - (iU2 / 2);
                int i342 = iU2 + i24;
                if (i24 >= iMax) {
                }
                size3 = this.E.size();
                while (i16 < size3) {
                }
                this.E.clear();
            }
            iB = B(imageButton, paddingLeft, iArr, iMin);
        } else {
            iB = paddingLeft;
        }
        iC = i25;
        if (M(this.f785i)) {
        }
        if (M(this.f778b)) {
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iB);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i25 - iC));
        iMax = Math.max(iB, currentContentInsetLeft2);
        int iMin22 = Math.min(iC, i25 - currentContentInsetRight2);
        if (M(this.f786j)) {
        }
        if (M(this.f782f)) {
        }
        zM = M(this.f779c);
        zM2 = M(this.f780d);
        if (zM) {
        }
        if (zM2) {
        }
        if (zM) {
            if (!zM) {
            }
            if (!zM2) {
            }
            e eVar32 = (e) textView.getLayoutParams();
            e eVar42 = (e) textView2.getLayoutParams();
            if (zM) {
                i12 = this.f800x & 112;
                i13 = paddingLeft;
                if (i12 == 48) {
                }
                if (!z6) {
                }
            } else {
                i12 = this.f800x & 112;
                i13 = paddingLeft;
                if (i12 == 48) {
                }
                if (!z6) {
                }
            }
        }
        b(this.E, 3);
        size = this.E.size();
        while (i22 < size) {
        }
        int i3322 = i15;
        b(this.E, 5);
        size2 = this.E.size();
        while (i23 < size2) {
        }
        b(this.E, 1);
        int iU22 = u(this.E, iArr);
        i24 = (i13 + (((i11 - i13) - i10) / 2)) - (iU22 / 2);
        int i3422 = iU22 + i24;
        if (i24 >= iMax) {
        }
        size3 = this.E.size();
        while (i16 < size3) {
        }
        this.E.clear();
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int iCombineMeasuredStates2;
        int iMax2;
        int measuredHeight;
        int[] iArr = this.G;
        boolean zB = j2.b(this);
        int i8 = !zB ? 1 : 0;
        if (M(this.f781e)) {
            E(this.f781e, i6, 0, i7, 0, this.f792p);
            measuredWidth = this.f781e.getMeasuredWidth() + s(this.f781e);
            iMax = Math.max(0, this.f781e.getMeasuredHeight() + t(this.f781e));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f781e.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (M(this.f785i)) {
            E(this.f785i, i6, 0, i7, 0, this.f792p);
            measuredWidth = this.f785i.getMeasuredWidth() + s(this.f785i);
            iMax = Math.max(iMax, this.f785i.getMeasuredHeight() + t(this.f785i));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f785i.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = 0 + Math.max(currentContentInsetStart, measuredWidth);
        iArr[zB ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (M(this.f778b)) {
            E(this.f778b, i6, iMax3, i7, 0, this.f792p);
            measuredWidth2 = this.f778b.getMeasuredWidth() + s(this.f778b);
            iMax = Math.max(iMax, this.f778b.getMeasuredHeight() + t(this.f778b));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f778b.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr[i8] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (M(this.f786j)) {
            iMax4 += D(this.f786j, i6, iMax4, i7, 0, iArr);
            iMax = Math.max(iMax, this.f786j.getMeasuredHeight() + t(this.f786j));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f786j.getMeasuredState());
        }
        if (M(this.f782f)) {
            iMax4 += D(this.f782f, i6, iMax4, i7, 0, iArr);
            iMax = Math.max(iMax, this.f782f.getMeasuredHeight() + t(this.f782f));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f782f.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (((e) childAt.getLayoutParams()).f809b == 0 && M(childAt)) {
                iMax4 += D(childAt, i6, iMax4, i7, 0, iArr);
                iMax = Math.max(iMax, childAt.getMeasuredHeight() + t(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i10 = this.f795s + this.f796t;
        int i11 = this.f793q + this.f794r;
        if (M(this.f779c)) {
            D(this.f779c, i6, iMax4 + i11, i7, i10, iArr);
            int measuredWidth3 = this.f779c.getMeasuredWidth() + s(this.f779c);
            measuredHeight = this.f779c.getMeasuredHeight() + t(this.f779c);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f779c.getMeasuredState());
            iMax2 = measuredWidth3;
        } else {
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
            measuredHeight = 0;
        }
        if (M(this.f780d)) {
            iMax2 = Math.max(iMax2, D(this.f780d, i6, iMax4 + i11, i7, measuredHeight + i10, iArr));
            measuredHeight += this.f780d.getMeasuredHeight() + t(this.f780d);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f780d.getMeasuredState());
        }
        int iMax5 = Math.max(iMax, measuredHeight);
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax4 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i6, (-16777216) & iCombineMeasuredStates2), L() ? 0 : View.resolveSizeAndState(Math.max(iMax5 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i7, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.e());
        ActionMenuView actionMenuView = this.f778b;
        androidx.appcompat.view.menu.e eVarN = actionMenuView != null ? actionMenuView.N() : null;
        int i6 = gVar.f810c;
        if (i6 != 0 && this.K != null && eVarN != null && (menuItemFindItem = eVarN.findItem(i6)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (gVar.f811d) {
            F();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i6) {
        super.onRtlPropertiesChanged(i6);
        h();
        this.f797u.f(i6 == 1);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.g gVar;
        g gVar2 = new g(super.onSaveInstanceState());
        d dVar = this.K;
        if (dVar != null && (gVar = dVar.f807c) != null) {
            gVar2.f810c = gVar.getItemId();
        }
        gVar2.f811d = A();
        return gVar2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.C = false;
        }
        if (!this.C) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.C = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.C = false;
        }
        return true;
    }

    public void setCollapseContentDescription(int i6) {
        setCollapseContentDescription(i6 != 0 ? getContext().getText(i6) : null);
    }

    public void setCollapseIcon(int i6) {
        setCollapseIcon(e.b.d(getContext(), i6));
    }

    public void setCollapsible(boolean z5) {
        this.N = z5;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i6) {
        if (i6 < 0) {
            i6 = Integer.MIN_VALUE;
        }
        if (i6 != this.f799w) {
            this.f799w = i6;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i6) {
        if (i6 < 0) {
            i6 = Integer.MIN_VALUE;
        }
        if (i6 != this.f798v) {
            this.f798v = i6;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i6) {
        setLogo(e.b.d(getContext(), i6));
    }

    public void setLogoDescription(int i6) {
        setLogoDescription(getContext().getText(i6));
    }

    public void setNavigationContentDescription(int i6) {
        setNavigationContentDescription(i6 != 0 ? getContext().getText(i6) : null);
    }

    public void setNavigationIcon(int i6) {
        setNavigationIcon(e.b.d(getContext(), i6));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        l();
        this.f781e.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(f fVar) {
    }

    public void setOverflowIcon(Drawable drawable) {
        j();
        this.f778b.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i6) {
        if (this.f788l != i6) {
            this.f788l = i6;
            if (i6 == 0) {
                this.f787k = getContext();
            } else {
                this.f787k = new ContextThemeWrapper(getContext(), i6);
            }
        }
    }

    public void setSubtitle(int i6) {
        setSubtitle(getContext().getText(i6));
    }

    public void setSubtitleTextColor(int i6) {
        setSubtitleTextColor(ColorStateList.valueOf(i6));
    }

    public void setTitle(int i6) {
        setTitle(getContext().getText(i6));
    }

    public void setTitleMarginBottom(int i6) {
        this.f796t = i6;
        requestLayout();
    }

    public void setTitleMarginEnd(int i6) {
        this.f794r = i6;
        requestLayout();
    }

    public void setTitleMarginStart(int i6) {
        this.f793q = i6;
        requestLayout();
    }

    public void setTitleMarginTop(int i6) {
        this.f795s = i6;
        requestLayout();
    }

    public void setTitleTextColor(int i6) {
        setTitleTextColor(ColorStateList.valueOf(i6));
    }

    public boolean v() {
        d dVar = this.K;
        return (dVar == null || dVar.f807c == null) ? false : true;
    }

    public boolean w() {
        ActionMenuView actionMenuView = this.f778b;
        return actionMenuView != null && actionMenuView.H();
    }

    public void x(int i6) {
        getMenuInflater().inflate(i6, getMenu());
    }

    public boolean z() {
        ActionMenuView actionMenuView = this.f778b;
        return actionMenuView != null && actionMenuView.I();
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f800x = 8388627;
        this.E = new ArrayList();
        this.F = new ArrayList();
        this.G = new int[2];
        this.H = new a();
        this.O = new b();
        Context context2 = getContext();
        int[] iArr = b.j.W2;
        c2 c2VarV = c2.v(context2, attributeSet, iArr, i6, 0);
        e0.b0.j0(this, context, iArr, attributeSet, c2VarV.r(), i6, 0);
        this.f789m = c2VarV.n(b.j.f2964y3, 0);
        this.f790n = c2VarV.n(b.j.f2919p3, 0);
        this.f800x = c2VarV.l(b.j.X2, this.f800x);
        this.f791o = c2VarV.l(b.j.Y2, 48);
        int iE = c2VarV.e(b.j.f2934s3, 0);
        int i7 = b.j.f2959x3;
        iE = c2VarV.s(i7) ? c2VarV.e(i7, iE) : iE;
        this.f796t = iE;
        this.f795s = iE;
        this.f794r = iE;
        this.f793q = iE;
        int iE2 = c2VarV.e(b.j.f2949v3, -1);
        if (iE2 >= 0) {
            this.f793q = iE2;
        }
        int iE3 = c2VarV.e(b.j.f2944u3, -1);
        if (iE3 >= 0) {
            this.f794r = iE3;
        }
        int iE4 = c2VarV.e(b.j.f2954w3, -1);
        if (iE4 >= 0) {
            this.f795s = iE4;
        }
        int iE5 = c2VarV.e(b.j.f2939t3, -1);
        if (iE5 >= 0) {
            this.f796t = iE5;
        }
        this.f792p = c2VarV.f(b.j.f2889j3, -1);
        int iE6 = c2VarV.e(b.j.f2869f3, Integer.MIN_VALUE);
        int iE7 = c2VarV.e(b.j.f2849b3, Integer.MIN_VALUE);
        int iF = c2VarV.f(b.j.f2859d3, 0);
        int iF2 = c2VarV.f(b.j.f2864e3, 0);
        h();
        this.f797u.e(iF, iF2);
        if (iE6 != Integer.MIN_VALUE || iE7 != Integer.MIN_VALUE) {
            this.f797u.g(iE6, iE7);
        }
        this.f798v = c2VarV.e(b.j.f2874g3, Integer.MIN_VALUE);
        this.f799w = c2VarV.e(b.j.f2854c3, Integer.MIN_VALUE);
        this.f783g = c2VarV.g(b.j.f2844a3);
        this.f784h = c2VarV.p(b.j.Z2);
        CharSequence charSequenceP = c2VarV.p(b.j.f2929r3);
        if (!TextUtils.isEmpty(charSequenceP)) {
            setTitle(charSequenceP);
        }
        CharSequence charSequenceP2 = c2VarV.p(b.j.f2914o3);
        if (!TextUtils.isEmpty(charSequenceP2)) {
            setSubtitle(charSequenceP2);
        }
        this.f787k = getContext();
        setPopupTheme(c2VarV.n(b.j.f2909n3, 0));
        Drawable drawableG = c2VarV.g(b.j.f2904m3);
        if (drawableG != null) {
            setNavigationIcon(drawableG);
        }
        CharSequence charSequenceP3 = c2VarV.p(b.j.f2899l3);
        if (!TextUtils.isEmpty(charSequenceP3)) {
            setNavigationContentDescription(charSequenceP3);
        }
        Drawable drawableG2 = c2VarV.g(b.j.f2879h3);
        if (drawableG2 != null) {
            setLogo(drawableG2);
        }
        CharSequence charSequenceP4 = c2VarV.p(b.j.f2884i3);
        if (!TextUtils.isEmpty(charSequenceP4)) {
            setLogoDescription(charSequenceP4);
        }
        int i8 = b.j.f2969z3;
        if (c2VarV.s(i8)) {
            setTitleTextColor(c2VarV.c(i8));
        }
        int i9 = b.j.f2924q3;
        if (c2VarV.s(i9)) {
            setSubtitleTextColor(c2VarV.c(i9));
        }
        int i10 = b.j.f2894k3;
        if (c2VarV.s(i10)) {
            x(c2VarV.n(i10, 0));
        }
        c2VarV.w();
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ImageButton imageButton = this.f785i;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            this.f785i.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f785i;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f783g);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            i();
            if (!y(this.f782f)) {
                c(this.f782f, true);
            }
        } else {
            ImageView imageView = this.f782f;
            if (imageView != null && y(imageView)) {
                removeView(this.f782f);
                this.F.remove(this.f782f);
            }
        }
        ImageView imageView2 = this.f782f;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            i();
        }
        ImageView imageView = this.f782f;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            l();
        }
        ImageButton imageButton = this.f781e;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            l();
            if (!y(this.f781e)) {
                c(this.f781e, true);
            }
        } else {
            ImageButton imageButton = this.f781e;
            if (imageButton != null && y(imageButton)) {
                removeView(this.f781e);
                this.F.remove(this.f781e);
            }
        }
        ImageButton imageButton2 = this.f781e;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f780d;
            if (textView != null && y(textView)) {
                removeView(this.f780d);
                this.F.remove(this.f780d);
            }
        } else {
            if (this.f780d == null) {
                Context context = getContext();
                n0 n0Var = new n0(context);
                this.f780d = n0Var;
                n0Var.setSingleLine();
                this.f780d.setEllipsize(TextUtils.TruncateAt.END);
                int i6 = this.f790n;
                if (i6 != 0) {
                    this.f780d.setTextAppearance(context, i6);
                }
                ColorStateList colorStateList = this.B;
                if (colorStateList != null) {
                    this.f780d.setTextColor(colorStateList);
                }
            }
            if (!y(this.f780d)) {
                c(this.f780d, true);
            }
        }
        TextView textView2 = this.f780d;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f802z = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.B = colorStateList;
        TextView textView = this.f780d;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f779c;
            if (textView != null && y(textView)) {
                removeView(this.f779c);
                this.F.remove(this.f779c);
            }
        } else {
            if (this.f779c == null) {
                Context context = getContext();
                n0 n0Var = new n0(context);
                this.f779c = n0Var;
                n0Var.setSingleLine();
                this.f779c.setEllipsize(TextUtils.TruncateAt.END);
                int i6 = this.f789m;
                if (i6 != 0) {
                    this.f779c.setTextAppearance(context, i6);
                }
                ColorStateList colorStateList = this.A;
                if (colorStateList != null) {
                    this.f779c.setTextColor(colorStateList);
                }
            }
            if (!y(this.f779c)) {
                c(this.f779c, true);
            }
        }
        TextView textView2 = this.f779c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f801y = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.A = colorStateList;
        TextView textView = this.f779c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }
}
