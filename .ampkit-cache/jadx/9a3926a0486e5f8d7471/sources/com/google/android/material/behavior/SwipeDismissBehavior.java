package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import e0.b0;
import f0.b0;
import f0.y;
import i0.c;

/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    i0.c f5030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5031b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5033d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f5032c = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f5034e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f5035f = 0.5f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f5036g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f5037h = 0.5f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c.AbstractC0176c f5038i = new a();

    class a extends c.AbstractC0176c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f5039a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f5040b = -1;

        a() {
        }

        private boolean n(View view, float f6) {
            if (f6 == 0.0f) {
                return Math.abs(view.getLeft() - this.f5039a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f5035f);
            }
            boolean z5 = b0.B(view) == 1;
            int i6 = SwipeDismissBehavior.this.f5034e;
            if (i6 == 2) {
                return true;
            }
            if (i6 == 0) {
                if (z5) {
                    if (f6 >= 0.0f) {
                        return false;
                    }
                } else if (f6 <= 0.0f) {
                    return false;
                }
                return true;
            }
            if (i6 != 1) {
                return false;
            }
            if (z5) {
                if (f6 <= 0.0f) {
                    return false;
                }
            } else if (f6 >= 0.0f) {
                return false;
            }
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
        @Override // i0.c.AbstractC0176c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int a(View view, int i6, int i7) {
            int width;
            int width2;
            boolean z5 = b0.B(view) == 1;
            int i8 = SwipeDismissBehavior.this.f5034e;
            if (i8 == 0) {
                if (z5) {
                    width = this.f5039a - view.getWidth();
                    width2 = this.f5039a;
                } else {
                    width = this.f5039a;
                    width2 = view.getWidth() + width;
                }
            } else if (i8 != 1) {
                width = this.f5039a - view.getWidth();
                width2 = view.getWidth() + this.f5039a;
            } else if (z5) {
            }
            return SwipeDismissBehavior.G(width, i6, width2);
        }

        @Override // i0.c.AbstractC0176c
        public int b(View view, int i6, int i7) {
            return view.getTop();
        }

        @Override // i0.c.AbstractC0176c
        public int d(View view) {
            return view.getWidth();
        }

        @Override // i0.c.AbstractC0176c
        public void i(View view, int i6) {
            this.f5040b = i6;
            this.f5039a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // i0.c.AbstractC0176c
        public void j(int i6) {
            SwipeDismissBehavior.this.getClass();
        }

        @Override // i0.c.AbstractC0176c
        public void k(View view, int i6, int i7, int i8, int i9) {
            float width = this.f5039a + (view.getWidth() * SwipeDismissBehavior.this.f5036g);
            float width2 = this.f5039a + (view.getWidth() * SwipeDismissBehavior.this.f5037h);
            float f6 = i6;
            if (f6 <= width) {
                view.setAlpha(1.0f);
            } else if (f6 >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.F(0.0f, 1.0f - SwipeDismissBehavior.I(width, width2, f6), 1.0f));
            }
        }

        @Override // i0.c.AbstractC0176c
        public void l(View view, float f6, float f7) {
            int i6;
            boolean z5;
            this.f5040b = -1;
            int width = view.getWidth();
            if (n(view, f6)) {
                int left = view.getLeft();
                int i7 = this.f5039a;
                i6 = left < i7 ? i7 - width : i7 + width;
                z5 = true;
            } else {
                i6 = this.f5039a;
                z5 = false;
            }
            if (SwipeDismissBehavior.this.f5030a.F(i6, view.getTop())) {
                b0.d0(view, new c(view, z5));
            } else if (z5) {
                SwipeDismissBehavior.this.getClass();
            }
        }

        @Override // i0.c.AbstractC0176c
        public boolean m(View view, int i6) {
            int i7 = this.f5040b;
            return (i7 == -1 || i7 == i6) && SwipeDismissBehavior.this.E(view);
        }
    }

    class b implements f0.b0 {
        b() {
        }

        @Override // f0.b0
        public boolean a(View view, b0.a aVar) {
            boolean z5 = false;
            if (!SwipeDismissBehavior.this.E(view)) {
                return false;
            }
            boolean z6 = e0.b0.B(view) == 1;
            int i6 = SwipeDismissBehavior.this.f5034e;
            if ((i6 == 0 && z6) || (i6 == 1 && !z6)) {
                z5 = true;
            }
            int width = view.getWidth();
            if (z5) {
                width = -width;
            }
            e0.b0.W(view, width);
            view.setAlpha(0.0f);
            SwipeDismissBehavior.this.getClass();
            return true;
        }
    }

    private class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f5043a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f5044b;

        c(View view, boolean z5) {
            this.f5043a = view;
            this.f5044b = z5;
        }

        @Override // java.lang.Runnable
        public void run() {
            i0.c cVar = SwipeDismissBehavior.this.f5030a;
            if (cVar != null && cVar.k(true)) {
                e0.b0.d0(this.f5043a, this);
            } else if (this.f5044b) {
                SwipeDismissBehavior.this.getClass();
            }
        }
    }

    static float F(float f6, float f7, float f8) {
        return Math.min(Math.max(f6, f7), f8);
    }

    static int G(int i6, int i7, int i8) {
        return Math.min(Math.max(i6, i7), i8);
    }

    private void H(ViewGroup viewGroup) {
        if (this.f5030a == null) {
            this.f5030a = this.f5033d ? i0.c.l(viewGroup, this.f5032c, this.f5038i) : i0.c.m(viewGroup, this.f5038i);
        }
    }

    static float I(float f6, float f7, float f8) {
        return (f8 - f6) / (f7 - f6);
    }

    private void M(View view) {
        e0.b0.f0(view, 1048576);
        if (E(view)) {
            e0.b0.h0(view, y.a.f9961y, null, new b());
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        i0.c cVar = this.f5030a;
        if (cVar == null) {
            return false;
        }
        cVar.z(motionEvent);
        return true;
    }

    public boolean E(View view) {
        return true;
    }

    public void J(float f6) {
        this.f5037h = F(0.0f, f6, 1.0f);
    }

    public void K(float f6) {
        this.f5036g = F(0.0f, f6, 1.0f);
    }

    public void L(int i6) {
        this.f5034e = i6;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z5 = this.f5031b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z5 = coordinatorLayout.z(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f5031b = z5;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f5031b = false;
        }
        if (!z5) {
            return false;
        }
        H(coordinatorLayout);
        return this.f5030a.G(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i6) {
        boolean zL = super.l(coordinatorLayout, view, i6);
        if (e0.b0.z(view) == 0) {
            e0.b0.u0(view, 1);
            M(view);
        }
        return zL;
    }
}
