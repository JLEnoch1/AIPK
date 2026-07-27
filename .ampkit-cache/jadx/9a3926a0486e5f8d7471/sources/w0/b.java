package w0;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f14132a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14133b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScaleGestureDetector f14134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private VelocityTracker f14135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f14136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f14137f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f14138g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f14139h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f14140i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f14141j;

    class a implements ScaleGestureDetector.OnScaleGestureListener {
        a() {
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                return false;
            }
            if (scaleFactor < 0.0f) {
                return true;
            }
            b.this.f14141j.a(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        }
    }

    b(Context context, d dVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f14140i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f14139h = viewConfiguration.getScaledTouchSlop();
        this.f14141j = dVar;
        this.f14134c = new ScaleGestureDetector(context, new a());
    }

    private float b(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f14133b);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    private float c(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f14133b);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0048 A[PHI: r0
      0x0048: PHI (r0v17 android.view.VelocityTracker) = (r0v8 android.view.VelocityTracker), (r0v20 android.view.VelocityTracker) binds: [B:42:0x00db, B:20:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean g(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f14132a = motionEvent.getPointerId(0);
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.f14135d = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(motionEvent);
            }
            this.f14137f = b(motionEvent);
            this.f14138g = c(motionEvent);
            this.f14136e = false;
        } else if (action == 1) {
            this.f14132a = -1;
            if (this.f14136e && this.f14135d != null) {
                this.f14137f = b(motionEvent);
                this.f14138g = c(motionEvent);
                this.f14135d.addMovement(motionEvent);
                this.f14135d.computeCurrentVelocity(1000);
                float xVelocity = this.f14135d.getXVelocity();
                float yVelocity = this.f14135d.getYVelocity();
                if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f14140i) {
                    this.f14141j.c(this.f14137f, this.f14138g, -xVelocity, -yVelocity);
                }
            }
            velocityTracker = this.f14135d;
            if (velocityTracker != null) {
            }
        } else if (action == 2) {
            float fB = b(motionEvent);
            float fC = c(motionEvent);
            float f6 = fB - this.f14137f;
            float f7 = fC - this.f14138g;
            if (!this.f14136e) {
                this.f14136e = Math.sqrt((double) ((f6 * f6) + (f7 * f7))) >= ((double) this.f14139h);
            }
            if (this.f14136e) {
                this.f14141j.b(f6, f7);
                this.f14137f = fB;
                this.f14138g = fC;
                VelocityTracker velocityTracker2 = this.f14135d;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(motionEvent);
                }
            }
        } else if (action == 3) {
            this.f14132a = -1;
            velocityTracker = this.f14135d;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f14135d = null;
            }
        } else if (action == 6) {
            int iB = n.b(motionEvent.getAction());
            if (motionEvent.getPointerId(iB) == this.f14132a) {
                int i6 = iB == 0 ? 1 : 0;
                this.f14132a = motionEvent.getPointerId(i6);
                this.f14137f = motionEvent.getX(i6);
                this.f14138g = motionEvent.getY(i6);
            }
        }
        int i7 = this.f14132a;
        this.f14133b = motionEvent.findPointerIndex(i7 != -1 ? i7 : 0);
        return true;
    }

    public boolean d() {
        return this.f14136e;
    }

    public boolean e() {
        return this.f14134c.isInProgress();
    }

    public boolean f(MotionEvent motionEvent) {
        try {
            this.f14134c.onTouchEvent(motionEvent);
            return g(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }
}
