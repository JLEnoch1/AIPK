package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes.dex */
public abstract class j1 extends ViewGroup {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f975h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f976i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f977j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int[] f978k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f979l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f980m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f981n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f982o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f983p;

    public static class a extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f985b;

        public a(int i6, int i7) {
            super(i6, i7);
            this.f985b = -1;
            this.f984a = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f985b = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.j.f2897l1);
            this.f984a = typedArrayObtainStyledAttributes.getFloat(b.j.f2907n1, 0.0f);
            this.f985b = typedArrayObtainStyledAttributes.getInt(b.j.f2902m1, -1);
            typedArrayObtainStyledAttributes.recycle();
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f985b = -1;
        }
    }

    public j1(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void A(View view, int i6, int i7, int i8, int i9) {
        view.layout(i6, i7, i8 + i6, i9 + i7);
    }

    private void k(int i6, int i7) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        for (int i8 = 0; i8 < i6; i8++) {
            View viewS = s(i8);
            if (viewS.getVisibility() != 8) {
                a aVar = (a) viewS.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) aVar).height == -1) {
                    int i9 = ((ViewGroup.MarginLayoutParams) aVar).width;
                    ((ViewGroup.MarginLayoutParams) aVar).width = viewS.getMeasuredWidth();
                    measureChildWithMargins(viewS, i7, 0, iMakeMeasureSpec, 0);
                    ((ViewGroup.MarginLayoutParams) aVar).width = i9;
                }
            }
        }
    }

    private void l(int i6, int i7) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        for (int i8 = 0; i8 < i6; i8++) {
            View viewS = s(i8);
            if (viewS.getVisibility() != 8) {
                a aVar = (a) viewS.getLayoutParams();
                if (((ViewGroup.MarginLayoutParams) aVar).width == -1) {
                    int i9 = ((ViewGroup.MarginLayoutParams) aVar).height;
                    ((ViewGroup.MarginLayoutParams) aVar).height = viewS.getMeasuredHeight();
                    measureChildWithMargins(viewS, iMakeMeasureSpec, 0, i7, 0);
                    ((ViewGroup.MarginLayoutParams) aVar).height = i9;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    void g(Canvas canvas) {
        int right;
        int left;
        int paddingRight;
        int virtualChildCount = getVirtualChildCount();
        boolean zB = j2.b(this);
        for (int i6 = 0; i6 < virtualChildCount; i6++) {
            View viewS = s(i6);
            if (viewS != null && viewS.getVisibility() != 8 && t(i6)) {
                a aVar = (a) viewS.getLayoutParams();
                j(canvas, zB ? viewS.getRight() + ((ViewGroup.MarginLayoutParams) aVar).rightMargin : (viewS.getLeft() - ((ViewGroup.MarginLayoutParams) aVar).leftMargin) - this.f980m);
            }
        }
        if (t(virtualChildCount)) {
            View viewS2 = s(virtualChildCount - 1);
            if (viewS2 != null) {
                a aVar2 = (a) viewS2.getLayoutParams();
                if (zB) {
                    left = viewS2.getLeft();
                    paddingRight = ((ViewGroup.MarginLayoutParams) aVar2).leftMargin;
                    right = (left - paddingRight) - this.f980m;
                } else {
                    right = viewS2.getRight() + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin;
                }
            } else if (zB) {
                right = getPaddingLeft();
            } else {
                left = getWidth();
                paddingRight = getPaddingRight();
                right = (left - paddingRight) - this.f980m;
            }
            j(canvas, right);
        }
    }

    @Override // android.view.View
    public int getBaseline() {
        int i6;
        if (this.f970c < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i7 = this.f970c;
        if (childCount <= i7) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i7);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f970c == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f971d;
        if (this.f972e == 1 && (i6 = this.f973f & 112) != 48) {
            if (i6 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f974g) / 2;
            } else if (i6 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f974g;
            }
        }
        return bottom + ((ViewGroup.MarginLayoutParams) ((a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f970c;
    }

    public Drawable getDividerDrawable() {
        return this.f979l;
    }

    public int getDividerPadding() {
        return this.f983p;
    }

    public int getDividerWidth() {
        return this.f980m;
    }

    public int getGravity() {
        return this.f973f;
    }

    public int getOrientation() {
        return this.f972e;
    }

    public int getShowDividers() {
        return this.f982o;
    }

    int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f975h;
    }

    void h(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i6 = 0; i6 < virtualChildCount; i6++) {
            View viewS = s(i6);
            if (viewS != null && viewS.getVisibility() != 8 && t(i6)) {
                i(canvas, (viewS.getTop() - ((ViewGroup.MarginLayoutParams) ((a) viewS.getLayoutParams())).topMargin) - this.f981n);
            }
        }
        if (t(virtualChildCount)) {
            View viewS2 = s(virtualChildCount - 1);
            i(canvas, viewS2 == null ? (getHeight() - getPaddingBottom()) - this.f981n : viewS2.getBottom() + ((ViewGroup.MarginLayoutParams) ((a) viewS2.getLayoutParams())).bottomMargin);
        }
    }

    void i(Canvas canvas, int i6) {
        this.f979l.setBounds(getPaddingLeft() + this.f983p, i6, (getWidth() - getPaddingRight()) - this.f983p, this.f981n + i6);
        this.f979l.draw(canvas);
    }

    void j(Canvas canvas, int i6) {
        this.f979l.setBounds(i6, getPaddingTop() + this.f983p, this.f980m + i6, (getHeight() - getPaddingBottom()) - this.f983p);
        this.f979l.draw(canvas);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        int i6 = this.f972e;
        if (i6 == 0) {
            return new a(-2, -2);
        }
        if (i6 == 1) {
            return new a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f979l == null) {
            return;
        }
        if (this.f972e == 1) {
            h(canvas);
        } else {
            g(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        if (this.f972e == 1) {
            v(i6, i7, i8, i9);
        } else {
            u(i6, i7, i8, i9);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        if (this.f972e == 1) {
            z(i6, i7);
        } else {
            x(i6, i7);
        }
    }

    int p(View view, int i6) {
        return 0;
    }

    int q(View view) {
        return 0;
    }

    int r(View view) {
        return 0;
    }

    View s(int i6) {
        return getChildAt(i6);
    }

    public void setBaselineAligned(boolean z5) {
        this.f969b = z5;
    }

    public void setBaselineAlignedChildIndex(int i6) {
        if (i6 >= 0 && i6 < getChildCount()) {
            this.f970c = i6;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f979l) {
            return;
        }
        this.f979l = drawable;
        if (drawable != null) {
            this.f980m = drawable.getIntrinsicWidth();
            this.f981n = drawable.getIntrinsicHeight();
        } else {
            this.f980m = 0;
            this.f981n = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i6) {
        this.f983p = i6;
    }

    public void setGravity(int i6) {
        if (this.f973f != i6) {
            if ((8388615 & i6) == 0) {
                i6 |= 8388611;
            }
            if ((i6 & 112) == 0) {
                i6 |= 48;
            }
            this.f973f = i6;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i6) {
        int i7 = i6 & 8388615;
        int i8 = this.f973f;
        if ((8388615 & i8) != i7) {
            this.f973f = i7 | ((-8388616) & i8);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z5) {
        this.f976i = z5;
    }

    public void setOrientation(int i6) {
        if (this.f972e != i6) {
            this.f972e = i6;
            requestLayout();
        }
    }

    public void setShowDividers(int i6) {
        if (i6 != this.f982o) {
            requestLayout();
        }
        this.f982o = i6;
    }

    public void setVerticalGravity(int i6) {
        int i7 = i6 & 112;
        int i8 = this.f973f;
        if ((i8 & 112) != i7) {
            this.f973f = i7 | (i8 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f6) {
        this.f975h = Math.max(0.0f, f6);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    protected boolean t(int i6) {
        if (i6 == 0) {
            return (this.f982o & 1) != 0;
        }
        if (i6 == getChildCount()) {
            return (this.f982o & 4) != 0;
        }
        if ((this.f982o & 2) == 0) {
            return false;
        }
        for (int i7 = i6 - 1; i7 >= 0; i7--) {
            if (getChildAt(i7).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void u(int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int measuredHeight;
        int i16;
        boolean zB = j2.b(this);
        int paddingTop = getPaddingTop();
        int i17 = i9 - i7;
        int paddingBottom = i17 - getPaddingBottom();
        int paddingBottom2 = (i17 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i18 = this.f973f;
        int i19 = i18 & 112;
        boolean z5 = this.f969b;
        int[] iArr = this.f977j;
        int[] iArr2 = this.f978k;
        int iB = e0.d.b(8388615 & i18, e0.b0.B(this));
        int paddingLeft = iB != 1 ? iB != 5 ? getPaddingLeft() : ((getPaddingLeft() + i8) - i6) - this.f974g : getPaddingLeft() + (((i8 - i6) - this.f974g) / 2);
        if (zB) {
            i10 = virtualChildCount - 1;
            i11 = -1;
        } else {
            i10 = 0;
            i11 = 1;
        }
        int iP = 0;
        while (iP < virtualChildCount) {
            int i20 = i10 + (i11 * iP);
            View viewS = s(i20);
            if (viewS == null) {
                paddingLeft += y(i20);
            } else if (viewS.getVisibility() != 8) {
                int measuredWidth = viewS.getMeasuredWidth();
                int measuredHeight2 = viewS.getMeasuredHeight();
                a aVar = (a) viewS.getLayoutParams();
                int i21 = iP;
                if (z5) {
                    i12 = virtualChildCount;
                    int baseline = ((ViewGroup.MarginLayoutParams) aVar).height != -1 ? viewS.getBaseline() : -1;
                    i13 = aVar.f985b;
                    if (i13 < 0) {
                        i13 = i19;
                    }
                    i14 = i13 & 112;
                    i15 = i19;
                    if (i14 != 16) {
                        measuredHeight = ((((paddingBottom2 - measuredHeight2) / 2) + paddingTop) + ((ViewGroup.MarginLayoutParams) aVar).topMargin) - ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                    } else if (i14 == 48) {
                        measuredHeight = ((ViewGroup.MarginLayoutParams) aVar).topMargin + paddingTop;
                        if (baseline != -1) {
                            measuredHeight += iArr[1] - baseline;
                        }
                    } else if (i14 != 80) {
                        measuredHeight = paddingTop;
                    } else {
                        measuredHeight = (paddingBottom - measuredHeight2) - ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                        if (baseline != -1) {
                            measuredHeight -= iArr2[2] - (viewS.getMeasuredHeight() - baseline);
                        }
                    }
                    if (t(i20)) {
                        paddingLeft += this.f980m;
                    }
                    int i22 = ((ViewGroup.MarginLayoutParams) aVar).leftMargin + paddingLeft;
                    i16 = paddingTop;
                    A(viewS, i22 + q(viewS), measuredHeight, measuredWidth, measuredHeight2);
                    int iR = i22 + measuredWidth + ((ViewGroup.MarginLayoutParams) aVar).rightMargin + r(viewS);
                    iP = i21 + p(viewS, i20);
                    paddingLeft = iR;
                    iP++;
                    virtualChildCount = i12;
                    i19 = i15;
                    paddingTop = i16;
                } else {
                    i12 = virtualChildCount;
                }
                i13 = aVar.f985b;
                if (i13 < 0) {
                }
                i14 = i13 & 112;
                i15 = i19;
                if (i14 != 16) {
                }
                if (t(i20)) {
                }
                int i222 = ((ViewGroup.MarginLayoutParams) aVar).leftMargin + paddingLeft;
                i16 = paddingTop;
                A(viewS, i222 + q(viewS), measuredHeight, measuredWidth, measuredHeight2);
                int iR2 = i222 + measuredWidth + ((ViewGroup.MarginLayoutParams) aVar).rightMargin + r(viewS);
                iP = i21 + p(viewS, i20);
                paddingLeft = iR2;
                iP++;
                virtualChildCount = i12;
                i19 = i15;
                paddingTop = i16;
            }
            i16 = paddingTop;
            i12 = virtualChildCount;
            i15 = i19;
            iP++;
            virtualChildCount = i12;
            i19 = i15;
            paddingTop = i16;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void v(int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        int paddingLeft = getPaddingLeft();
        int i12 = i8 - i6;
        int paddingRight = i12 - getPaddingRight();
        int paddingRight2 = (i12 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i13 = this.f973f;
        int i14 = i13 & 112;
        int i15 = i13 & 8388615;
        int paddingTop = i14 != 16 ? i14 != 80 ? getPaddingTop() : ((getPaddingTop() + i9) - i7) - this.f974g : getPaddingTop() + (((i9 - i7) - this.f974g) / 2);
        int iP = 0;
        while (iP < virtualChildCount) {
            View viewS = s(iP);
            if (viewS == null) {
                paddingTop += y(iP);
            } else if (viewS.getVisibility() != 8) {
                int measuredWidth = viewS.getMeasuredWidth();
                int measuredHeight = viewS.getMeasuredHeight();
                a aVar = (a) viewS.getLayoutParams();
                int i16 = aVar.f985b;
                if (i16 < 0) {
                    i16 = i15;
                }
                int iB = e0.d.b(i16, e0.b0.B(this)) & 7;
                if (iB == 1) {
                    i10 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((ViewGroup.MarginLayoutParams) aVar).leftMargin;
                } else if (iB != 5) {
                    i11 = ((ViewGroup.MarginLayoutParams) aVar).leftMargin + paddingLeft;
                    int i17 = i11;
                    if (t(iP)) {
                        paddingTop += this.f981n;
                    }
                    int i18 = paddingTop + ((ViewGroup.MarginLayoutParams) aVar).topMargin;
                    A(viewS, i17, i18 + q(viewS), measuredWidth, measuredHeight);
                    int iR = i18 + measuredHeight + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin + r(viewS);
                    iP += p(viewS, iP);
                    paddingTop = iR;
                } else {
                    i10 = paddingRight - measuredWidth;
                }
                i11 = i10 - ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
                int i172 = i11;
                if (t(iP)) {
                }
                int i182 = paddingTop + ((ViewGroup.MarginLayoutParams) aVar).topMargin;
                A(viewS, i172, i182 + q(viewS), measuredWidth, measuredHeight);
                int iR2 = i182 + measuredHeight + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin + r(viewS);
                iP += p(viewS, iP);
                paddingTop = iR2;
            }
            iP++;
        }
    }

    void w(View view, int i6, int i7, int i8, int i9, int i10) {
        measureChildWithMargins(view, i7, i8, i9, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x03ad A[PHI: r3
      0x03ad: PHI (r3v32 int) = (r3v28 int), (r3v33 int) binds: [B:168:0x03ab, B:164:0x03a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void x(int i6, int i7) {
        int[] iArr;
        int i8;
        int iMax;
        int i9;
        int i10;
        int iMax2;
        int iMax3;
        int i11;
        int i12;
        float f6;
        int i13;
        int baseline;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z5;
        boolean z6;
        View view;
        int iMax4;
        int i19;
        boolean z7;
        int measuredHeight;
        int iP;
        int baseline2;
        int i20;
        this.f974g = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        if (this.f977j == null || this.f978k == null) {
            this.f977j = new int[4];
            this.f978k = new int[4];
        }
        int[] iArr2 = this.f977j;
        int[] iArr3 = this.f978k;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        iArr3[3] = -1;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        boolean z8 = this.f969b;
        boolean z9 = this.f976i;
        int i21 = 1073741824;
        boolean z10 = mode == 1073741824;
        float f7 = 0.0f;
        int iP2 = 0;
        int iMax5 = 0;
        int iMax6 = 0;
        int iMax7 = 0;
        int iMax8 = 0;
        boolean z11 = false;
        int iCombineMeasuredStates = 0;
        boolean z12 = true;
        boolean z13 = false;
        while (true) {
            iArr = iArr3;
            if (iP2 >= virtualChildCount) {
                break;
            }
            View viewS = s(iP2);
            if (viewS == null) {
                this.f974g += y(iP2);
            } else if (viewS.getVisibility() == 8) {
                iP2 += p(viewS, iP2);
            } else {
                if (t(iP2)) {
                    this.f974g += this.f980m;
                }
                a aVar = (a) viewS.getLayoutParams();
                float f8 = aVar.f984a;
                float f9 = f7 + f8;
                if (mode == i21 && ((ViewGroup.MarginLayoutParams) aVar).width == 0 && f8 > 0.0f) {
                    int i22 = this.f974g;
                    this.f974g = z10 ? i22 + ((ViewGroup.MarginLayoutParams) aVar).leftMargin + ((ViewGroup.MarginLayoutParams) aVar).rightMargin : Math.max(i22, ((ViewGroup.MarginLayoutParams) aVar).leftMargin + i22 + ((ViewGroup.MarginLayoutParams) aVar).rightMargin);
                    if (z8) {
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                        viewS.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        i18 = iP2;
                        z5 = z9;
                        z6 = z8;
                        view = viewS;
                    } else {
                        i18 = iP2;
                        z5 = z9;
                        z6 = z8;
                        view = viewS;
                        i19 = 1073741824;
                        z11 = true;
                        if (mode2 == i19 && ((ViewGroup.MarginLayoutParams) aVar).height == -1) {
                            z7 = true;
                            z13 = true;
                        } else {
                            z7 = false;
                        }
                        int i23 = ((ViewGroup.MarginLayoutParams) aVar).topMargin + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                        measuredHeight = view.getMeasuredHeight() + i23;
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        if (z6 && (baseline2 = view.getBaseline()) != -1) {
                            i20 = aVar.f985b;
                            if (i20 < 0) {
                                i20 = this.f973f;
                            }
                            int i24 = (((i20 & 112) >> 4) & (-2)) >> 1;
                            iArr2[i24] = Math.max(iArr2[i24], baseline2);
                            iArr[i24] = Math.max(iArr[i24], measuredHeight - baseline2);
                        }
                        iMax6 = Math.max(iMax6, measuredHeight);
                        z12 = !z12 && ((ViewGroup.MarginLayoutParams) aVar).height == -1;
                        if (aVar.f984a <= 0.0f) {
                            if (!z7) {
                                i23 = measuredHeight;
                            }
                            iMax8 = Math.max(iMax8, i23);
                        } else {
                            int i25 = iMax8;
                            if (!z7) {
                                i23 = measuredHeight;
                            }
                            iMax7 = Math.max(iMax7, i23);
                            iMax8 = i25;
                        }
                        int i26 = i18;
                        iP = p(view, i26) + i26;
                        f7 = f9;
                        iP2 = iP + 1;
                        iArr3 = iArr;
                        z9 = z5;
                        z8 = z6;
                        i21 = 1073741824;
                    }
                } else {
                    if (((ViewGroup.MarginLayoutParams) aVar).width != 0 || f8 <= 0.0f) {
                        i17 = Integer.MIN_VALUE;
                    } else {
                        ((ViewGroup.MarginLayoutParams) aVar).width = -2;
                        i17 = 0;
                    }
                    i18 = iP2;
                    int i27 = i17;
                    z5 = z9;
                    z6 = z8;
                    w(viewS, i18, i6, f9 == 0.0f ? this.f974g : 0, i7, 0);
                    if (i27 != Integer.MIN_VALUE) {
                        ((ViewGroup.MarginLayoutParams) aVar).width = i27;
                    }
                    int measuredWidth = viewS.getMeasuredWidth();
                    if (z10) {
                        view = viewS;
                        iMax4 = this.f974g + ((ViewGroup.MarginLayoutParams) aVar).leftMargin + measuredWidth + ((ViewGroup.MarginLayoutParams) aVar).rightMargin + r(view);
                    } else {
                        view = viewS;
                        int i28 = this.f974g;
                        iMax4 = Math.max(i28, i28 + measuredWidth + ((ViewGroup.MarginLayoutParams) aVar).leftMargin + ((ViewGroup.MarginLayoutParams) aVar).rightMargin + r(view));
                    }
                    this.f974g = iMax4;
                    if (z5) {
                        iMax5 = Math.max(measuredWidth, iMax5);
                    }
                }
                i19 = 1073741824;
                if (mode2 == i19) {
                    z7 = false;
                    int i232 = ((ViewGroup.MarginLayoutParams) aVar).topMargin + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                    measuredHeight = view.getMeasuredHeight() + i232;
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    if (z6) {
                        i20 = aVar.f985b;
                        if (i20 < 0) {
                        }
                        int i242 = (((i20 & 112) >> 4) & (-2)) >> 1;
                        iArr2[i242] = Math.max(iArr2[i242], baseline2);
                        iArr[i242] = Math.max(iArr[i242], measuredHeight - baseline2);
                    }
                    iMax6 = Math.max(iMax6, measuredHeight);
                    if (z12) {
                        if (aVar.f984a <= 0.0f) {
                        }
                        int i262 = i18;
                        iP = p(view, i262) + i262;
                        f7 = f9;
                    }
                }
                iP2 = iP + 1;
                iArr3 = iArr;
                z9 = z5;
                z8 = z6;
                i21 = 1073741824;
            }
            iP = iP2;
            z5 = z9;
            z6 = z8;
            iP2 = iP + 1;
            iArr3 = iArr;
            z9 = z5;
            z8 = z6;
            i21 = 1073741824;
        }
        boolean z14 = z9;
        boolean z15 = z8;
        int i29 = iMax6;
        int i30 = iMax7;
        int i31 = iMax8;
        int i32 = iCombineMeasuredStates;
        if (this.f974g > 0 && t(virtualChildCount)) {
            this.f974g += this.f980m;
        }
        int i33 = iArr2[1];
        if (i33 == -1 && iArr2[0] == -1 && iArr2[2] == -1 && iArr2[3] == -1) {
            iMax = i29;
            i8 = i32;
        } else {
            i8 = i32;
            iMax = Math.max(i29, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(i33, iArr2[2]))) + Math.max(iArr[3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
        }
        if (z14 && (mode == Integer.MIN_VALUE || mode == 0)) {
            this.f974g = 0;
            int iP3 = 0;
            while (iP3 < virtualChildCount) {
                View viewS2 = s(iP3);
                if (viewS2 == null) {
                    this.f974g += y(iP3);
                } else if (viewS2.getVisibility() == 8) {
                    iP3 += p(viewS2, iP3);
                } else {
                    a aVar2 = (a) viewS2.getLayoutParams();
                    int i34 = this.f974g;
                    if (z10) {
                        this.f974g = i34 + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin + iMax5 + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin + r(viewS2);
                    } else {
                        i16 = iMax;
                        this.f974g = Math.max(i34, i34 + iMax5 + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin + r(viewS2));
                        iP3++;
                        iMax = i16;
                    }
                }
                i16 = iMax;
                iP3++;
                iMax = i16;
            }
        }
        int i35 = iMax;
        int paddingLeft = this.f974g + getPaddingLeft() + getPaddingRight();
        this.f974g = paddingLeft;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i6, 0);
        int i36 = (16777215 & iResolveSizeAndState) - this.f974g;
        if (z11 || (i36 != 0 && f7 > 0.0f)) {
            float f10 = this.f975h;
            if (f10 > 0.0f) {
                f7 = f10;
            }
            iArr2[3] = -1;
            iArr2[2] = -1;
            iArr2[1] = -1;
            iArr2[0] = -1;
            iArr[3] = -1;
            iArr[2] = -1;
            iArr[1] = -1;
            iArr[0] = -1;
            this.f974g = 0;
            int i37 = i30;
            int iCombineMeasuredStates2 = i8;
            int iMax9 = -1;
            int i38 = 0;
            while (i38 < virtualChildCount) {
                View viewS3 = s(i38);
                if (viewS3 == null || viewS3.getVisibility() == 8) {
                    i11 = i36;
                    i12 = virtualChildCount;
                } else {
                    a aVar3 = (a) viewS3.getLayoutParams();
                    float f11 = aVar3.f984a;
                    if (f11 > 0.0f) {
                        int measuredWidth2 = (int) ((i36 * f11) / f7);
                        float f12 = f7 - f11;
                        int i39 = i36 - measuredWidth2;
                        i12 = virtualChildCount;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) aVar3).topMargin + ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin, ((ViewGroup.MarginLayoutParams) aVar3).height);
                        if (((ViewGroup.MarginLayoutParams) aVar3).width == 0) {
                            i15 = 1073741824;
                            if (mode == 1073741824) {
                                if (measuredWidth2 <= 0) {
                                    measuredWidth2 = 0;
                                }
                                viewS3.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i15), childMeasureSpec);
                                iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, viewS3.getMeasuredState() & (-16777216));
                                f7 = f12;
                                i11 = i39;
                            }
                        } else {
                            i15 = 1073741824;
                        }
                        measuredWidth2 = viewS3.getMeasuredWidth() + measuredWidth2;
                        if (measuredWidth2 < 0) {
                        }
                        viewS3.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i15), childMeasureSpec);
                        iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, viewS3.getMeasuredState() & (-16777216));
                        f7 = f12;
                        i11 = i39;
                    } else {
                        i11 = i36;
                        i12 = virtualChildCount;
                    }
                    int i40 = this.f974g;
                    if (z10) {
                        this.f974g = i40 + viewS3.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) aVar3).leftMargin + ((ViewGroup.MarginLayoutParams) aVar3).rightMargin + r(viewS3);
                        f6 = f7;
                    } else {
                        f6 = f7;
                        this.f974g = Math.max(i40, viewS3.getMeasuredWidth() + i40 + ((ViewGroup.MarginLayoutParams) aVar3).leftMargin + ((ViewGroup.MarginLayoutParams) aVar3).rightMargin + r(viewS3));
                    }
                    boolean z16 = mode2 != 1073741824 && ((ViewGroup.MarginLayoutParams) aVar3).height == -1;
                    int i41 = ((ViewGroup.MarginLayoutParams) aVar3).topMargin + ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin;
                    int measuredHeight2 = viewS3.getMeasuredHeight() + i41;
                    iMax9 = Math.max(iMax9, measuredHeight2);
                    if (!z16) {
                        i41 = measuredHeight2;
                    }
                    int iMax10 = Math.max(i37, i41);
                    if (z12) {
                        i13 = -1;
                        boolean z17 = ((ViewGroup.MarginLayoutParams) aVar3).height == -1;
                        if (z15 && (baseline = viewS3.getBaseline()) != i13) {
                            i14 = aVar3.f985b;
                            if (i14 < 0) {
                                i14 = this.f973f;
                            }
                            int i42 = (((i14 & 112) >> 4) & (-2)) >> 1;
                            iArr2[i42] = Math.max(iArr2[i42], baseline);
                            iArr[i42] = Math.max(iArr[i42], measuredHeight2 - baseline);
                        }
                        z12 = z17;
                        i37 = iMax10;
                        f7 = f6;
                    } else {
                        i13 = -1;
                    }
                    if (z15) {
                        i14 = aVar3.f985b;
                        if (i14 < 0) {
                        }
                        int i422 = (((i14 & 112) >> 4) & (-2)) >> 1;
                        iArr2[i422] = Math.max(iArr2[i422], baseline);
                        iArr[i422] = Math.max(iArr[i422], measuredHeight2 - baseline);
                    }
                    z12 = z17;
                    i37 = iMax10;
                    f7 = f6;
                }
                i38++;
                i36 = i11;
                virtualChildCount = i12;
            }
            i9 = i7;
            i10 = virtualChildCount;
            this.f974g += getPaddingLeft() + getPaddingRight();
            int i43 = iArr2[1];
            iMax2 = (i43 == -1 && iArr2[0] == -1 && iArr2[2] == -1 && iArr2[3] == -1) ? iMax9 : Math.max(iMax9, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(i43, iArr2[2]))) + Math.max(iArr[3], Math.max(iArr[0], Math.max(iArr[1], iArr[2]))));
            iMax3 = i37;
            i8 = iCombineMeasuredStates2;
        } else {
            iMax3 = Math.max(i30, i31);
            if (z14 && mode != 1073741824) {
                for (int i44 = 0; i44 < virtualChildCount; i44++) {
                    View viewS4 = s(i44);
                    if (viewS4 != null && viewS4.getVisibility() != 8 && ((a) viewS4.getLayoutParams()).f984a > 0.0f) {
                        viewS4.measure(View.MeasureSpec.makeMeasureSpec(iMax5, 1073741824), View.MeasureSpec.makeMeasureSpec(viewS4.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i9 = i7;
            i10 = virtualChildCount;
            iMax2 = i35;
        }
        if (z12 || mode2 == 1073741824) {
            iMax3 = iMax2;
        }
        setMeasuredDimension(iResolveSizeAndState | (i8 & (-16777216)), View.resolveSizeAndState(Math.max(iMax3 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i9, i8 << 16));
        if (z13) {
            k(i10, i6);
        }
    }

    int y(int i6) {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x02db A[PHI: r10
      0x02db: PHI (r10v21 int) = (r10v19 int), (r10v22 int) binds: [B:135:0x02d9, B:131:0x02ce] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0326  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void z(int i6, int i7) {
        int i8;
        int iCombineMeasuredStates;
        int i9;
        int iMax;
        int i10;
        int i11;
        int i12;
        boolean z5;
        int i13;
        int iMax2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        View view;
        int iMax3;
        boolean z6;
        int iMax4;
        this.f974g = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int i22 = this.f970c;
        boolean z7 = this.f976i;
        float f6 = 0.0f;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int iMax5 = 0;
        int i26 = 0;
        int iP = 0;
        boolean z8 = false;
        boolean z9 = true;
        boolean z10 = false;
        while (true) {
            int i27 = 8;
            int i28 = iMax5;
            if (iP >= virtualChildCount) {
                int i29 = i23;
                int i30 = i25;
                int i31 = i26;
                int i32 = virtualChildCount;
                int i33 = mode2;
                int iMax6 = i24;
                if (this.f974g > 0) {
                    i8 = i32;
                    if (t(i8)) {
                        this.f974g += this.f981n;
                    }
                } else {
                    i8 = i32;
                }
                if (z7 && (i33 == Integer.MIN_VALUE || i33 == 0)) {
                    this.f974g = 0;
                    int iP2 = 0;
                    while (iP2 < i8) {
                        View viewS = s(iP2);
                        if (viewS == null) {
                            iMax2 = this.f974g + y(iP2);
                        } else if (viewS.getVisibility() == i27) {
                            iP2 += p(viewS, iP2);
                            iP2++;
                            i27 = 8;
                        } else {
                            a aVar = (a) viewS.getLayoutParams();
                            int i34 = this.f974g;
                            iMax2 = Math.max(i34, i34 + i30 + ((ViewGroup.MarginLayoutParams) aVar).topMargin + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin + r(viewS));
                        }
                        this.f974g = iMax2;
                        iP2++;
                        i27 = 8;
                    }
                }
                int paddingTop = this.f974g + getPaddingTop() + getPaddingBottom();
                this.f974g = paddingTop;
                int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i7, 0);
                int i35 = (16777215 & iResolveSizeAndState) - this.f974g;
                if (z8 || (i35 != 0 && f6 > 0.0f)) {
                    float f7 = this.f975h;
                    if (f7 > 0.0f) {
                        f6 = f7;
                    }
                    this.f974g = 0;
                    int i36 = i35;
                    int i37 = i31;
                    iCombineMeasuredStates = i29;
                    int i38 = 0;
                    while (i38 < i8) {
                        View viewS2 = s(i38);
                        if (viewS2.getVisibility() == 8) {
                            i10 = i36;
                        } else {
                            a aVar2 = (a) viewS2.getLayoutParams();
                            float f8 = aVar2.f984a;
                            if (f8 > 0.0f) {
                                int measuredHeight = (int) ((i36 * f8) / f6);
                                float f9 = f6 - f8;
                                i10 = i36 - measuredHeight;
                                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin, ((ViewGroup.MarginLayoutParams) aVar2).width);
                                if (((ViewGroup.MarginLayoutParams) aVar2).height == 0) {
                                    i13 = 1073741824;
                                    if (i33 == 1073741824) {
                                        if (measuredHeight <= 0) {
                                            measuredHeight = 0;
                                        }
                                        viewS2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, i13));
                                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewS2.getMeasuredState() & (-256));
                                        f6 = f9;
                                    }
                                } else {
                                    i13 = 1073741824;
                                }
                                measuredHeight = viewS2.getMeasuredHeight() + measuredHeight;
                                if (measuredHeight < 0) {
                                }
                                viewS2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, i13));
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewS2.getMeasuredState() & (-256));
                                f6 = f9;
                            } else {
                                i10 = i36;
                            }
                            int i39 = ((ViewGroup.MarginLayoutParams) aVar2).leftMargin + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin;
                            int measuredWidth = viewS2.getMeasuredWidth() + i39;
                            iMax6 = Math.max(iMax6, measuredWidth);
                            float f10 = f6;
                            if (mode != 1073741824) {
                                i11 = iCombineMeasuredStates;
                                i12 = -1;
                                z5 = ((ViewGroup.MarginLayoutParams) aVar2).width == -1;
                                if (!z5) {
                                    i39 = measuredWidth;
                                }
                                int iMax7 = Math.max(i37, i39);
                                boolean z11 = !z9 && ((ViewGroup.MarginLayoutParams) aVar2).width == i12;
                                int i40 = this.f974g;
                                this.f974g = Math.max(i40, viewS2.getMeasuredHeight() + i40 + ((ViewGroup.MarginLayoutParams) aVar2).topMargin + ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin + r(viewS2));
                                z9 = z11;
                                iCombineMeasuredStates = i11;
                                i37 = iMax7;
                                f6 = f10;
                            } else {
                                i11 = iCombineMeasuredStates;
                                i12 = -1;
                            }
                            if (!z5) {
                            }
                            int iMax72 = Math.max(i37, i39);
                            if (z9) {
                                int i402 = this.f974g;
                                this.f974g = Math.max(i402, viewS2.getMeasuredHeight() + i402 + ((ViewGroup.MarginLayoutParams) aVar2).topMargin + ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin + r(viewS2));
                                z9 = z11;
                                iCombineMeasuredStates = i11;
                                i37 = iMax72;
                                f6 = f10;
                            }
                        }
                        i38++;
                        i36 = i10;
                    }
                    i9 = i6;
                    this.f974g += getPaddingTop() + getPaddingBottom();
                    iMax = i37;
                } else {
                    iMax = Math.max(i31, i28);
                    if (z7 && i33 != 1073741824) {
                        for (int i41 = 0; i41 < i8; i41++) {
                            View viewS3 = s(i41);
                            if (viewS3 != null && viewS3.getVisibility() != 8 && ((a) viewS3.getLayoutParams()).f984a > 0.0f) {
                                viewS3.measure(View.MeasureSpec.makeMeasureSpec(viewS3.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i30, 1073741824));
                            }
                        }
                    }
                    i9 = i6;
                    iCombineMeasuredStates = i29;
                }
                if (z9 || mode == 1073741824) {
                    iMax = iMax6;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i9, iCombineMeasuredStates), iResolveSizeAndState);
                if (z10) {
                    l(i8, i7);
                    return;
                }
                return;
            }
            View viewS4 = s(iP);
            if (viewS4 == null) {
                this.f974g += y(iP);
                i17 = virtualChildCount;
                i18 = mode2;
                iMax5 = i28;
            } else {
                int i42 = i23;
                if (viewS4.getVisibility() == 8) {
                    iP += p(viewS4, iP);
                    i17 = virtualChildCount;
                    iMax5 = i28;
                    i23 = i42;
                    i18 = mode2;
                } else {
                    if (t(iP)) {
                        this.f974g += this.f981n;
                    }
                    a aVar3 = (a) viewS4.getLayoutParams();
                    float f11 = aVar3.f984a;
                    float f12 = f6 + f11;
                    if (mode2 == 1073741824 && ((ViewGroup.MarginLayoutParams) aVar3).height == 0 && f11 > 0.0f) {
                        int i43 = this.f974g;
                        this.f974g = Math.max(i43, ((ViewGroup.MarginLayoutParams) aVar3).topMargin + i43 + ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin);
                        iMax3 = i25;
                        view = viewS4;
                        i20 = i26;
                        i15 = i42;
                        i16 = i24;
                        z8 = true;
                        i17 = virtualChildCount;
                        i18 = mode2;
                        i19 = i28;
                        i21 = iP;
                    } else {
                        int i44 = i24;
                        if (((ViewGroup.MarginLayoutParams) aVar3).height != 0 || f11 <= 0.0f) {
                            i14 = Integer.MIN_VALUE;
                        } else {
                            ((ViewGroup.MarginLayoutParams) aVar3).height = -2;
                            i14 = 0;
                        }
                        i15 = i42;
                        int i45 = i14;
                        i16 = i44;
                        int i46 = i25;
                        i17 = virtualChildCount;
                        i18 = mode2;
                        i19 = i28;
                        i20 = i26;
                        i21 = iP;
                        w(viewS4, iP, i6, 0, i7, f12 == 0.0f ? this.f974g : 0);
                        if (i45 != Integer.MIN_VALUE) {
                            ((ViewGroup.MarginLayoutParams) aVar3).height = i45;
                        }
                        int measuredHeight2 = viewS4.getMeasuredHeight();
                        int i47 = this.f974g;
                        view = viewS4;
                        this.f974g = Math.max(i47, i47 + measuredHeight2 + ((ViewGroup.MarginLayoutParams) aVar3).topMargin + ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin + r(view));
                        iMax3 = z7 ? Math.max(measuredHeight2, i46) : i46;
                    }
                    if (i22 >= 0 && i22 == i21 + 1) {
                        this.f971d = this.f974g;
                    }
                    if (i21 < i22 && aVar3.f984a > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    if (mode == 1073741824 || ((ViewGroup.MarginLayoutParams) aVar3).width != -1) {
                        z6 = false;
                    } else {
                        z6 = true;
                        z10 = true;
                    }
                    int i48 = ((ViewGroup.MarginLayoutParams) aVar3).leftMargin + ((ViewGroup.MarginLayoutParams) aVar3).rightMargin;
                    int measuredWidth2 = view.getMeasuredWidth() + i48;
                    int iMax8 = Math.max(i16, measuredWidth2);
                    int iCombineMeasuredStates2 = View.combineMeasuredStates(i15, view.getMeasuredState());
                    z9 = z9 && ((ViewGroup.MarginLayoutParams) aVar3).width == -1;
                    if (aVar3.f984a > 0.0f) {
                        if (!z6) {
                            i48 = measuredWidth2;
                        }
                        iMax5 = Math.max(i19, i48);
                        iMax4 = i20;
                    } else {
                        if (!z6) {
                            i48 = measuredWidth2;
                        }
                        iMax4 = Math.max(i20, i48);
                        iMax5 = i19;
                    }
                    int iP3 = p(view, i21) + i21;
                    i25 = iMax3;
                    f6 = f12;
                    i26 = iMax4;
                    i23 = iCombineMeasuredStates2;
                    iP = iP3;
                    i24 = iMax8;
                }
            }
            iP++;
            mode2 = i18;
            virtualChildCount = i17;
        }
    }

    public j1(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f969b = true;
        this.f970c = -1;
        this.f971d = 0;
        this.f973f = 8388659;
        int[] iArr = b.j.f2847b1;
        c2 c2VarV = c2.v(context, attributeSet, iArr, i6, 0);
        e0.b0.j0(this, context, iArr, attributeSet, c2VarV.r(), i6, 0);
        int iK = c2VarV.k(b.j.f2857d1, -1);
        if (iK >= 0) {
            setOrientation(iK);
        }
        int iK2 = c2VarV.k(b.j.f2852c1, -1);
        if (iK2 >= 0) {
            setGravity(iK2);
        }
        boolean zA = c2VarV.a(b.j.f2862e1, true);
        if (!zA) {
            setBaselineAligned(zA);
        }
        this.f975h = c2VarV.i(b.j.f2872g1, -1.0f);
        this.f970c = c2VarV.k(b.j.f2867f1, -1);
        this.f976i = c2VarV.a(b.j.f2887j1, false);
        setDividerDrawable(c2VarV.g(b.j.f2877h1));
        this.f982o = c2VarV.k(b.j.f2892k1, 0);
        this.f983p = c2VarV.f(b.j.f2882i1, 0);
        c2VarV.w();
    }
}
