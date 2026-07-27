package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.core.view.MotionEventCompat;
import me.relex.photodraweeview.OnScaleDragGestureListener;

/* JADX INFO: loaded from: classes5.dex */
public class tb3 implements ScaleGestureDetector.OnScaleGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f26447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f26448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScaleGestureDetector f26449c;
    private final OnScaleDragGestureListener d;
    private VelocityTracker e;
    private boolean f;
    float g;
    float h;
    private int i = -1;
    private int j = 0;

    public tb3(Context context, OnScaleDragGestureListener onScaleDragGestureListener) {
        this.f26449c = new ScaleGestureDetector(context, this);
        this.d = onScaleDragGestureListener;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f26448b = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f26447a = viewConfiguration.getScaledTouchSlop();
    }

    private float a(MotionEvent motionEvent) {
        try {
            return MotionEventCompat.getX(motionEvent, this.j);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    private float b(MotionEvent motionEvent) {
        try {
            return MotionEventCompat.getY(motionEvent, this.j);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    private void e(int i, MotionEvent motionEvent) {
        if (i != 0) {
            if (i == 1 || i == 3) {
                this.i = -1;
            } else if (i == 6) {
                int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
                if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.i) {
                    int i2 = actionIndex != 0 ? 0 : 1;
                    this.i = MotionEventCompat.getPointerId(motionEvent, i2);
                    this.g = MotionEventCompat.getX(motionEvent, i2);
                    this.h = MotionEventCompat.getY(motionEvent, i2);
                }
            }
        } else {
            this.i = motionEvent.getPointerId(0);
        }
        int i3 = this.i;
        this.j = MotionEventCompat.findPointerIndex(motionEvent, i3 != -1 ? i3 : 0);
    }

    private void f(int i, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (i == 0) {
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.e = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(motionEvent);
            }
            this.g = a(motionEvent);
            this.h = b(motionEvent);
            this.f = false;
            return;
        }
        if (i == 1) {
            if (this.f && this.e != null) {
                this.g = a(motionEvent);
                this.h = b(motionEvent);
                this.e.addMovement(motionEvent);
                this.e.computeCurrentVelocity(1000);
                float xVelocity = this.e.getXVelocity();
                float yVelocity = this.e.getYVelocity();
                if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f26448b) {
                    this.d.onFling(this.g, this.h, -xVelocity, -yVelocity);
                }
            }
            VelocityTracker velocityTracker2 = this.e;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.e = null;
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == 3 && (velocityTracker = this.e) != null) {
                velocityTracker.recycle();
                this.e = null;
                return;
            }
            return;
        }
        float fA = a(motionEvent);
        float fB = b(motionEvent);
        float f = fA - this.g;
        float f2 = fB - this.h;
        if (!this.f) {
            this.f = Math.sqrt((double) ((f * f) + (f2 * f2))) >= ((double) this.f26447a);
        }
        if (this.f) {
            this.d.onDrag(f, f2);
            this.g = fA;
            this.h = fB;
            VelocityTracker velocityTracker3 = this.e;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
            }
        }
    }

    public boolean c() {
        return this.f;
    }

    public boolean d() {
        return this.f26449c.isInProgress();
    }

    public boolean g(MotionEvent motionEvent) {
        this.f26449c.onTouchEvent(motionEvent);
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        e(actionMasked, motionEvent);
        f(actionMasked, motionEvent);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
            return false;
        }
        this.d.onScale(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        this.d.onScaleEnd();
    }
}
