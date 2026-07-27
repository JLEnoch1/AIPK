package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import e0.b0;

/* JADX INFO: loaded from: classes.dex */
abstract class a extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Runnable f5001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    OverScroller f5002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5004g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f5005h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f5006i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private VelocityTracker f5007j;

    /* JADX INFO: renamed from: com.google.android.material.appbar.a$a, reason: collision with other inner class name */
    private class RunnableC0045a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CoordinatorLayout f5008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f5009b;

        RunnableC0045a(CoordinatorLayout coordinatorLayout, View view) {
            this.f5008a = coordinatorLayout;
            this.f5009b = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f5009b == null || (overScroller = a.this.f5002e) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                a.this.M(this.f5008a, this.f5009b);
                return;
            }
            a aVar = a.this;
            aVar.O(this.f5008a, this.f5009b, aVar.f5002e.getCurrY());
            b0.d0(this.f5009b, this);
        }
    }

    public a() {
        this.f5004g = -1;
        this.f5006i = -1;
    }

    private void H() {
        if (this.f5007j == null) {
            this.f5007j = VelocityTracker.obtain();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z5;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            VelocityTracker velocityTracker3 = this.f5007j;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.f5007j.computeCurrentVelocity(1000);
                I(coordinatorLayout, view, -K(view), 0, this.f5007j.getYVelocity(this.f5004g));
                z5 = true;
            }
            this.f5003f = false;
            this.f5004g = -1;
            velocityTracker = this.f5007j;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f5007j = null;
            }
            velocityTracker2 = this.f5007j;
            if (velocityTracker2 != null) {
            }
            if (this.f5003f) {
                return true;
            }
        }
        if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f5004g);
            if (iFindPointerIndex == -1) {
                return false;
            }
            int y5 = (int) motionEvent.getY(iFindPointerIndex);
            int i6 = this.f5005h - y5;
            this.f5005h = y5;
            N(coordinatorLayout, view, i6, J(view), 0);
        } else if (actionMasked != 3) {
            if (actionMasked == 6) {
                int i7 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                this.f5004g = motionEvent.getPointerId(i7);
                this.f5005h = (int) (motionEvent.getY(i7) + 0.5f);
            }
        }
        z5 = false;
        velocityTracker2 = this.f5007j;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return !this.f5003f || z5;
        z5 = false;
        this.f5003f = false;
        this.f5004g = -1;
        velocityTracker = this.f5007j;
        if (velocityTracker != null) {
        }
        velocityTracker2 = this.f5007j;
        if (velocityTracker2 != null) {
        }
        if (this.f5003f) {
        }
    }

    abstract boolean G(View view);

    final boolean I(CoordinatorLayout coordinatorLayout, View view, int i6, int i7, float f6) {
        Runnable runnable = this.f5001d;
        if (runnable != null) {
            view.removeCallbacks(runnable);
            this.f5001d = null;
        }
        if (this.f5002e == null) {
            this.f5002e = new OverScroller(view.getContext());
        }
        this.f5002e.fling(0, E(), 0, Math.round(f6), 0, 0, i6, i7);
        if (!this.f5002e.computeScrollOffset()) {
            M(coordinatorLayout, view);
            return false;
        }
        RunnableC0045a runnableC0045a = new RunnableC0045a(coordinatorLayout, view);
        this.f5001d = runnableC0045a;
        b0.d0(view, runnableC0045a);
        return true;
    }

    abstract int J(View view);

    abstract int K(View view);

    abstract int L();

    abstract void M(CoordinatorLayout coordinatorLayout, View view);

    final int N(CoordinatorLayout coordinatorLayout, View view, int i6, int i7, int i8) {
        return P(coordinatorLayout, view, L() - i6, i7, i8);
    }

    int O(CoordinatorLayout coordinatorLayout, View view, int i6) {
        return P(coordinatorLayout, view, i6, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    abstract int P(CoordinatorLayout coordinatorLayout, View view, int i6, int i7, int i8);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f5006i < 0) {
            this.f5006i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f5003f) {
            int i6 = this.f5004g;
            if (i6 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i6)) == -1) {
                return false;
            }
            int y5 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y5 - this.f5005h) > this.f5006i) {
                this.f5005h = y5;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f5004g = -1;
            int x5 = (int) motionEvent.getX();
            int y6 = (int) motionEvent.getY();
            boolean z5 = G(view) && coordinatorLayout.z(view, x5, y6);
            this.f5003f = z5;
            if (z5) {
                this.f5005h = y6;
                this.f5004g = motionEvent.getPointerId(0);
                H();
                OverScroller overScroller = this.f5002e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f5002e.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f5007j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    public a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5004g = -1;
        this.f5006i = -1;
    }
}
