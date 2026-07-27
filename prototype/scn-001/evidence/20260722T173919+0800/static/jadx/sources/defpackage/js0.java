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
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onPreDraw() {
        /*
            r4 = this;
            android.view.View r0 = r4.f23155a
            android.graphics.Rect r1 = r4.j
            boolean r0 = r0.getLocalVisibleRect(r1)
            r1 = 1
            if (r0 == 0) goto L15
            android.view.View r0 = r4.f23155a
            boolean r0 = r0.isShown()
            if (r0 == 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            if (r0 != 0) goto L1c
            r4.j()
            return r1
        L1c:
            float r0 = r4.h
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L61
            android.graphics.Rect r0 = r4.j
            int r2 = r0.bottom
            int r0 = r0.top
            int r2 = r2 - r0
            int r0 = java.lang.Math.abs(r2)
            float r0 = (float) r0
            android.view.View r2 = r4.f23155a
            int r2 = r2.getHeight()
            float r2 = (float) r2
            float r3 = r4.h
            float r2 = r2 * r3
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L5d
            android.graphics.Rect r0 = r4.j
            int r2 = r0.right
            int r0 = r0.left
            int r2 = r2 - r0
            int r0 = java.lang.Math.abs(r2)
            float r0 = (float) r0
            android.view.View r2 = r4.f23155a
            int r2 = r2.getWidth()
            float r2 = (float) r2
            float r3 = r4.h
            float r2 = r2 * r3
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L5d
            r4.i()
            goto L64
        L5d:
            r4.j()
            goto L64
        L61:
            r4.i()
        L64:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js0.onPreDraw():boolean");
    }
}
