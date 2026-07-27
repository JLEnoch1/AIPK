package com.baidu.platform.comapi.map.d0;

import android.util.Pair;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.map.d0.a;

/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private VelocityTracker f5933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5935c;

    public d() {
        if (JNIInitializer.getCachedContext() == null) {
            this.f5935c = ViewConfiguration.getMinimumFlingVelocity();
            this.f5934b = ViewConfiguration.getMaximumFlingVelocity();
            return;
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(JNIInitializer.getCachedContext());
        if (viewConfiguration == null) {
            this.f5935c = ViewConfiguration.getMinimumFlingVelocity();
            this.f5934b = ViewConfiguration.getMaximumFlingVelocity();
        } else {
            this.f5935c = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f5934b = viewConfiguration.getScaledMaximumFlingVelocity();
        }
    }

    public void a() {
        VelocityTracker velocityTracker = this.f5933a;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f5933a = null;
        }
    }

    public void b() {
        this.f5933a = VelocityTracker.obtain();
    }

    public Pair<a.d, a.d> c() {
        VelocityTracker velocityTracker = this.f5933a;
        if (velocityTracker == null) {
            return new Pair<>(new a.d(0.0d, 0.0d), new a.d(0.0d, 0.0d));
        }
        velocityTracker.computeCurrentVelocity(1000, this.f5934b);
        return new Pair<>(new a.d(this.f5933a.getXVelocity(0), this.f5933a.getYVelocity(0)), new a.d(this.f5933a.getXVelocity(1), this.f5933a.getYVelocity(1)));
    }

    public void a(MotionEvent motionEvent) {
        VelocityTracker velocityTracker = this.f5933a;
        if (velocityTracker == null) {
            this.f5933a = VelocityTracker.obtain();
        } else {
            velocityTracker.addMovement(motionEvent);
        }
    }
}
