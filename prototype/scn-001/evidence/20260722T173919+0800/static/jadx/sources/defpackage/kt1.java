package defpackage;

import android.R;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes5.dex */
class kt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f23713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Window f23714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f23715c;
    private View d;
    private View e;
    private ak f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private boolean o;
    private ViewTreeObserver.OnGlobalLayoutListener p = new a();

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int i;
            int height;
            int i2;
            if (kt1.this.o) {
                Rect rect = new Rect();
                kt1.this.f23715c.getWindowVisibleDisplayFrame(rect);
                if (kt1.this.f.C) {
                    kt1.this.d.getHeight();
                    int unused = kt1.this.n;
                    kt1.this.f.getClass();
                    return;
                }
                if (kt1.this.e != null) {
                    if (kt1.this.f.w) {
                        height = kt1.this.d.getHeight() + kt1.this.l + kt1.this.m;
                        i2 = rect.bottom;
                    } else if (kt1.this.f.s) {
                        height = kt1.this.d.getHeight() + kt1.this.l;
                        i2 = rect.bottom;
                    } else {
                        height = kt1.this.d.getHeight();
                        i2 = rect.bottom;
                    }
                    int i3 = height - i2;
                    int i4 = kt1.this.f.f ? i3 - kt1.this.n : i3;
                    if (kt1.this.f.f && i3 == kt1.this.n) {
                        i3 -= kt1.this.n;
                    }
                    if (i4 != kt1.this.k) {
                        kt1.this.d.setPadding(kt1.this.g, kt1.this.h, kt1.this.i, i3 + kt1.this.j);
                        kt1.this.k = i4;
                        kt1.this.f.getClass();
                        return;
                    }
                    return;
                }
                int height2 = kt1.this.d.getHeight() - rect.bottom;
                if (kt1.this.f.z && kt1.this.f.A) {
                    int i5 = !kt1.this.f.f ? height2 : height2 - kt1.this.n;
                    if (kt1.this.f.f && height2 == kt1.this.n) {
                        height2 -= kt1.this.n;
                    }
                    int i6 = height2;
                    height2 = i5;
                    i = i6;
                } else {
                    i = height2;
                }
                if (height2 != kt1.this.k) {
                    if (kt1.this.f.w) {
                        kt1.this.d.setPadding(0, kt1.this.l + kt1.this.m, 0, i);
                    } else if (kt1.this.f.s) {
                        kt1.this.d.setPadding(0, kt1.this.l, 0, i);
                    } else {
                        kt1.this.d.setPadding(0, 0, 0, i);
                    }
                    kt1.this.k = height2;
                    kt1.this.f.getClass();
                }
            }
        }
    }

    private kt1(Activity activity, Window window) {
        this.f23713a = activity;
        this.f23714b = window;
        View decorView = window.getDecorView();
        this.f23715c = decorView;
        FrameLayout frameLayout = (FrameLayout) decorView.findViewById(R.id.content);
        View childAt = frameLayout.getChildAt(0);
        this.e = childAt;
        frameLayout = childAt != null ? childAt : frameLayout;
        this.d = frameLayout;
        this.g = frameLayout.getPaddingLeft();
        this.h = this.d.getPaddingTop();
        this.i = this.d.getPaddingRight();
        this.j = this.d.getPaddingBottom();
        yj yjVar = new yj(this.f23713a);
        this.l = yjVar.i();
        this.n = yjVar.d();
        this.m = yjVar.a();
        this.o = yjVar.l();
    }

    protected static kt1 q(Activity activity, Window window) {
        return new kt1(activity, window);
    }

    public void o(int i) {
        this.f23714b.setSoftInputMode(i);
        this.f23715c.getViewTreeObserver().removeOnGlobalLayoutListener(this.p);
    }

    public void p(int i) {
        this.f23714b.setSoftInputMode(i);
        this.f23715c.getViewTreeObserver().addOnGlobalLayoutListener(this.p);
    }

    protected void r(ak akVar) {
        this.f = akVar;
    }
}
