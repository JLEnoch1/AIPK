package com.secret.SideMenu;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import com.secret.SideMenu.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a extends ViewGroup {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Interpolator f6051z = new InterpolatorC0064a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View f6052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Scroller f6054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f6056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6059i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f6060j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f6061k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f6062l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected int f6063m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected VelocityTracker f6064n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f6065o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected int f6066p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6067q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private com.secret.SideMenu.b f6068r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f6069s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private c f6070t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private c f6071u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private List f6072v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected int f6073w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f6074x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f6075y;

    /* JADX INFO: renamed from: com.secret.SideMenu.a$a, reason: collision with other inner class name */
    class InterpolatorC0064a implements Interpolator {
        InterpolatorC0064a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            float f7 = f6 - 1.0f;
            return (f7 * f7 * f7 * f7 * f7) + 1.0f;
        }
    }

    class b extends d {
        b() {
        }

        @Override // com.secret.SideMenu.a.c
        public void b(int i6) {
            com.secret.SideMenu.b bVar;
            if (a.this.f6068r != null) {
                boolean z5 = true;
                if (i6 == 0) {
                    bVar = a.this.f6068r;
                } else if (i6 != 1) {
                    if (i6 != 2) {
                        return;
                    }
                    bVar = a.this.f6068r;
                } else {
                    bVar = a.this.f6068r;
                    z5 = false;
                }
                bVar.setChildrenEnabled(z5);
            }
        }
    }

    public interface c {
        void a(int i6, float f6, int i7);

        void b(int i6);
    }

    public static class d implements c {
        @Override // com.secret.SideMenu.a.c
        public void a(int i6, float f6, int i7) {
        }
    }

    public a(Context context) {
        this(context, null);
    }

    private void c() {
        if (this.f6056f) {
            setScrollingCacheEnabled(false);
            this.f6054d.abortAnimation();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.f6054d.getCurrX();
            int currY = this.f6054d.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
            }
            m();
        }
        this.f6056f = false;
    }

    private void d(MotionEvent motionEvent) {
        int i6 = this.f6063m;
        int iJ = j(motionEvent, i6);
        if (i6 == -1 || iJ == -1) {
            return;
        }
        float x5 = motionEvent.getX(iJ);
        float f6 = x5 - this.f6061k;
        float fAbs = Math.abs(f6);
        float y5 = motionEvent.getY(iJ);
        float fAbs2 = Math.abs(y5 - this.f6062l);
        if (fAbs <= (m() ? this.f6059i / 2 : this.f6059i) || fAbs <= fAbs2 || !y(f6)) {
            if (fAbs > this.f6059i) {
                this.f6058h = true;
            }
        } else {
            x();
            this.f6061k = x5;
            this.f6062l = y5;
            setScrollingCacheEnabled(true);
        }
    }

    private int e(float f6, int i6, int i7) {
        int i8 = this.f6053c;
        return (Math.abs(i7) <= this.f6067q || Math.abs(i6) <= this.f6065o) ? Math.round(this.f6053c + f6) : (i6 <= 0 || i7 <= 0) ? (i6 >= 0 || i7 >= 0) ? i8 : i8 + 1 : i8 - 1;
    }

    private void g() {
        this.f6074x = false;
        this.f6057g = false;
        this.f6058h = false;
        this.f6063m = -1;
        VelocityTracker velocityTracker = this.f6064n;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f6064n = null;
        }
    }

    private int getLeftBound() {
        return this.f6068r.d(this.f6052b);
    }

    private int getRightBound() {
        return this.f6068r.e(this.f6052b);
    }

    private int j(MotionEvent motionEvent, int i6) {
        int iFindPointerIndex = motionEvent.findPointerIndex(i6);
        if (iFindPointerIndex == -1) {
            this.f6063m = -1;
        }
        return iFindPointerIndex;
    }

    private boolean l(MotionEvent motionEvent) {
        Rect rect = new Rect();
        Iterator it = this.f6072v.iterator();
        while (it.hasNext()) {
            ((View) it.next()).getHitRect(rect);
            if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return true;
            }
        }
        return false;
    }

    private void o(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f6063m) {
            int i6 = actionIndex == 0 ? 1 : 0;
            this.f6061k = motionEvent.getX(i6);
            this.f6063m = motionEvent.getPointerId(i6);
            VelocityTracker velocityTracker = this.f6064n;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private void r(int i6) {
        int width = getWidth();
        int i7 = i6 / width;
        int i8 = i6 % width;
        n(i7, i8 / width, i8);
    }

    private void setScrollingCacheEnabled(boolean z5) {
        if (this.f6055e != z5) {
            this.f6055e = z5;
        }
    }

    private void x() {
        this.f6057g = true;
        this.f6074x = false;
    }

    private boolean y(float f6) {
        return m() ? this.f6068r.j(f6) : this.f6068r.i(f6);
    }

    private boolean z(MotionEvent motionEvent) {
        int x5 = (int) (motionEvent.getX() + this.f6075y);
        if (m()) {
            return this.f6068r.k(this.f6052b, this.f6053c, x5);
        }
        int i6 = this.f6073w;
        if (i6 == 0) {
            return this.f6068r.h(this.f6052b, x5);
        }
        if (i6 != 1) {
            return false;
        }
        return !l(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean b(int i6) {
        boolean zP;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i6);
        if (viewFindNextFocus == null || viewFindNextFocus == viewFindFocus) {
            zP = (i6 == 17 || i6 == 1) ? p() : (i6 == 66 || i6 == 2) ? q() : false;
        } else {
            if (i6 != 17) {
                if (i6 == 66) {
                    if (viewFindFocus == null || viewFindNextFocus.getLeft() > viewFindFocus.getLeft()) {
                    }
                }
            }
            zP = viewFindNextFocus.requestFocus();
        }
        if (zP) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i6));
        }
        return zP;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f6054d.isFinished() || !this.f6054d.computeScrollOffset()) {
            c();
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f6054d.getCurrX();
        int currY = this.f6054d.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            r(currX);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.f6068r.c(this.f6052b, canvas);
        this.f6068r.a(this.f6052b, canvas, getPercentOpen());
        this.f6068r.b(this.f6052b, canvas, getPercentOpen());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || h(keyEvent);
    }

    float f(float f6) {
        return (float) Math.sin((float) (((double) (f6 - 0.5f)) * 0.4712389167638204d));
    }

    public int getBehindWidth() {
        com.secret.SideMenu.b bVar = this.f6068r;
        if (bVar == null) {
            return 0;
        }
        return bVar.getBehindWidth();
    }

    public View getContent() {
        return this.f6052b;
    }

    public int getContentLeft() {
        return this.f6052b.getLeft() + this.f6052b.getPaddingLeft();
    }

    public int getCurrentItem() {
        return this.f6053c;
    }

    protected float getPercentOpen() {
        return Math.abs(this.f6075y - this.f6052b.getLeft()) / getBehindWidth();
    }

    public int getTouchMode() {
        return this.f6073w;
    }

    public boolean h(KeyEvent keyEvent) {
        int i6;
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                i6 = 17;
            } else if (keyCode == 22) {
                i6 = 66;
            } else if (keyCode == 61) {
                if (keyEvent.hasNoModifiers()) {
                    i6 = 2;
                } else if (keyEvent.hasModifiers(1)) {
                    return b(1);
                }
            }
            return b(i6);
        }
        return false;
    }

    public int i(int i6) {
        if (i6 != 0) {
            if (i6 == 1) {
                return this.f6052b.getLeft();
            }
            if (i6 != 2) {
                return 0;
            }
        }
        return this.f6068r.f(this.f6052b, i6);
    }

    void k() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f6054d = new Scroller(context, f6051z);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f6059i = viewConfiguration.getScaledPagingTouchSlop();
        this.f6065o = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f6066p = viewConfiguration.getScaledMaximumFlingVelocity();
        v(new b());
        this.f6067q = (int) (context.getResources().getDisplayMetrics().density * 25.0f);
    }

    public boolean m() {
        int i6 = this.f6053c;
        return i6 == 0 || i6 == 2;
    }

    protected void n(int i6, float f6, int i7) {
        c cVar = this.f6070t;
        if (cVar != null) {
            cVar.a(i6, f6, i7);
        }
        c cVar2 = this.f6071u;
        if (cVar2 != null) {
            cVar2.a(i6, f6, i7);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f6069s) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1 || (action != 0 && this.f6058h)) {
            g();
            return false;
        }
        if (action == 0) {
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            this.f6063m = pointerId;
            if (pointerId != -1) {
                float x5 = motionEvent.getX(actionIndex);
                this.f6060j = x5;
                this.f6061k = x5;
                this.f6062l = motionEvent.getY(actionIndex);
                if (z(motionEvent)) {
                    this.f6057g = false;
                    this.f6058h = false;
                    if (m() && this.f6068r.l(this.f6052b, this.f6053c, motionEvent.getX() + this.f6075y)) {
                        this.f6074x = true;
                    }
                } else {
                    this.f6058h = true;
                }
            }
        } else if (action == 2) {
            d(motionEvent);
        } else if (action == 6) {
            o(motionEvent);
        }
        if (!this.f6057g) {
            if (this.f6064n == null) {
                this.f6064n = VelocityTracker.obtain();
            }
            this.f6064n.addMovement(motionEvent);
        }
        return this.f6057g || this.f6074x;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        this.f6052b.layout(0, 0, i8 - i6, i9 - i7);
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        int defaultSize = View.getDefaultSize(0, i6);
        int defaultSize2 = View.getDefaultSize(0, i7);
        setMeasuredDimension(defaultSize, defaultSize2);
        this.f6052b.measure(ViewGroup.getChildMeasureSpec(i6, 0, defaultSize), ViewGroup.getChildMeasureSpec(i7, 0, defaultSize2));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        if (i6 != i8) {
            c();
            scrollTo(i(this.f6053c), getScrollY());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f6069s) {
            return false;
        }
        if (!this.f6057g && !z(motionEvent)) {
            return false;
        }
        int action = motionEvent.getAction();
        if (this.f6064n == null) {
            this.f6064n = VelocityTracker.obtain();
        }
        this.f6064n.addMovement(motionEvent);
        int i6 = action & 255;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 == 2) {
                    if (!this.f6057g) {
                        d(motionEvent);
                        if (this.f6058h) {
                            return false;
                        }
                    }
                    if (this.f6057g) {
                        int iJ = j(motionEvent, this.f6063m);
                        if (this.f6063m != -1) {
                            float x5 = motionEvent.getX(iJ);
                            float f6 = this.f6061k - x5;
                            this.f6061k = x5;
                            float scrollX = getScrollX() + f6;
                            float leftBound = getLeftBound();
                            float rightBound = getRightBound();
                            if (scrollX < leftBound) {
                                scrollX = leftBound;
                            } else if (scrollX > rightBound) {
                                scrollX = rightBound;
                            }
                            int i7 = (int) scrollX;
                            this.f6061k += scrollX - i7;
                            scrollTo(i7, getScrollY());
                            r(i7);
                        }
                    }
                } else if (i6 != 3) {
                    if (i6 == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.f6061k = motionEvent.getX(actionIndex);
                        this.f6063m = motionEvent.getPointerId(actionIndex);
                    } else if (i6 == 6) {
                        o(motionEvent);
                        int iJ2 = j(motionEvent, this.f6063m);
                        if (this.f6063m != -1) {
                            this.f6061k = motionEvent.getX(iJ2);
                        }
                    }
                } else if (this.f6057g) {
                    t(this.f6053c, true, true);
                    this.f6063m = -1;
                }
            } else if (this.f6057g) {
                VelocityTracker velocityTracker = this.f6064n;
                velocityTracker.computeCurrentVelocity(1000, this.f6066p);
                int xVelocity = (int) velocityTracker.getXVelocity(this.f6063m);
                u(this.f6063m != -1 ? e((getScrollX() - i(this.f6053c)) / getBehindWidth(), xVelocity, (int) (motionEvent.getX(j(motionEvent, this.f6063m)) - this.f6060j)) : this.f6053c, true, true, xVelocity);
                this.f6063m = -1;
            } else if (this.f6074x && this.f6068r.l(this.f6052b, this.f6053c, motionEvent.getX() + this.f6075y)) {
                setCurrentItem(1);
            }
            g();
        } else {
            int actionIndex2 = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex2);
            this.f6063m = pointerId;
            if (pointerId != -1) {
                float x6 = motionEvent.getX(actionIndex2);
                this.f6060j = x6;
                this.f6061k = x6;
                this.f6062l = motionEvent.getY(actionIndex2);
                if (z(motionEvent)) {
                    this.f6057g = false;
                    this.f6058h = false;
                    if (m() && this.f6068r.l(this.f6052b, this.f6053c, motionEvent.getX() + this.f6075y)) {
                        this.f6074x = true;
                    }
                } else {
                    this.f6058h = true;
                }
                return this.f6074x;
            }
        }
        return true;
    }

    boolean p() {
        int i6 = this.f6053c;
        if (i6 <= 0) {
            return false;
        }
        s(i6 - 1, true);
        return true;
    }

    boolean q() {
        int i6 = this.f6053c;
        if (i6 >= 1) {
            return false;
        }
        s(i6 + 1, true);
        return true;
    }

    public void s(int i6, boolean z5) {
        t(i6, z5, false);
    }

    @Override // android.view.View
    public void scrollTo(int i6, int i7) {
        super.scrollTo(i6, i7);
        this.f6075y = i6;
        this.f6068r.m(this.f6052b, i6, i7);
        ((com.secret.SideMenu.c) getParent()).h(getPercentOpen());
    }

    public void setAboveOffset(int i6) {
        View view = this.f6052b;
        view.setPadding(i6, view.getPaddingTop(), this.f6052b.getPaddingRight(), this.f6052b.getPaddingBottom());
    }

    public void setContent(View view) {
        View view2 = this.f6052b;
        if (view2 != null) {
            removeView(view2);
        }
        this.f6052b = view;
        addView(view);
    }

    public void setCurrentItem(int i6) {
        t(i6, true, false);
    }

    public void setCustomViewBehind(com.secret.SideMenu.b bVar) {
        this.f6068r = bVar;
    }

    public void setOnClosedListener(c.e eVar) {
    }

    public void setOnOpenedListener(c.g gVar) {
    }

    public void setOnPageChangeListener(c cVar) {
        this.f6070t = cVar;
    }

    public void setSlidingEnabled(boolean z5) {
        this.f6069s = z5;
    }

    public void setTouchMode(int i6) {
        this.f6073w = i6;
    }

    void t(int i6, boolean z5, boolean z6) {
        u(i6, z5, z6, 0);
    }

    void u(int i6, boolean z5, boolean z6, int i7) {
        c cVar;
        c cVar2;
        if (!z6 && this.f6053c == i6) {
            setScrollingCacheEnabled(false);
            return;
        }
        int iG = this.f6068r.g(i6);
        boolean z7 = this.f6053c != iG;
        this.f6053c = iG;
        int i8 = i(iG);
        if (z7 && (cVar2 = this.f6070t) != null) {
            cVar2.b(iG);
        }
        if (z7 && (cVar = this.f6071u) != null) {
            cVar.b(iG);
        }
        if (z5) {
            w(i8, 0, i7);
        } else {
            c();
            scrollTo(i8, 0);
        }
    }

    c v(c cVar) {
        c cVar2 = this.f6071u;
        this.f6071u = cVar;
        return cVar2;
    }

    void w(int i6, int i7, int i8) {
        int iRound;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int i9 = i6 - scrollX;
        int i10 = i7 - scrollY;
        if (i9 == 0 && i10 == 0) {
            c();
            m();
            return;
        }
        setScrollingCacheEnabled(true);
        this.f6056f = true;
        int behindWidth = getBehindWidth();
        float f6 = behindWidth / 2;
        float f7 = f6 + (f(Math.min(1.0f, (Math.abs(i9) * 1.0f) / behindWidth)) * f6);
        int iAbs = Math.abs(i8);
        if (iAbs > 0) {
            iRound = Math.round(Math.abs(f7 / iAbs) * 1000.0f) * 4;
        } else {
            Math.abs(i9);
            iRound = 600;
        }
        this.f6054d.startScroll(scrollX, scrollY, i9, i10, Math.min(iRound, 600));
        invalidate();
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6063m = -1;
        this.f6069s = true;
        this.f6072v = new ArrayList();
        this.f6073w = 0;
        this.f6074x = false;
        this.f6075y = 0.0f;
        k();
    }
}
