package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends androidx.appcompat.widget.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f656j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f657k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f658l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f659m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private LinearLayout f660n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f661o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f662p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f663q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f664r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f665s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f666t;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h.b f667b;

        a(h.b bVar) {
            this.f667b = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f667b.c();
        }
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    private void i() {
        if (this.f660n == null) {
            LayoutInflater.from(getContext()).inflate(b.g.f2804a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f660n = linearLayout;
            this.f661o = (TextView) linearLayout.findViewById(b.f.f2782e);
            this.f662p = (TextView) this.f660n.findViewById(b.f.f2781d);
            if (this.f663q != 0) {
                this.f661o.setTextAppearance(getContext(), this.f663q);
            }
            if (this.f664r != 0) {
                this.f662p.setTextAppearance(getContext(), this.f664r);
            }
        }
        this.f661o.setText(this.f656j);
        this.f662p.setText(this.f657k);
        boolean z5 = !TextUtils.isEmpty(this.f656j);
        boolean z6 = !TextUtils.isEmpty(this.f657k);
        int i6 = 0;
        this.f662p.setVisibility(z6 ? 0 : 8);
        LinearLayout linearLayout2 = this.f660n;
        if (!z5 && !z6) {
            i6 = 8;
        }
        linearLayout2.setVisibility(i6);
        if (this.f660n.getParent() == null) {
            addView(this.f660n);
        }
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ e0.r0 f(int i6, long j6) {
        return super.f(i6, j6);
    }

    public void g() {
        if (this.f658l == null) {
            k();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // androidx.appcompat.widget.a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    public CharSequence getSubtitle() {
        return this.f657k;
    }

    public CharSequence getTitle() {
        return this.f656j;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void h(h.b bVar) {
        View viewInflate;
        c cVar;
        View view = this.f658l;
        if (view != null) {
            if (view.getParent() == null) {
                viewInflate = this.f658l;
            }
            this.f658l.findViewById(b.f.f2786i).setOnClickListener(new a(bVar));
            androidx.appcompat.view.menu.e eVar = (androidx.appcompat.view.menu.e) bVar.e();
            cVar = this.f819e;
            if (cVar != null) {
                cVar.y();
            }
            c cVar2 = new c(getContext());
            this.f819e = cVar2;
            cVar2.J(true);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
            eVar.c(this.f819e, this.f817c);
            ActionMenuView actionMenuView = (ActionMenuView) this.f819e.o(this);
            this.f818d = actionMenuView;
            e0.b0.o0(actionMenuView, null);
            addView(this.f818d, layoutParams);
        }
        viewInflate = LayoutInflater.from(getContext()).inflate(this.f666t, (ViewGroup) this, false);
        this.f658l = viewInflate;
        addView(viewInflate);
        this.f658l.findViewById(b.f.f2786i).setOnClickListener(new a(bVar));
        androidx.appcompat.view.menu.e eVar2 = (androidx.appcompat.view.menu.e) bVar.e();
        cVar = this.f819e;
        if (cVar != null) {
        }
        c cVar22 = new c(getContext());
        this.f819e = cVar22;
        cVar22.J(true);
        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-2, -1);
        eVar2.c(this.f819e, this.f817c);
        ActionMenuView actionMenuView2 = (ActionMenuView) this.f819e.o(this);
        this.f818d = actionMenuView2;
        e0.b0.o0(actionMenuView2, null);
        addView(this.f818d, layoutParams2);
    }

    public boolean j() {
        return this.f665s;
    }

    public void k() {
        removeAllViews();
        this.f659m = null;
        this.f818d = null;
    }

    public boolean l() {
        c cVar = this.f819e;
        if (cVar != null) {
            return cVar.K();
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c cVar = this.f819e;
        if (cVar != null) {
            cVar.B();
            this.f819e.C();
        }
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() != 32) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            return;
        }
        accessibilityEvent.setSource(this);
        accessibilityEvent.setClassName(getClass().getName());
        accessibilityEvent.setPackageName(getContext().getPackageName());
        accessibilityEvent.setContentDescription(this.f656j);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        boolean zB = j2.b(this);
        int paddingRight = zB ? (i8 - i6) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i9 - i7) - getPaddingTop()) - getPaddingBottom();
        View view = this.f658l;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f658l.getLayoutParams();
            int i10 = zB ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i11 = zB ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iD = androidx.appcompat.widget.a.d(paddingRight, i10, zB);
            paddingRight = androidx.appcompat.widget.a.d(iD + e(this.f658l, iD, paddingTop, paddingTop2, zB), i11, zB);
        }
        int iE = paddingRight;
        LinearLayout linearLayout = this.f660n;
        if (linearLayout != null && this.f659m == null && linearLayout.getVisibility() != 8) {
            iE += e(this.f660n, iE, paddingTop, paddingTop2, zB);
        }
        int i12 = iE;
        View view2 = this.f659m;
        if (view2 != null) {
            e(view2, i12, paddingTop, paddingTop2, zB);
        }
        int paddingLeft = zB ? getPaddingLeft() : (i8 - i6) - getPaddingRight();
        ActionMenuView actionMenuView = this.f818d;
        if (actionMenuView != null) {
            e(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zB);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        if (View.MeasureSpec.getMode(i6) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i7) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i6);
        int size2 = this.f820f;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i7);
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f658l;
        if (view != null) {
            int iC = c(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f658l.getLayoutParams();
            paddingLeft = iC - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f818d;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = c(this.f818d, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f660n;
        if (linearLayout != null && this.f659m == null) {
            if (this.f665s) {
                this.f660n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f660n.getMeasuredWidth();
                boolean z5 = measuredWidth <= paddingLeft;
                if (z5) {
                    paddingLeft -= measuredWidth;
                }
                this.f660n.setVisibility(z5 ? 0 : 8);
            } else {
                paddingLeft = c(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f659m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i8 = layoutParams.width;
            int i9 = i8 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i8 >= 0) {
                paddingLeft = Math.min(i8, paddingLeft);
            }
            int i10 = layoutParams.height;
            int i11 = i10 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i10 >= 0) {
                iMin = Math.min(i10, iMin);
            }
            this.f659m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i9), View.MeasureSpec.makeMeasureSpec(iMin, i11));
        }
        if (this.f820f > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            int measuredHeight = getChildAt(i13).getMeasuredHeight() + paddingTop;
            if (measuredHeight > i12) {
                i12 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i12);
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.widget.a
    public void setContentHeight(int i6) {
        this.f820f = i6;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f659m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f659m = view;
        if (view != null && (linearLayout = this.f660n) != null) {
            removeView(linearLayout);
            this.f660n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f657k = charSequence;
        i();
    }

    public void setTitle(CharSequence charSequence) {
        this.f656j = charSequence;
        i();
    }

    public void setTitleOptional(boolean z5) {
        if (z5 != this.f665s) {
            requestLayout();
        }
        this.f665s = z5;
    }

    @Override // androidx.appcompat.widget.a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i6) {
        super.setVisibility(i6);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.a.f2713g);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        c2 c2VarV = c2.v(context, attributeSet, b.j.f2960y, i6, 0);
        e0.b0.o0(this, c2VarV.g(b.j.f2965z));
        this.f663q = c2VarV.n(b.j.D, 0);
        this.f664r = c2VarV.n(b.j.C, 0);
        this.f820f = c2VarV.m(b.j.B, 0);
        this.f666t = c2VarV.n(b.j.A, b.g.f2807d);
        c2VarV.w();
    }
}
