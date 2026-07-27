package com.bytedance.adsdk.ugeno.viewpager;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import com.bytedance.sdk.component.utils.vl;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ViewPager extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f8063a;
    private final ArrayList<xt> ae;
    private int av;
    private m az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f8064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8065c;
    private boolean ch;
    com.bytedance.adsdk.ugeno.viewpager.xt cw;
    private boolean e;
    private float ed;
    private int f;
    private up ff;
    private final Rect g;
    private int gq;
    private VelocityTracker gx;
    private int h;
    private boolean hh;
    private EdgeEffect hl;
    private Drawable i;
    private int j;
    private Scroller jy;
    private List<Object> k;
    private ArrayList<View> kc;
    private float kt;
    private boolean l;
    private int la;
    private int mi;
    private int n;
    private int nd;
    private int ol;
    private int oq;
    private boolean p;
    private boolean q;
    private int qb;
    private Parcelable qv;
    int r;
    private int rh;
    private float rn;
    private final Runnable rr;
    private int ry;
    private boolean s;
    private r sm;
    private int st;
    private float tj;
    private final xt tl;
    private float uf;
    private int v;
    private ClassLoader vl;
    private int w;
    private float wq;
    private boolean ws;
    private boolean x;
    private r xq;
    private List<r> ya;
    private EdgeEffect z;
    private int zz;
    static final int[] xt = {R.attr.layout_gravity};
    private static final Comparator<xt> up = new Comparator<xt>() { // from class: com.bytedance.adsdk.ugeno.viewpager.ViewPager.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public int compare(xt xtVar, xt xtVar2) {
            return xtVar.xt - xtVar2.xt;
        }
    };
    private static final Interpolator m = new Interpolator() { // from class: com.bytedance.adsdk.ugeno.viewpager.ViewPager.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    private static final tl aq = new tl();

    public static class ae extends com.bytedance.adsdk.ugeno.viewpager.j {
        public static final Parcelable.Creator<ae> CREATOR = new Parcelable.ClassLoaderCreator<ae>() { // from class: com.bytedance.adsdk.ugeno.viewpager.ViewPager.ae.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public ae createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new ae(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public ae createFromParcel(Parcel parcel) {
                return new ae(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public ae[] newArray(int i) {
                return new ae[i];
            }
        };
        Parcelable cw;
        ClassLoader r;
        int xt;

        public ae(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.xt + "}";
        }

        @Override // com.bytedance.adsdk.ugeno.viewpager.j, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.xt);
            parcel.writeParcelable(this.cw, i);
        }

        ae(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.xt = parcel.readInt();
            this.cw = parcel.readParcelable(classLoader);
            this.r = classLoader;
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface j {
    }

    private class m extends DataSetObserver {
        m() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.xt();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.xt();
        }
    }

    public interface r {
        void g(int i);

        void j(int i, float f, int i2);

        void tl(int i);
    }

    static class tl implements Comparator<View> {
        tl() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            cw cwVar = (cw) view.getLayoutParams();
            cw cwVar2 = (cw) view2.getLayoutParams();
            boolean z = cwVar.j;
            return z != cwVar2.j ? z ? 1 : -1 : cwVar.up - cwVar2.up;
        }
    }

    public interface up {
        void j(View view, float f);
    }

    static class xt {
        boolean cw;
        Object j;
        float r;
        float up;
        int xt;

        xt() {
        }
    }

    public ViewPager(Context context) {
        super(context);
        this.ae = new ArrayList<>();
        this.tl = new xt();
        this.g = new Rect();
        this.oq = -1;
        this.qv = null;
        this.vl = null;
        this.kt = -3.4028235E38f;
        this.tj = Float.MAX_VALUE;
        this.f8063a = 1;
        this.f8065c = -1;
        this.f8064b = true;
        this.e = false;
        this.rr = new Runnable() { // from class: com.bytedance.adsdk.ugeno.viewpager.ViewPager.3
            @Override // java.lang.Runnable
            public void run() {
                ViewPager.this.setScrollState(0);
                ViewPager.this.cw();
            }
        };
        this.st = 0;
        j();
    }

    private void ae() {
        if (this.zz != 0) {
            ArrayList<View> arrayList = this.kc;
            if (arrayList == null) {
                this.kc = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.kc.add(getChildAt(i));
            }
            Collections.sort(this.kc, aq);
        }
    }

    private xt g() {
        int i;
        int clientWidth = getClientWidth();
        float f = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f2 = clientWidth > 0 ? this.av / clientWidth : 0.0f;
        xt xtVar = null;
        float f3 = 0.0f;
        int i2 = -1;
        int i3 = 0;
        boolean z = true;
        while (i3 < this.ae.size()) {
            xt xtVar2 = this.ae.get(i3);
            if (!z && xtVar2.xt != (i = i2 + 1)) {
                xtVar2 = this.tl;
                xtVar2.up = f + f3 + f2;
                xtVar2.xt = i;
                xtVar2.r = this.cw.j(i);
                i3--;
            }
            xt xtVar3 = xtVar2;
            f = xtVar3.up;
            float f4 = xtVar3.r + f + f2;
            if (!z && scrollX < f) {
                return xtVar;
            }
            if (scrollX < f4 || i3 == this.ae.size() - 1) {
                return xtVar3;
            }
            int i4 = xtVar3.xt;
            float f5 = xtVar3.r;
            i3++;
            z = false;
            i2 = i4;
            f3 = f5;
            xtVar = xtVar3;
        }
        return xtVar;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void m() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((cw) getChildAt(i).getLayoutParams()).j) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    private void oq() {
        this.l = false;
        this.p = false;
        VelocityTracker velocityTracker = this.gx;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.gx = null;
        }
    }

    private boolean r(int i) {
        if (this.ae.size() == 0) {
            if (this.f8064b) {
                return false;
            }
            this.q = false;
            j(0, 0.0f, 0);
            if (this.q) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        xt xtVarG = g();
        int clientWidth = getClientWidth();
        int i2 = this.av;
        int i3 = clientWidth + i2;
        float f = clientWidth;
        int i4 = xtVarG.xt;
        float f2 = ((i / f) - xtVarG.up) / (xtVarG.r + (i2 / f));
        this.q = false;
        j(i4, f2, (int) (i3 * f2));
        if (this.q) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.ch != z) {
            this.ch = z;
        }
    }

    private boolean tl() {
        this.f8065c = -1;
        oq();
        this.z.onRelease();
        this.hl.onRelease();
        return this.z.isFinished() || this.hl.isFinished();
    }

    private void up(int i) {
        r rVar = this.sm;
        if (rVar != null) {
            rVar.tl(i);
        }
        List<r> list = this.ya;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                r rVar2 = this.ya.get(i2);
                if (rVar2 != null) {
                    rVar2.tl(i);
                }
            }
        }
        r rVar3 = this.xq;
        if (rVar3 != null) {
            rVar3.tl(i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        xt xtVarJ;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (xtVarJ = j(childAt)) != null && xtVarJ.xt == this.r) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        xt xtVarJ;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (xtVarJ = j(childAt)) != null && xtVarJ.xt == this.r) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        cw cwVar = (cw) layoutParams;
        boolean zCw = cwVar.j | cw(view);
        cwVar.j = zCw;
        if (!this.x) {
            super.addView(view, i, layoutParams);
        } else {
            if (zCw) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            cwVar.r = true;
            addViewInLayout(view, i, layoutParams);
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.cw == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.kt)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.tj));
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof cw) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.ws = true;
        if (this.jy.isFinished() || !this.jy.computeScrollOffset()) {
            j(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.jy.getCurrX();
        int currY = this.jy.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!r(currX)) {
                this.jy.abortAnimation();
                scrollTo(0, currY);
            }
        }
        postInvalidateOnAnimation();
    }

    void cw() {
        j(this.r);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || j(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        xt xtVarJ;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (xtVarJ = j(childAt)) != null && xtVarJ.xt == this.r && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        com.bytedance.adsdk.ugeno.viewpager.xt xtVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (xtVar = this.cw) != null && xtVar.j() > 1)) {
            if (!this.z.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.kt * width);
                this.z.setSize(height, width);
                zDraw = false | this.z.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.hl.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.tj + 1.0f)) * width2);
                this.hl.setSize(height2, width2);
                zDraw |= this.hl.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.z.finish();
            this.hl.finish();
        }
        if (zDraw) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.i;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new cw();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public com.bytedance.adsdk.ugeno.viewpager.xt getAdapter() {
        return this.cw;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        if (this.zz == 2) {
            i2 = (i - 1) - i2;
        }
        return ((cw) this.kc.get(i2).getLayoutParams()).m;
    }

    public int getCurrentItem() {
        return this.r;
    }

    public int getOffscreenPageLimit() {
        return this.f8063a;
    }

    public int getPageMargin() {
        return this.av;
    }

    void j() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.jy = new Scroller(context, m);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.gq = viewConfiguration.getScaledPagingTouchSlop();
        this.n = (int) (400.0f * f);
        this.nd = viewConfiguration.getScaledMaximumFlingVelocity();
        this.z = new EdgeEffect(context);
        this.hl = new EdgeEffect(context);
        this.rh = (int) (25.0f * f);
        this.ol = (int) (2.0f * f);
        this.h = (int) (f * 16.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f8064b = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.rr);
        Scroller scroller = this.jy;
        if (scroller != null && !scroller.isFinished()) {
            this.jy.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int i;
        float f;
        float f2;
        super.onDraw(canvas);
        if (this.av <= 0 || this.i == null || this.ae.size() <= 0 || this.cw == null) {
            return;
        }
        int scrollX = getScrollX();
        float width = getWidth();
        float f3 = this.av / width;
        int i2 = 0;
        xt xtVar = this.ae.get(0);
        float f4 = xtVar.up;
        int size = this.ae.size();
        int i3 = xtVar.xt;
        int i4 = this.ae.get(size - 1).xt;
        while (i3 < i4) {
            while (true) {
                i = xtVar.xt;
                if (i3 <= i || i2 >= size) {
                    break;
                }
                i2++;
                xtVar = this.ae.get(i2);
            }
            if (i3 == i) {
                float f5 = xtVar.up;
                float f6 = xtVar.r;
                f = (f5 + f6) * width;
                f4 = f5 + f6 + f3;
            } else {
                float fJ = this.cw.j(i3);
                f = (f4 + fJ) * width;
                f4 += fJ + f3;
            }
            if (this.av + f > scrollX) {
                f2 = f3;
                this.i.setBounds(Math.round(f), this.w, Math.round(this.av + f), this.mi);
                this.i.draw(canvas);
            } else {
                f2 = f3;
            }
            if (f > scrollX + r2) {
                return;
            }
            i3++;
            f3 = f2;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iFindPointerIndex;
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            tl();
            return false;
        }
        if (action != 0) {
            if (this.l) {
                return true;
            }
            if (this.p) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.uf = x;
            this.rn = x;
            float y = motionEvent.getY();
            this.ed = y;
            this.wq = y;
            this.f8065c = motionEvent.getPointerId(0);
            this.p = false;
            this.ws = true;
            this.jy.computeScrollOffset();
            if (this.st != 2 || Math.abs(this.jy.getFinalX() - this.jy.getCurrX()) <= this.ol) {
                j(false);
                this.l = false;
            } else {
                this.jy.abortAnimation();
                this.s = false;
                cw();
                this.l = true;
                cw(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.f8065c;
            if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) != -1) {
                float x2 = motionEvent.getX(iFindPointerIndex);
                float f = x2 - this.rn;
                float fAbs = Math.abs(f);
                float y2 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y2 - this.ed);
                if (f != 0.0f && !j(this.rn, f) && j(this, false, (int) f, (int) x2, (int) y2)) {
                    this.rn = x2;
                    this.wq = y2;
                    this.p = true;
                    return false;
                }
                int i2 = this.gq;
                if (fAbs > i2 && fAbs * 0.5f > fAbs2) {
                    this.l = true;
                    cw(true);
                    setScrollState(1);
                    this.rn = f > 0.0f ? this.uf + this.gq : this.uf - this.gq;
                    this.wq = y2;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i2) {
                    this.p = true;
                }
                if (this.l && xt(x2)) {
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            j(motionEvent);
        }
        if (this.gx == null) {
            this.gx = VelocityTracker.obtain();
        }
        this.gx.addMovement(motionEvent);
        return this.l;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.viewpager.ViewPager.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.viewpager.ViewPager.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        xt xtVarJ;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = childCount;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (xtVarJ = j(childAt)) != null && xtVarJ.xt == this.r && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i4;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ae)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ae aeVar = (ae) parcelable;
        super.onRestoreInstanceState(aeVar.j());
        if (this.cw != null) {
            j(aeVar.xt, false, true);
            return;
        }
        this.oq = aeVar.xt;
        this.qv = aeVar.cw;
        this.vl = aeVar.r;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        ae aeVar = new ae(super.onSaveInstanceState());
        aeVar.xt = this.r;
        com.bytedance.adsdk.ugeno.viewpager.xt xtVar = this.cw;
        if (xtVar != null) {
            aeVar.cw = xtVar.xt();
        }
        return aeVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.av;
            j(i, i3, i5, i5);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        com.bytedance.adsdk.ugeno.viewpager.xt xtVar;
        int iFindPointerIndex;
        if (this.hh) {
            return true;
        }
        boolean zTl = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (xtVar = this.cw) == null || xtVar.j() == 0) {
            return false;
        }
        if (this.gx == null) {
            this.gx = VelocityTracker.obtain();
        }
        this.gx.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.jy.abortAnimation();
            this.s = false;
            cw();
            float x = motionEvent.getX();
            this.uf = x;
            this.rn = x;
            float y = motionEvent.getY();
            this.ed = y;
            this.wq = y;
            this.f8065c = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        if (actionIndex != -1) {
                            this.rn = motionEvent.getX(actionIndex);
                            this.f8065c = motionEvent.getPointerId(actionIndex);
                        }
                    } else if (action == 6) {
                        j(motionEvent);
                        int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f8065c);
                        if (iFindPointerIndex2 != -1) {
                            this.rn = motionEvent.getX(iFindPointerIndex2);
                        }
                    }
                } else if (this.l) {
                    j(this.r, true, 0, false);
                    zTl = tl();
                }
            } else if (!this.l) {
                int iFindPointerIndex3 = motionEvent.findPointerIndex(this.f8065c);
                if (iFindPointerIndex3 == -1) {
                    zTl = tl();
                } else {
                    float x2 = motionEvent.getX(iFindPointerIndex3);
                    float fAbs = Math.abs(x2 - this.rn);
                    float y2 = motionEvent.getY(iFindPointerIndex3);
                    float fAbs2 = Math.abs(y2 - this.wq);
                    if (fAbs > this.gq && fAbs > fAbs2) {
                        this.l = true;
                        cw(true);
                        float f = this.uf;
                        this.rn = x2 - f > 0.0f ? f + this.gq : f - this.gq;
                        this.wq = y2;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.l) {
                        zTl = false | xt(motionEvent.getX(iFindPointerIndex));
                    }
                }
            } else if (this.l && (iFindPointerIndex = motionEvent.findPointerIndex(this.f8065c)) != -1) {
                zTl = false | xt(motionEvent.getX(iFindPointerIndex));
            }
        } else if (this.l) {
            VelocityTracker velocityTracker = this.gx;
            velocityTracker.computeCurrentVelocity(1000, this.nd);
            int xVelocity = (int) velocityTracker.getXVelocity(this.f8065c);
            this.s = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            xt xtVarG = g();
            float f2 = clientWidth;
            int i = xtVarG.xt;
            float f3 = ((scrollX / f2) - xtVarG.up) / (xtVarG.r + (this.av / f2));
            int iFindPointerIndex4 = motionEvent.findPointerIndex(this.f8065c);
            if (iFindPointerIndex4 != -1) {
                j(j(i, f3, xVelocity, (int) (motionEvent.getX(iFindPointerIndex4) - this.uf)), true, true, xVelocity);
                zTl = tl();
            }
        }
        if (zTl) {
            postInvalidateOnAnimation();
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.x) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(com.bytedance.adsdk.ugeno.viewpager.xt xtVar) {
        com.bytedance.adsdk.ugeno.viewpager.xt xtVar2 = this.cw;
        if (xtVar2 != null) {
            xtVar2.j((DataSetObserver) null);
            for (int i = 0; i < this.ae.size(); i++) {
                xt xtVar3 = this.ae.get(i);
                this.cw.j((ViewGroup) this, xtVar3.xt, xtVar3.j);
            }
            this.ae.clear();
            m();
            this.r = 0;
            scrollTo(0, 0);
        }
        this.cw = xtVar;
        this.j = 0;
        if (xtVar != null) {
            if (this.az == null) {
                this.az = new m();
            }
            this.cw.j((DataSetObserver) this.az);
            this.s = false;
            boolean z = this.f8064b;
            this.f8064b = true;
            this.j = this.cw.j();
            int i2 = this.oq;
            if (i2 >= 0) {
                j(i2, false, true);
                this.oq = -1;
                this.qv = null;
                this.vl = null;
            } else if (z) {
                requestLayout();
            } else {
                cw();
            }
        }
        List<Object> list = this.k;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.k.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.k.get(i3);
        }
    }

    public void setCurrentItem(int i) {
        this.s = false;
        j(i, !this.f8064b, false);
    }

    public void setOffscreenPageLimit(int i) {
        if (i <= 0) {
            vl.xt("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.f8063a) {
            this.f8063a = i;
            cw();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(r rVar) {
        this.sm = rVar;
    }

    public void setPageMargin(int i) {
        int i2 = this.av;
        this.av = i;
        int width = getWidth();
        j(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.i = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    void setScrollState(int i) {
        if (this.st == i) {
            return;
        }
        this.st = i;
        if (this.ff != null) {
            xt(i != 0);
        }
        m(i);
    }

    public void setScroller(Scroller scroller) {
        this.jy = scroller;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.i;
    }

    void xt() {
        int iJ = this.cw.j();
        this.j = iJ;
        boolean z = this.ae.size() < (this.f8063a * 2) + 1 && this.ae.size() < iJ;
        int iMax = this.r;
        int i = 0;
        while (i < this.ae.size()) {
            xt xtVar = this.ae.get(i);
            int iJ2 = this.cw.j(xtVar.j);
            if (iJ2 != -1) {
                if (iJ2 == -2) {
                    this.ae.remove(i);
                    i--;
                    this.cw.j((ViewGroup) this, xtVar.xt, xtVar.j);
                    int i2 = this.r;
                    if (i2 == xtVar.xt) {
                        iMax = Math.max(0, Math.min(i2, iJ - 1));
                    }
                } else {
                    int i3 = xtVar.xt;
                    if (i3 != iJ2) {
                        if (i3 == this.r) {
                            iMax = iJ2;
                        }
                        xtVar.xt = iJ2;
                    }
                }
                z = true;
            }
            i++;
        }
        Collections.sort(this.ae, up);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                cw cwVar = (cw) getChildAt(i4).getLayoutParams();
                if (!cwVar.j) {
                    cwVar.cw = 0.0f;
                }
            }
            j(iMax, false, true);
            requestLayout();
        }
    }

    public static class cw extends ViewGroup.LayoutParams {
        float cw;
        public boolean j;
        int m;
        boolean r;
        int up;
        public int xt;

        public cw() {
            super(-1, -1);
            this.cw = 0.0f;
        }

        public cw(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.cw = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.xt);
            this.xt = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private static boolean cw(View view) {
        return view.getClass().getAnnotation(j.class) != null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new cw(getContext(), attributeSet);
    }

    private void cw(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }

    private void m(int i) {
        r rVar = this.sm;
        if (rVar != null) {
            rVar.g(i);
        }
        List<r> list = this.ya;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                r rVar2 = this.ya.get(i2);
                if (rVar2 != null) {
                    rVar2.g(i);
                }
            }
        }
        r rVar3 = this.xq;
        if (rVar3 != null) {
            rVar3.g(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean cw(int r7) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.viewpager.ViewPager.cw(int):boolean");
    }

    boolean up() {
        com.bytedance.adsdk.ugeno.viewpager.xt xtVar = this.cw;
        if (xtVar == null || this.r >= xtVar.j() - 1) {
            return false;
        }
        j(this.r + 1, true);
        return true;
    }

    public void j(int i, boolean z) {
        this.s = false;
        j(i, z, false);
    }

    boolean r() {
        int i = this.r;
        if (i <= 0) {
            return false;
        }
        j(i - 1, true);
        return true;
    }

    void j(int i, boolean z, boolean z2) {
        j(i, z, z2, 0);
    }

    void j(int i, boolean z, boolean z2, int i2) {
        com.bytedance.adsdk.ugeno.viewpager.xt xtVar = this.cw;
        if (xtVar != null && xtVar.j() > 0) {
            if (!z2 && this.r == i && this.ae.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            if (i < 0) {
                i = 0;
            } else if (i >= this.cw.j()) {
                i = this.cw.j() - 1;
            }
            int i3 = this.f8063a;
            int i4 = this.r;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.ae.size(); i5++) {
                    this.ae.get(i5).cw = true;
                }
            }
            boolean z3 = this.r != i;
            if (this.f8064b) {
                this.r = i;
                if (z3) {
                    up(i);
                }
                requestLayout();
                return;
            }
            j(i);
            j(i, z, i2, z3);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    xt xt(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent != this) {
                if (parent == null || !(parent instanceof View)) {
                    return null;
                }
                view = (View) parent;
            } else {
                return j(view);
            }
        }
    }

    xt xt(int i) {
        for (int i2 = 0; i2 < this.ae.size(); i2++) {
            xt xtVar = this.ae.get(i2);
            if (xtVar.xt == i) {
                return xtVar;
            }
        }
        return null;
    }

    private void xt(int i, float f, int i2) {
        r rVar = this.sm;
        if (rVar != null) {
            rVar.j(i, f, i2);
        }
        List<r> list = this.ya;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                r rVar2 = this.ya.get(i3);
                if (rVar2 != null) {
                    rVar2.j(i, f, i2);
                }
            }
        }
        r rVar3 = this.xq;
        if (rVar3 != null) {
            rVar3.j(i, f, i2);
        }
    }

    private void j(int i, boolean z, int i2, boolean z2) {
        xt xtVarXt = xt(i);
        int clientWidth = xtVarXt != null ? (int) (getClientWidth() * Math.max(this.kt, Math.min(xtVarXt.up, this.tj))) : 0;
        if (z) {
            j(clientWidth, 0, i2);
            if (z2) {
                up(i);
                return;
            }
            return;
        }
        if (z2) {
            up(i);
        }
        j(false);
        scrollTo(clientWidth, 0);
        r(clientWidth);
    }

    private void xt(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setLayerType(z ? this.ry : 0, null);
        }
    }

    private boolean xt(float f) {
        boolean z;
        boolean z2;
        float f2 = this.rn - f;
        this.rn = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.kt * clientWidth;
        float f4 = this.tj * clientWidth;
        boolean z3 = false;
        xt xtVar = this.ae.get(0);
        ArrayList<xt> arrayList = this.ae;
        xt xtVar2 = arrayList.get(arrayList.size() - 1);
        if (xtVar.xt != 0) {
            f3 = xtVar.up * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (xtVar2.xt != this.cw.j() - 1) {
            f4 = xtVar2.up * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.z.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.hl.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.rn += scrollX - i;
        scrollTo(i, getScrollY());
        r(i);
        return z3;
    }

    public void j(r rVar) {
        if (this.ya == null) {
            this.ya = new ArrayList();
        }
        this.ya.add(rVar);
    }

    public void j(boolean z, up upVar) {
        j(z, upVar, 2);
    }

    public void j(boolean z, up upVar, int i) {
        boolean z2 = upVar != null;
        boolean z3 = z2 != (this.ff != null);
        this.ff = upVar;
        setChildrenDrawingOrderEnabled(z2);
        if (z2) {
            this.zz = z ? 2 : 1;
            this.ry = i;
        } else {
            this.zz = 0;
        }
        if (z3) {
            cw();
        }
    }

    float j(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    void j(int i, int i2, int i3) {
        int scrollX;
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.jy;
        if ((scroller == null || scroller.isFinished()) ? false : true) {
            scrollX = this.ws ? this.jy.getCurrX() : this.jy.getStartX();
            this.jy.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            scrollX = getScrollX();
        }
        int i4 = scrollX;
        int scrollY = getScrollY();
        int i5 = i - i4;
        int i6 = i2 - scrollY;
        if (i5 == 0 && i6 == 0) {
            j(false);
            cw();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i7 = clientWidth / 2;
        float f = clientWidth;
        float f2 = i7;
        float fJ = f2 + (j(Math.min(1.0f, (Math.abs(i5) * 1.0f) / f)) * f2);
        int iAbs2 = Math.abs(i3);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fJ / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i5) / ((f * this.cw.j(this.r)) + this.av)) + 1.0f) * 100.0f);
        }
        int iMin = Math.min(iAbs, 600);
        this.ws = false;
        this.jy.startScroll(i4, scrollY, i5, i6, iMin);
        postInvalidateOnAnimation();
    }

    xt j(int i, int i2) {
        xt xtVar = new xt();
        xtVar.xt = i;
        xtVar.j = this.cw.j((ViewGroup) this, i);
        xtVar.r = this.cw.j(i);
        if (i2 >= 0 && i2 < this.ae.size()) {
            this.ae.add(i2, xtVar);
        } else {
            this.ae.add(xtVar);
        }
        return xtVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f1 A[PHI: r7 r10 r15
      0x00f1: PHI (r7v6 int) = (r7v5 int), (r7v4 int), (r7v9 int) binds: [B:61:0x00e6, B:58:0x00d0, B:52:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x00f1: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v12 int) binds: [B:61:0x00e6, B:58:0x00d0, B:52:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x00f1: PHI (r15v7 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:61:0x00e6, B:58:0x00d0, B:52:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void j(int r18) {
        /*
            Method dump skipped, instruction units count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.viewpager.ViewPager.j(int):void");
    }

    private void j(xt xtVar, int i, xt xtVar2) {
        int i2;
        int i3;
        xt xtVar3;
        xt xtVar4;
        int iJ = this.cw.j();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? this.av / clientWidth : 0.0f;
        if (xtVar2 != null) {
            int i4 = xtVar2.xt;
            int i5 = xtVar.xt;
            if (i4 < i5) {
                float fJ = xtVar2.up + xtVar2.r + f;
                int i6 = i4 + 1;
                int i7 = 0;
                while (i6 <= xtVar.xt && i7 < this.ae.size()) {
                    xt xtVar5 = this.ae.get(i7);
                    while (true) {
                        xtVar4 = xtVar5;
                        if (i6 <= xtVar4.xt || i7 >= this.ae.size() - 1) {
                            break;
                        }
                        i7++;
                        xtVar5 = this.ae.get(i7);
                    }
                    while (i6 < xtVar4.xt) {
                        fJ += this.cw.j(i6) + f;
                        i6++;
                    }
                    xtVar4.up = fJ;
                    fJ += xtVar4.r + f;
                    i6++;
                }
            } else if (i4 > i5) {
                int size = this.ae.size() - 1;
                float fJ2 = xtVar2.up;
                while (true) {
                    i4--;
                    if (i4 < xtVar.xt || size < 0) {
                        break;
                    }
                    xt xtVar6 = this.ae.get(size);
                    while (true) {
                        xtVar3 = xtVar6;
                        if (i4 >= xtVar3.xt || size <= 0) {
                            break;
                        }
                        size--;
                        xtVar6 = this.ae.get(size);
                    }
                    while (i4 > xtVar3.xt) {
                        fJ2 -= this.cw.j(i4) + f;
                        i4--;
                    }
                    fJ2 -= xtVar3.r + f;
                    xtVar3.up = fJ2;
                }
            }
        }
        int size2 = this.ae.size();
        float fJ3 = xtVar.up;
        int i8 = xtVar.xt;
        int i9 = i8 - 1;
        this.kt = i8 == 0 ? fJ3 : -3.4028235E38f;
        int i10 = iJ - 1;
        this.tj = i8 == i10 ? (xtVar.r + fJ3) - 1.0f : Float.MAX_VALUE;
        int i11 = i - 1;
        while (i11 >= 0) {
            xt xtVar7 = this.ae.get(i11);
            while (true) {
                i3 = xtVar7.xt;
                if (i9 <= i3) {
                    break;
                }
                fJ3 -= this.cw.j(i9) + f;
                i9--;
            }
            fJ3 -= xtVar7.r + f;
            xtVar7.up = fJ3;
            if (i3 == 0) {
                this.kt = fJ3;
            }
            i11--;
            i9--;
        }
        float fJ4 = xtVar.up + xtVar.r + f;
        int i12 = xtVar.xt + 1;
        int i13 = i + 1;
        while (i13 < size2) {
            xt xtVar8 = this.ae.get(i13);
            while (true) {
                i2 = xtVar8.xt;
                if (i12 >= i2) {
                    break;
                }
                fJ4 += this.cw.j(i12) + f;
                i12++;
            }
            if (i2 == i10) {
                this.tj = (xtVar8.r + fJ4) - 1.0f;
            }
            xtVar8.up = fJ4;
            fJ4 += xtVar8.r + f;
            i13++;
            i12++;
        }
        this.e = false;
    }

    xt j(View view) {
        for (int i = 0; i < this.ae.size(); i++) {
            xt xtVar = this.ae.get(i);
            if (this.cw.j(view, xtVar.j)) {
                return xtVar;
            }
        }
        return null;
    }

    private void j(int i, int i2, int i3, int i4) {
        if (i2 > 0 && !this.ae.isEmpty()) {
            if (!this.jy.isFinished()) {
                this.jy.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
                return;
            }
        }
        xt xtVarXt = xt(this.r);
        int iMin = (int) ((xtVarXt != null ? Math.min(xtVarXt.up, this.tj) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            j(false);
            scrollTo(iMin, getScrollY());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void j(int r13, float r14, int r15) {
        /*
            r12 = this;
            int r0 = r12.qb
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L6a
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = 0
        L1b:
            if (r7 >= r6) goto L6a
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            com.bytedance.adsdk.ugeno.viewpager.ViewPager$cw r9 = (com.bytedance.adsdk.ugeno.viewpager.ViewPager.cw) r9
            boolean r10 = r9.j
            if (r10 == 0) goto L67
            int r9 = r9.xt
            r9 = r9 & 7
            if (r9 == r2) goto L4c
            r10 = 3
            if (r9 == r10) goto L46
            r10 = 5
            if (r9 == r10) goto L39
            r9 = r3
            goto L5b
        L39:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r4 = r4 + r10
            goto L58
        L46:
            int r9 = r8.getWidth()
            int r9 = r9 + r3
            goto L5b
        L4c:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
        L58:
            r11 = r9
            r9 = r3
            r3 = r11
        L5b:
            int r3 = r3 + r0
            int r10 = r8.getLeft()
            int r3 = r3 - r10
            if (r3 == 0) goto L66
            r8.offsetLeftAndRight(r3)
        L66:
            r3 = r9
        L67:
            int r7 = r7 + 1
            goto L1b
        L6a:
            r12.xt(r13, r14, r15)
            com.bytedance.adsdk.ugeno.viewpager.ViewPager$up r13 = r12.ff
            if (r13 == 0) goto L9d
            int r13 = r12.getScrollX()
            int r14 = r12.getChildCount()
        L79:
            if (r1 >= r14) goto L9d
            android.view.View r15 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r0 = r15.getLayoutParams()
            com.bytedance.adsdk.ugeno.viewpager.ViewPager$cw r0 = (com.bytedance.adsdk.ugeno.viewpager.ViewPager.cw) r0
            boolean r0 = r0.j
            if (r0 != 0) goto L9a
            int r0 = r15.getLeft()
            int r0 = r0 - r13
            float r0 = (float) r0
            int r3 = r12.getClientWidth()
            float r3 = (float) r3
            float r0 = r0 / r3
            com.bytedance.adsdk.ugeno.viewpager.ViewPager$up r3 = r12.ff
            r3.j(r15, r0)
        L9a:
            int r1 = r1 + 1
            goto L79
        L9d:
            r12.q = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.viewpager.ViewPager.j(int, float, int):void");
    }

    private void j(boolean z) {
        boolean z2 = this.st == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.jy.isFinished()) {
                this.jy.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.jy.getCurrX();
                int currY = this.jy.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        r(currX);
                    }
                }
            }
        }
        this.s = false;
        for (int i = 0; i < this.ae.size(); i++) {
            xt xtVar = this.ae.get(i);
            if (xtVar.cw) {
                xtVar.cw = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                postOnAnimation(this.rr);
            } else {
                this.rr.run();
            }
        }
    }

    private boolean j(float f, float f2) {
        if (f >= this.la || f2 <= 0.0f) {
            return f > ((float) (getWidth() - this.la)) && f2 < 0.0f;
        }
        return true;
    }

    private int j(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.rh || Math.abs(i2) <= this.n) {
            i += (int) (f + (i >= this.r ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.ae.size() <= 0) {
            return i;
        }
        return Math.max(this.ae.get(0).xt, Math.min(i, this.ae.get(r4.size() - 1).xt));
    }

    private void j(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f8065c) {
            int i = actionIndex == 0 ? 1 : 0;
            this.rn = motionEvent.getX(i);
            this.f8065c = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.gx;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    protected boolean j(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && j(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    public boolean j(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                if (keyEvent.hasModifiers(2)) {
                    return r();
                }
                return cw(17);
            }
            if (keyCode == 22) {
                if (keyEvent.hasModifiers(2)) {
                    return up();
                }
                return cw(66);
            }
            if (keyCode == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return cw(2);
                }
                if (keyEvent.hasModifiers(1)) {
                    return cw(1);
                }
            }
        }
        return false;
    }

    private Rect j(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }
}
