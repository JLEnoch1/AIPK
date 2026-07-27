package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public abstract class i1 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final View f950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Runnable f951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Runnable f952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f953h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f954i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f955j = new int[2];

    private class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewParent parent = i1.this.f950e.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i1.this.e();
        }
    }

    public i1(View view) {
        this.f950e = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f947b = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f948c = tapTimeout;
        this.f949d = (tapTimeout + ViewConfiguration.getLongPressTimeout()) / 2;
    }

    private void a() {
        Runnable runnable = this.f952g;
        if (runnable != null) {
            this.f950e.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.f951f;
        if (runnable2 != null) {
            this.f950e.removeCallbacks(runnable2);
        }
    }

    private boolean f(MotionEvent motionEvent) {
        g1 g1Var;
        View view = this.f950e;
        i.e eVarB = b();
        if (eVarB == null || !eVarB.c() || (g1Var = (g1) eVarB.g()) == null || !g1Var.isShown()) {
            return false;
        }
        MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        i(view, motionEventObtainNoHistory);
        j(g1Var, motionEventObtainNoHistory);
        boolean zE = g1Var.e(motionEventObtainNoHistory, this.f954i);
        motionEventObtainNoHistory.recycle();
        int actionMasked = motionEvent.getActionMasked();
        return zE && (actionMasked != 1 && actionMasked != 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean g(MotionEvent motionEvent) {
        View view = this.f950e;
        if (!view.isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f954i = motionEvent.getPointerId(0);
            if (this.f951f == null) {
                this.f951f = new a();
            }
            view.postDelayed(this.f951f, this.f948c);
            if (this.f952g == null) {
                this.f952g = new b();
            }
            view.postDelayed(this.f952g, this.f949d);
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f954i);
            if (iFindPointerIndex >= 0 && !h(view, motionEvent.getX(iFindPointerIndex), motionEvent.getY(iFindPointerIndex), this.f947b)) {
                a();
                view.getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
        } else if (actionMasked == 3) {
        }
        return false;
    }

    private static boolean h(View view, float f6, float f7, float f8) {
        float f9 = -f8;
        return f6 >= f9 && f7 >= f9 && f6 < ((float) (view.getRight() - view.getLeft())) + f8 && f7 < ((float) (view.getBottom() - view.getTop())) + f8;
    }

    private boolean i(View view, MotionEvent motionEvent) {
        view.getLocationOnScreen(this.f955j);
        motionEvent.offsetLocation(r0[0], r0[1]);
        return true;
    }

    private boolean j(View view, MotionEvent motionEvent) {
        view.getLocationOnScreen(this.f955j);
        motionEvent.offsetLocation(-r0[0], -r0[1]);
        return true;
    }

    public abstract i.e b();

    protected abstract boolean c();

    protected boolean d() {
        i.e eVarB = b();
        if (eVarB == null || !eVarB.c()) {
            return true;
        }
        eVarB.dismiss();
        return true;
    }

    void e() {
        a();
        View view = this.f950e;
        if (view.isEnabled() && !view.isLongClickable() && c()) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            view.onTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
            this.f953h = true;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z5;
        boolean z6 = this.f953h;
        if (z6) {
            z5 = f(motionEvent) || !d();
        } else {
            z5 = g(motionEvent) && c();
            if (z5) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                this.f950e.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f953h = z5;
        return z5 || z6;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f953h = false;
        this.f954i = -1;
        Runnable runnable = this.f951f;
        if (runnable != null) {
            this.f950e.removeCallbacks(runnable);
        }
    }
}
