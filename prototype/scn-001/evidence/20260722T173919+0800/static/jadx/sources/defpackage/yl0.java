package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import com.facebook.drawee.components.DraweeEventTracker;
import com.umeng.analytics.pro.f;
import defpackage.xl0;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class yl0<DH extends xl0> implements ta4 {
    private DH d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f28449a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f28450b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f28451c = true;
    private wl0 e = null;
    private final DraweeEventTracker f = DraweeEventTracker.a();

    public yl0(@Nullable DH dh) {
        if (dh != null) {
            o(dh);
        }
    }

    private void b() {
        if (this.f28449a) {
            return;
        }
        this.f.b(DraweeEventTracker.Event.ON_ATTACH_CONTROLLER);
        this.f28449a = true;
        wl0 wl0Var = this.e;
        if (wl0Var == null || wl0Var.c() == null) {
            return;
        }
        this.e.b();
    }

    private void c() {
        if (this.f28450b && this.f28451c) {
            b();
        } else {
            e();
        }
    }

    public static <DH extends xl0> yl0<DH> d(@Nullable DH dh, Context context) {
        yl0<DH> yl0Var = new yl0<>(dh);
        yl0Var.m(context);
        return yl0Var;
    }

    private void e() {
        if (this.f28449a) {
            this.f.b(DraweeEventTracker.Event.ON_DETACH_CONTROLLER);
            this.f28449a = false;
            if (i()) {
                this.e.onDetach();
            }
        }
    }

    private void p(@Nullable ta4 ta4Var) {
        Object objH = h();
        if (objH instanceof sa4) {
            ((sa4) objH).k(ta4Var);
        }
    }

    @Override // defpackage.ta4
    public void a(boolean z) {
        if (this.f28451c == z) {
            return;
        }
        this.f.b(z ? DraweeEventTracker.Event.ON_DRAWABLE_SHOW : DraweeEventTracker.Event.ON_DRAWABLE_HIDE);
        this.f28451c = z;
        c();
    }

    @Nullable
    public wl0 f() {
        return this.e;
    }

    public DH g() {
        return (DH) kz2.g(this.d);
    }

    public Drawable h() {
        DH dh = this.d;
        if (dh == null) {
            return null;
        }
        return dh.d();
    }

    public boolean i() {
        wl0 wl0Var = this.e;
        return wl0Var != null && wl0Var.c() == this.d;
    }

    public void j() {
        this.f.b(DraweeEventTracker.Event.ON_HOLDER_ATTACH);
        this.f28450b = true;
        c();
    }

    public void k() {
        this.f.b(DraweeEventTracker.Event.ON_HOLDER_DETACH);
        this.f28450b = false;
        c();
    }

    public boolean l(MotionEvent motionEvent) {
        if (i()) {
            return this.e.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void m(Context context) {
    }

    public void n(@Nullable wl0 wl0Var) {
        boolean z = this.f28449a;
        if (z) {
            e();
        }
        if (i()) {
            this.f.b(DraweeEventTracker.Event.ON_CLEAR_OLD_CONTROLLER);
            this.e.a(null);
        }
        this.e = wl0Var;
        if (wl0Var != null) {
            this.f.b(DraweeEventTracker.Event.ON_SET_CONTROLLER);
            this.e.a(this.d);
        } else {
            this.f.b(DraweeEventTracker.Event.ON_CLEAR_CONTROLLER);
        }
        if (z) {
            b();
        }
    }

    public void o(DH dh) {
        this.f.b(DraweeEventTracker.Event.ON_SET_HIERARCHY);
        boolean zI = i();
        p(null);
        DH dh2 = (DH) kz2.g(dh);
        this.d = dh2;
        Drawable drawableD = dh2.d();
        a(drawableD == null || drawableD.isVisible());
        p(this);
        if (zI) {
            this.e.a(dh);
        }
    }

    @Override // defpackage.ta4
    public void onDraw() {
        if (this.f28449a) {
            return;
        }
        su0.u(DraweeEventTracker.class, "%x: Draw requested for a non-attached controller %x. %s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.e)), toString());
        this.f28450b = true;
        this.f28451c = true;
        c();
    }

    public String toString() {
        return ql2.d(this).c("controllerAttached", this.f28449a).c("holderAttached", this.f28450b).c("drawableVisible", this.f28451c).b(f.ax, this.f.toString()).toString();
    }
}
