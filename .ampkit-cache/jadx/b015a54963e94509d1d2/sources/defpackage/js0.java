package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.sun.jna.Callback;

/* JADX INFO: loaded from: classes5.dex */
public final class js0 implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f23155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f23156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f23157c;
    private boolean d;
    private boolean e;
    private hf1 f;
    private long g;
    private float h;
    private int i;
    private final Rect j;

    public js0(View view) {
        pn1.f(view, "view");
        this.f23155a = view;
        this.f23157c = true;
        this.d = true;
        this.j = new Rect();
    }

    private final void i() {
        hf1 hf1Var;
        if (this.f23156b && this.f23157c && this.d && !this.e) {
            this.e = true;
            this.g = System.currentTimeMillis();
            if (this.i != 0 || (hf1Var = this.f) == null) {
                return;
            }
            hf1Var.show();
        }
    }

    private final void j() {
        hf1 hf1Var;
        if (!(this.f23156b && this.f23157c && this.d) && this.e) {
            this.e = false;
            if (this.i <= 0 || System.currentTimeMillis() - this.g <= this.i || (hf1Var = this.f) == null) {
                return;
            }
            hf1Var.show();
        }
    }

    public final void a() {
        this.f23156b = true;
        this.f23155a.getViewTreeObserver().addOnPreDrawListener(this);
    }

    public final void b() {
        this.f23156b = false;
        this.f23155a.getViewTreeObserver().removeOnPreDrawListener(this);
        j();
    }

    public final void c(boolean z) {
        this.d = z;
        j();
    }

    public final void d(boolean z) {
        this.f23157c = z;
        j();
    }

    public final void e() {
        this.g = System.currentTimeMillis();
    }

    public final void f(hf1 hf1Var) {
        pn1.f(hf1Var, Callback.METHOD_NAME);
        this.f = hf1Var;
    }

    public final void g(float f) {
        this.h = f;
    }

    public final void h(int i) {
        this.i = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onPreDraw() {
        if (!(this.f23155a.getLocalVisibleRect(this.j) && this.f23155a.isShown())) {
            j();
            return true;
        }
        if (this.h > 0.0f) {
            Rect rect = this.j;
            if (Math.abs(rect.bottom - rect.top) > this.f23155a.getHeight() * this.h) {
                Rect rect2 = this.j;
                if (Math.abs(rect2.right - rect2.left) > this.f23155a.getWidth() * this.h) {
                    i();
                } else {
                    j();
                }
            }
        } else {
            i();
        }
        return true;
    }
}
