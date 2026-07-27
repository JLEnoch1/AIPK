package com.google.android.material.bottomsheet;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import d.h;
import e0.b0;
import e0.u;
import e0.v0;
import f0.y;
import h3.g;
import okio.Segment;
import u2.i;

/* JADX INFO: loaded from: classes.dex */
public class a extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BottomSheetBehavior f5098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private FrameLayout f5099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CoordinatorLayout f5100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private FrameLayout f5101g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f5102h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f5103i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f5104j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f5105k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private BottomSheetBehavior.g f5106l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f5107m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private BottomSheetBehavior.g f5108n;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.a$a, reason: collision with other inner class name */
    class C0046a implements u {
        C0046a() {
        }

        @Override // e0.u
        public v0 a(View view, v0 v0Var) {
            if (a.this.f5106l != null) {
                a.this.f5098d.i0(a.this.f5106l);
            }
            if (v0Var != null) {
                a aVar = a.this;
                aVar.f5106l = new f(aVar.f5101g, v0Var, null);
                a.this.f5098d.S(a.this.f5106l);
            }
            return v0Var;
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a aVar = a.this;
            if (aVar.f5103i && aVar.isShowing() && a.this.o()) {
                a.this.cancel();
            }
        }
    }

    class c extends e0.a {
        c() {
        }

        @Override // e0.a
        public void g(View view, y yVar) {
            boolean z5;
            super.g(view, yVar);
            if (a.this.f5103i) {
                yVar.a(1048576);
                z5 = true;
            } else {
                z5 = false;
            }
            yVar.b0(z5);
        }

        @Override // e0.a
        public boolean j(View view, int i6, Bundle bundle) {
            if (i6 == 1048576) {
                a aVar = a.this;
                if (aVar.f5103i) {
                    aVar.cancel();
                    return true;
                }
            }
            return super.j(view, i6, bundle);
        }
    }

    class d implements View.OnTouchListener {
        d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    class e extends BottomSheetBehavior.g {
        e() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void a(View view, float f6) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void b(View view, int i6) {
            if (i6 == 5) {
                a.this.cancel();
            }
        }
    }

    private static class f extends BottomSheetBehavior.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f5114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f5115b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v0 f5116c;

        private f(View view, v0 v0Var) {
            int color;
            this.f5116c = v0Var;
            boolean z5 = Build.VERSION.SDK_INT >= 23 && (view.getSystemUiVisibility() & Segment.SIZE) != 0;
            this.f5115b = z5;
            g gVarE0 = BottomSheetBehavior.c0(view).e0();
            ColorStateList colorStateListX = gVarE0 != null ? gVarE0.x() : b0.s(view);
            if (colorStateListX != null) {
                color = colorStateListX.getDefaultColor();
            } else {
                if (!(view.getBackground() instanceof ColorDrawable)) {
                    this.f5114a = z5;
                    return;
                }
                color = ((ColorDrawable) view.getBackground()).getColor();
            }
            this.f5114a = y2.a.e(color);
        }

        private void c(View view) {
            if (view.getTop() < this.f5116c.i()) {
                a.n(view, this.f5114a);
                view.setPadding(view.getPaddingLeft(), this.f5116c.i() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
            } else if (view.getTop() != 0) {
                a.n(view, this.f5115b);
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void a(View view, float f6) {
            c(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void b(View view, int i6) {
            c(view);
        }

        /* synthetic */ f(View view, v0 v0Var, C0046a c0046a) {
            this(view, v0Var);
        }
    }

    public a(Context context, int i6) {
        super(context, b(context, i6));
        this.f5103i = true;
        this.f5104j = true;
        this.f5108n = new e();
        e(1);
        this.f5107m = getContext().getTheme().obtainStyledAttributes(new int[]{u2.a.f13713p}).getBoolean(0, false);
    }

    private static int b(Context context, int i6) {
        if (i6 != 0) {
            return i6;
        }
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(u2.a.f13699b, typedValue, true) ? typedValue.resourceId : i.f13834b;
    }

    private FrameLayout l() {
        if (this.f5099e == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), u2.g.f13790a, null);
            this.f5099e = frameLayout;
            this.f5100f = (CoordinatorLayout) frameLayout.findViewById(u2.e.f13766d);
            FrameLayout frameLayout2 = (FrameLayout) this.f5099e.findViewById(u2.e.f13767e);
            this.f5101g = frameLayout2;
            BottomSheetBehavior bottomSheetBehaviorC0 = BottomSheetBehavior.c0(frameLayout2);
            this.f5098d = bottomSheetBehaviorC0;
            bottomSheetBehaviorC0.S(this.f5108n);
            this.f5098d.r0(this.f5103i);
        }
        return this.f5099e;
    }

    public static void n(View view, boolean z5) {
        if (Build.VERSION.SDK_INT >= 23) {
            int systemUiVisibility = view.getSystemUiVisibility();
            view.setSystemUiVisibility(z5 ? systemUiVisibility | Segment.SIZE : systemUiVisibility & (-8193));
        }
    }

    private View p(int i6, View view, ViewGroup.LayoutParams layoutParams) {
        l();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f5099e.findViewById(u2.e.f13766d);
        if (i6 != 0 && view == null) {
            view = getLayoutInflater().inflate(i6, (ViewGroup) coordinatorLayout, false);
        }
        if (this.f5107m) {
            b0.w0(this.f5101g, new C0046a());
        }
        this.f5101g.removeAllViews();
        FrameLayout frameLayout = this.f5101g;
        if (layoutParams == null) {
            frameLayout.addView(view);
        } else {
            frameLayout.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(u2.e.Y).setOnClickListener(new b());
        b0.l0(this.f5101g, new c());
        this.f5101g.setOnTouchListener(new d());
        return this.f5099e;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        BottomSheetBehavior bottomSheetBehaviorM = m();
        if (!this.f5102h || bottomSheetBehaviorM.f0() == 5) {
            super.cancel();
        } else {
            bottomSheetBehaviorM.x0(5);
        }
    }

    public BottomSheetBehavior m() {
        if (this.f5098d == null) {
            l();
        }
        return this.f5098d;
    }

    boolean o() {
        if (!this.f5105k) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            this.f5104j = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.f5105k = true;
        }
        return this.f5104j;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z5 = this.f5107m && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.f5099e;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z5);
            }
            CoordinatorLayout coordinatorLayout = this.f5100f;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z5);
            }
            if (z5) {
                window.getDecorView().setSystemUiVisibility(768);
            }
        }
    }

    @Override // d.h, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            int i6 = Build.VERSION.SDK_INT;
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            if (i6 < 23) {
                window.addFlags(67108864);
            }
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.f5098d;
        if (bottomSheetBehavior == null || bottomSheetBehavior.f0() != 5) {
            return;
        }
        this.f5098d.x0(4);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z5) {
        super.setCancelable(z5);
        if (this.f5103i != z5) {
            this.f5103i = z5;
            BottomSheetBehavior bottomSheetBehavior = this.f5098d;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.r0(z5);
            }
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z5) {
        super.setCanceledOnTouchOutside(z5);
        if (z5 && !this.f5103i) {
            this.f5103i = true;
        }
        this.f5104j = z5;
        this.f5105k = true;
    }

    @Override // d.h, android.app.Dialog
    public void setContentView(int i6) {
        super.setContentView(p(i6, null, null));
    }

    @Override // d.h, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(p(0, view, null));
    }

    @Override // d.h, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(p(0, view, layoutParams));
    }
}
