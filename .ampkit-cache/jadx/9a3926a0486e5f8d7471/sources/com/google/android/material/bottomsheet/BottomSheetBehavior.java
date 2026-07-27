package com.google.android.material.bottomsheet;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.internal.l;
import e0.v0;
import f0.b0;
import f0.y;
import h3.k;
import i0.c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import u2.j;

/* JADX INFO: loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.b {
    private static final int Y = u2.i.f13836d;
    float A;
    int B;
    float C;
    boolean D;
    private boolean E;
    private boolean F;
    int G;
    i0.c H;
    private boolean I;
    private int J;
    private boolean K;
    private int L;
    int M;
    int N;
    WeakReference O;
    WeakReference P;
    private final ArrayList Q;
    private VelocityTracker R;
    int S;
    private int T;
    boolean U;
    private Map V;
    private int W;
    private final c.AbstractC0176c X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f5054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f5058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f5059i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private h3.g f5060j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f5061k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5062l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f5063m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f5064n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f5065o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f5066p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f5067q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f5068r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f5069s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private k f5070t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f5071u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private i f5072v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ValueAnimator f5073w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f5074x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f5075y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f5076z;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f5077a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup.LayoutParams f5078b;

        a(View view, ViewGroup.LayoutParams layoutParams) {
            this.f5077a = view;
            this.f5078b = layoutParams;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5077a.setLayoutParams(this.f5078b);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f5080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5081b;

        b(View view, int i6) {
            this.f5080a = view;
            this.f5081b = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.A0(this.f5080a, this.f5081b);
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f5060j != null) {
                BottomSheetBehavior.this.f5060j.V(fFloatValue);
            }
        }
    }

    class d implements l.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f5084a;

        d(boolean z5) {
            this.f5084a = z5;
        }

        @Override // com.google.android.material.internal.l.c
        public v0 a(View view, v0 v0Var, l.d dVar) {
            BottomSheetBehavior.this.f5069s = v0Var.i();
            boolean zD = l.d(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.f5064n) {
                BottomSheetBehavior.this.f5068r = v0Var.f();
                paddingBottom = dVar.f5444d + BottomSheetBehavior.this.f5068r;
            }
            if (BottomSheetBehavior.this.f5065o) {
                paddingLeft = (zD ? dVar.f5443c : dVar.f5441a) + v0Var.g();
            }
            if (BottomSheetBehavior.this.f5066p) {
                paddingRight = (zD ? dVar.f5441a : dVar.f5443c) + v0Var.h();
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.f5084a) {
                BottomSheetBehavior.this.f5062l = v0Var.e().f14106d;
            }
            if (BottomSheetBehavior.this.f5064n || this.f5084a) {
                BottomSheetBehavior.this.H0(false);
            }
            return v0Var;
        }
    }

    class e extends c.AbstractC0176c {
        e() {
        }

        private boolean n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.N + bottomSheetBehavior.d0()) / 2;
        }

        @Override // i0.c.AbstractC0176c
        public int a(View view, int i6, int i7) {
            return view.getLeft();
        }

        @Override // i0.c.AbstractC0176c
        public int b(View view, int i6, int i7) {
            int iD0 = BottomSheetBehavior.this.d0();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return z.a.b(i6, iD0, bottomSheetBehavior.D ? bottomSheetBehavior.N : bottomSheetBehavior.B);
        }

        @Override // i0.c.AbstractC0176c
        public int e(View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.D ? bottomSheetBehavior.N : bottomSheetBehavior.B;
        }

        @Override // i0.c.AbstractC0176c
        public void j(int i6) {
            if (i6 == 1 && BottomSheetBehavior.this.F) {
                BottomSheetBehavior.this.y0(1);
            }
        }

        @Override // i0.c.AbstractC0176c
        public void k(View view, int i6, int i7, int i8, int i9) {
            BottomSheetBehavior.this.a0(i7);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x0078, code lost:
        
            if (java.lang.Math.abs(r6.getTop() - r5.f5086a.d0()) < java.lang.Math.abs(r6.getTop() - r5.f5086a.f5076z)) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x007a, code lost:
        
            r7 = r5.f5086a.d0();
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00de, code lost:
        
            if (java.lang.Math.abs(r7 - r5.f5086a.f5075y) < java.lang.Math.abs(r7 - r5.f5086a.B)) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00f0, code lost:
        
            if (r7 < java.lang.Math.abs(r7 - r8.B)) goto L28;
         */
        @Override // i0.c.AbstractC0176c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void l(View view, float f6, float f7) {
            int iD0;
            int i6 = 6;
            if (f7 < 0.0f) {
                if (BottomSheetBehavior.this.f5052b) {
                    iD0 = BottomSheetBehavior.this.f5075y;
                } else {
                    int top = view.getTop();
                    BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                    int i7 = bottomSheetBehavior.f5076z;
                    if (top > i7) {
                        iD0 = i7;
                    } else {
                        iD0 = bottomSheetBehavior.d0();
                    }
                }
                i6 = 3;
            } else {
                BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                if (bottomSheetBehavior2.D && bottomSheetBehavior2.C0(view, f7)) {
                    if ((Math.abs(f6) >= Math.abs(f7) || f7 <= 500.0f) && !n(view)) {
                        if (!BottomSheetBehavior.this.f5052b) {
                        }
                        iD0 = BottomSheetBehavior.this.f5075y;
                        i6 = 3;
                    } else {
                        iD0 = BottomSheetBehavior.this.N;
                        i6 = 5;
                    }
                } else if (f7 == 0.0f || Math.abs(f6) > Math.abs(f7)) {
                    int top2 = view.getTop();
                    if (!BottomSheetBehavior.this.f5052b) {
                        BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                        int i8 = bottomSheetBehavior3.f5076z;
                        if (top2 >= i8) {
                            if (Math.abs(top2 - i8) < Math.abs(top2 - BottomSheetBehavior.this.B)) {
                            }
                        }
                        iD0 = BottomSheetBehavior.this.f5076z;
                    }
                    iD0 = BottomSheetBehavior.this.B;
                    i6 = 4;
                } else {
                    if (!BottomSheetBehavior.this.f5052b) {
                        int top3 = view.getTop();
                        if (Math.abs(top3 - BottomSheetBehavior.this.f5076z) < Math.abs(top3 - BottomSheetBehavior.this.B)) {
                            iD0 = BottomSheetBehavior.this.f5076z;
                        }
                    }
                    iD0 = BottomSheetBehavior.this.B;
                    i6 = 4;
                }
            }
            BottomSheetBehavior.this.D0(view, i6, iD0, true);
        }

        @Override // i0.c.AbstractC0176c
        public boolean m(View view, int i6) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i7 = bottomSheetBehavior.G;
            if (i7 == 1 || bottomSheetBehavior.U) {
                return false;
            }
            if (i7 == 3 && bottomSheetBehavior.S == i6) {
                WeakReference weakReference = bottomSheetBehavior.P;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            WeakReference weakReference2 = BottomSheetBehavior.this.O;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    class f implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f5087a;

        f(int i6) {
            this.f5087a = i6;
        }

        @Override // f0.b0
        public boolean a(View view, b0.a aVar) {
            BottomSheetBehavior.this.x0(this.f5087a);
            return true;
        }
    }

    public static abstract class g {
        public abstract void a(View view, float f6);

        public abstract void b(View view, int i6);
    }

    protected static class h extends h0.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f5089c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f5090d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f5091e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f5092f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f5093g;

        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel) {
                return new h(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public h[] newArray(int i6) {
                return new h[i6];
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f5089c = parcel.readInt();
            this.f5090d = parcel.readInt();
            this.f5091e = parcel.readInt() == 1;
            this.f5092f = parcel.readInt() == 1;
            this.f5093g = parcel.readInt() == 1;
        }

        @Override // h0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f5089c);
            parcel.writeInt(this.f5090d);
            parcel.writeInt(this.f5091e ? 1 : 0);
            parcel.writeInt(this.f5092f ? 1 : 0);
            parcel.writeInt(this.f5093g ? 1 : 0);
        }

        public h(Parcelable parcelable, BottomSheetBehavior bottomSheetBehavior) {
            super(parcelable);
            this.f5089c = bottomSheetBehavior.G;
            this.f5090d = bottomSheetBehavior.f5055e;
            this.f5091e = bottomSheetBehavior.f5052b;
            this.f5092f = bottomSheetBehavior.D;
            this.f5093g = bottomSheetBehavior.E;
        }
    }

    private class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f5094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f5095b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f5096c;

        i(View view, int i6) {
            this.f5094a = view;
            this.f5096c = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            i0.c cVar = BottomSheetBehavior.this.H;
            if (cVar == null || !cVar.k(true)) {
                BottomSheetBehavior.this.y0(this.f5096c);
            } else {
                e0.b0.d0(this.f5094a, this);
            }
            this.f5095b = false;
        }
    }

    public BottomSheetBehavior() {
        this.f5051a = 0;
        this.f5052b = true;
        this.f5053c = false;
        this.f5061k = -1;
        this.f5072v = null;
        this.A = 0.5f;
        this.C = -1.0f;
        this.F = true;
        this.G = 4;
        this.Q = new ArrayList();
        this.W = -1;
        this.X = new e();
    }

    private void B0(int i6) {
        View view = (View) this.O.get();
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested() && e0.b0.Q(view)) {
            view.post(new b(view, i6));
        } else {
            A0(view, i6);
        }
    }

    private void E0() {
        View view;
        int i6;
        y.a aVar;
        WeakReference weakReference = this.O;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        e0.b0.f0(view, 524288);
        e0.b0.f0(view, 262144);
        e0.b0.f0(view, 1048576);
        int i7 = this.W;
        if (i7 != -1) {
            e0.b0.f0(view, i7);
        }
        if (!this.f5052b && this.G != 6) {
            this.W = R(view, u2.h.f13809a, 6);
        }
        if (this.D && this.G != 5) {
            j0(view, y.a.f9961y, 5);
        }
        int i8 = this.G;
        if (i8 == 3) {
            i6 = this.f5052b ? 4 : 6;
            aVar = y.a.f9960x;
        } else {
            if (i8 != 4) {
                if (i8 != 6) {
                    return;
                }
                j0(view, y.a.f9960x, 4);
                j0(view, y.a.f9959w, 3);
                return;
            }
            i6 = this.f5052b ? 3 : 6;
            aVar = y.a.f9959w;
        }
        j0(view, aVar, i6);
    }

    private void F0(int i6) {
        ValueAnimator valueAnimator;
        if (i6 == 2) {
            return;
        }
        boolean z5 = i6 == 3;
        if (this.f5071u != z5) {
            this.f5071u = z5;
            if (this.f5060j == null || (valueAnimator = this.f5073w) == null) {
                return;
            }
            if (valueAnimator.isRunning()) {
                this.f5073w.reverse();
                return;
            }
            float f6 = z5 ? 0.0f : 1.0f;
            this.f5073w.setFloatValues(1.0f - f6, f6);
            this.f5073w.start();
        }
    }

    private void G0(boolean z5) {
        Map map;
        int iIntValue;
        WeakReference weakReference = this.O;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z5) {
                if (this.V != null) {
                    return;
                } else {
                    this.V = new HashMap(childCount);
                }
            }
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = coordinatorLayout.getChildAt(i6);
                if (childAt != this.O.get()) {
                    if (z5) {
                        this.V.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.f5053c) {
                            iIntValue = 4;
                            e0.b0.u0(childAt, iIntValue);
                        }
                    } else if (this.f5053c && (map = this.V) != null && map.containsKey(childAt)) {
                        iIntValue = ((Integer) this.V.get(childAt)).intValue();
                        e0.b0.u0(childAt, iIntValue);
                    }
                }
            }
            if (!z5) {
                this.V = null;
            } else if (this.f5053c) {
                ((View) this.O.get()).sendAccessibilityEvent(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H0(boolean z5) {
        View view;
        if (this.O != null) {
            T();
            if (this.G != 4 || (view = (View) this.O.get()) == null) {
                return;
            }
            if (z5) {
                B0(this.G);
            } else {
                view.requestLayout();
            }
        }
    }

    private int R(View view, int i6, int i7) {
        return e0.b0.b(view, view.getResources().getString(i6), W(i7));
    }

    private void T() {
        int iV = V();
        if (this.f5052b) {
            this.B = Math.max(this.N - iV, this.f5075y);
        } else {
            this.B = this.N - iV;
        }
    }

    private void U() {
        this.f5076z = (int) (this.N * (1.0f - this.A));
    }

    private int V() {
        int i6;
        return this.f5056f ? Math.min(Math.max(this.f5057g, this.N - ((this.M * 9) / 16)), this.L) + this.f5068r : (this.f5063m || this.f5064n || (i6 = this.f5062l) <= 0) ? this.f5055e + this.f5068r : Math.max(this.f5055e, i6 + this.f5058h);
    }

    private b0 W(int i6) {
        return new f(i6);
    }

    private void X(Context context, AttributeSet attributeSet, boolean z5) {
        Y(context, attributeSet, z5, null);
    }

    private void Y(Context context, AttributeSet attributeSet, boolean z5, ColorStateList colorStateList) {
        if (this.f5059i) {
            this.f5070t = k.e(context, attributeSet, u2.a.f13700c, Y).m();
            h3.g gVar = new h3.g(this.f5070t);
            this.f5060j = gVar;
            gVar.K(context);
            if (z5 && colorStateList != null) {
                this.f5060j.U(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
            this.f5060j.setTint(typedValue.data);
        }
    }

    private void Z() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f5073w = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f5073w.addUpdateListener(new c());
    }

    public static BottomSheetBehavior c0(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.e)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.b bVarE = ((CoordinatorLayout.e) layoutParams).e();
        if (bVarE instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) bVarE;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    private float g0() {
        VelocityTracker velocityTracker = this.R;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f5054d);
        return this.R.getYVelocity(this.S);
    }

    private void j0(View view, y.a aVar, int i6) {
        e0.b0.h0(view, aVar, null, W(i6));
    }

    private void k0() {
        this.S = -1;
        VelocityTracker velocityTracker = this.R;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.R = null;
        }
    }

    private void l0(h hVar) {
        int i6 = this.f5051a;
        if (i6 == 0) {
            return;
        }
        if (i6 == -1 || (i6 & 1) == 1) {
            this.f5055e = hVar.f5090d;
        }
        if (i6 == -1 || (i6 & 2) == 2) {
            this.f5052b = hVar.f5091e;
        }
        if (i6 == -1 || (i6 & 4) == 4) {
            this.D = hVar.f5092f;
        }
        if (i6 == -1 || (i6 & 8) == 8) {
            this.E = hVar.f5093g;
        }
    }

    private void z0(View view) {
        boolean z5 = (Build.VERSION.SDK_INT < 29 || h0() || this.f5056f) ? false : true;
        if (this.f5064n || this.f5065o || this.f5066p || z5) {
            l.a(view, new d(z5));
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i6, int i7) {
        this.J = 0;
        this.K = false;
        return (i6 & 2) != 0;
    }

    void A0(View view, int i6) {
        int iD0;
        int i7;
        if (i6 == 4) {
            iD0 = this.B;
        } else if (i6 == 6) {
            iD0 = this.f5076z;
            if (this.f5052b && iD0 <= (i7 = this.f5075y)) {
                iD0 = i7;
                i6 = 3;
            }
        } else if (i6 == 3) {
            iD0 = d0();
        } else {
            if (!this.D || i6 != 5) {
                throw new IllegalArgumentException("Illegal state argument: " + i6);
            }
            iD0 = this.N;
        }
        D0(view, i6, iD0, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x007a, code lost:
    
        if (r3 < java.lang.Math.abs(r3 - r2.B)) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008a, code lost:
    
        if (java.lang.Math.abs(r3 - r1) < java.lang.Math.abs(r3 - r2.B)) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a8, code lost:
    
        if (java.lang.Math.abs(r3 - r2.f5076z) < java.lang.Math.abs(r3 - r2.B)) goto L47;
     */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C(CoordinatorLayout coordinatorLayout, View view, View view2, int i6) {
        int iD0;
        int i7 = 3;
        if (view.getTop() == d0()) {
            y0(3);
            return;
        }
        WeakReference weakReference = this.P;
        if (weakReference != null && view2 == weakReference.get() && this.K) {
            if (this.J > 0) {
                if (!this.f5052b) {
                    int top = view.getTop();
                    int i8 = this.f5076z;
                    if (top > i8) {
                        iD0 = i8;
                        i7 = 6;
                    }
                    iD0 = d0();
                }
                iD0 = this.f5075y;
            } else if (this.D && C0(view, g0())) {
                iD0 = this.N;
                i7 = 5;
            } else if (this.J == 0) {
                int top2 = view.getTop();
                if (!this.f5052b) {
                    int i9 = this.f5076z;
                    if (top2 < i9) {
                    }
                    iD0 = this.f5076z;
                    i7 = 6;
                } else if (Math.abs(top2 - this.f5075y) < Math.abs(top2 - this.B)) {
                    iD0 = this.f5075y;
                }
                iD0 = this.B;
                i7 = 4;
            } else {
                if (!this.f5052b) {
                    int top3 = view.getTop();
                }
                iD0 = this.B;
                i7 = 4;
            }
            D0(view, i7, iD0, false);
            this.K = false;
        }
    }

    boolean C0(View view, float f6) {
        if (this.E) {
            return true;
        }
        if (view.getTop() < this.B) {
            return false;
        }
        return Math.abs((((float) view.getTop()) + (f6 * 0.1f)) - ((float) this.B)) / ((float) V()) > 0.5f;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.G == 1 && actionMasked == 0) {
            return true;
        }
        i0.c cVar = this.H;
        if (cVar != null) {
            cVar.z(motionEvent);
        }
        if (actionMasked == 0) {
            k0();
        }
        if (this.R == null) {
            this.R = VelocityTracker.obtain();
        }
        this.R.addMovement(motionEvent);
        if (this.H != null && actionMasked == 2 && !this.I && Math.abs(this.T - motionEvent.getY()) > this.H.u()) {
            this.H.b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.I;
    }

    void D0(View view, int i6, int i7, boolean z5) {
        i0.c cVar = this.H;
        if (!(cVar != null && (!z5 ? !cVar.H(view, view.getLeft(), i7) : !cVar.F(view.getLeft(), i7)))) {
            y0(i6);
            return;
        }
        y0(2);
        F0(i6);
        if (this.f5072v == null) {
            this.f5072v = new i(view, i6);
        }
        if (this.f5072v.f5095b) {
            this.f5072v.f5096c = i6;
            return;
        }
        i iVar = this.f5072v;
        iVar.f5096c = i6;
        e0.b0.d0(view, iVar);
        this.f5072v.f5095b = true;
    }

    public void S(g gVar) {
        if (this.Q.contains(gVar)) {
            return;
        }
        this.Q.add(gVar);
    }

    void a0(int i6) {
        float f6;
        float fD0;
        View view = (View) this.O.get();
        if (view == null || this.Q.isEmpty()) {
            return;
        }
        int i7 = this.B;
        if (i6 > i7 || i7 == d0()) {
            int i8 = this.B;
            f6 = i8 - i6;
            fD0 = this.N - i8;
        } else {
            int i9 = this.B;
            f6 = i9 - i6;
            fD0 = i9 - d0();
        }
        float f7 = f6 / fD0;
        for (int i10 = 0; i10 < this.Q.size(); i10++) {
            ((g) this.Q.get(i10)).a(view, f7);
        }
    }

    View b0(View view) {
        if (e0.b0.S(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View viewB0 = b0(viewGroup.getChildAt(i6));
            if (viewB0 != null) {
                return viewB0;
            }
        }
        return null;
    }

    public int d0() {
        if (this.f5052b) {
            return this.f5075y;
        }
        return Math.max(this.f5074x, this.f5067q ? 0 : this.f5069s);
    }

    h3.g e0() {
        return this.f5060j;
    }

    public int f0() {
        return this.G;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void g(CoordinatorLayout.e eVar) {
        super.g(eVar);
        this.O = null;
        this.H = null;
    }

    public boolean h0() {
        return this.f5063m;
    }

    public void i0(g gVar) {
        this.Q.remove(gVar);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void j() {
        super.j();
        this.O = null;
        this.H = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        i0.c cVar;
        if (!view.isShown() || !this.F) {
            this.I = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            k0();
        }
        if (this.R == null) {
            this.R = VelocityTracker.obtain();
        }
        this.R.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x5 = (int) motionEvent.getX();
            this.T = (int) motionEvent.getY();
            if (this.G != 2) {
                WeakReference weakReference = this.P;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.z(view2, x5, this.T)) {
                    this.S = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.U = true;
                }
            }
            this.I = this.S == -1 && !coordinatorLayout.z(view, x5, this.T);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.U = false;
            this.S = -1;
            if (this.I) {
                this.I = false;
                return false;
            }
        }
        if (!this.I && (cVar = this.H) != null && cVar.G(motionEvent)) {
            return true;
        }
        WeakReference weakReference2 = this.P;
        View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
        return (actionMasked != 2 || view3 == null || this.I || this.G == 1 || coordinatorLayout.z(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.H == null || Math.abs(((float) this.T) - motionEvent.getY()) <= ((float) this.H.u())) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean l(CoordinatorLayout coordinatorLayout, View view, int i6) {
        int iD0;
        h3.g gVar;
        if (e0.b0.y(coordinatorLayout) && !e0.b0.y(view)) {
            view.setFitsSystemWindows(true);
        }
        if (this.O == null) {
            this.f5057g = coordinatorLayout.getResources().getDimensionPixelSize(u2.c.f13730a);
            z0(view);
            this.O = new WeakReference(view);
            if (this.f5059i && (gVar = this.f5060j) != null) {
                e0.b0.o0(view, gVar);
            }
            h3.g gVar2 = this.f5060j;
            if (gVar2 != null) {
                float fW = this.C;
                if (fW == -1.0f) {
                    fW = e0.b0.w(view);
                }
                gVar2.T(fW);
                boolean z5 = this.G == 3;
                this.f5071u = z5;
                this.f5060j.V(z5 ? 0.0f : 1.0f);
            }
            E0();
            if (e0.b0.z(view) == 0) {
                e0.b0.u0(view, 1);
            }
            int measuredWidth = view.getMeasuredWidth();
            int i7 = this.f5061k;
            if (measuredWidth > i7 && i7 != -1) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = this.f5061k;
                view.post(new a(view, layoutParams));
            }
        }
        if (this.H == null) {
            this.H = i0.c.m(coordinatorLayout, this.X);
        }
        int top = view.getTop();
        coordinatorLayout.G(view, i6);
        this.M = coordinatorLayout.getWidth();
        this.N = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.L = height;
        int i8 = this.N;
        int i9 = i8 - height;
        int i10 = this.f5069s;
        if (i9 < i10) {
            if (this.f5067q) {
                this.L = i8;
            } else {
                this.L = i8 - i10;
            }
        }
        this.f5075y = Math.max(0, i8 - this.L);
        U();
        T();
        int i11 = this.G;
        if (i11 == 3) {
            iD0 = d0();
        } else if (i11 == 6) {
            iD0 = this.f5076z;
        } else if (this.D && i11 == 5) {
            iD0 = this.N;
        } else {
            if (i11 != 4) {
                if (i11 == 1 || i11 == 2) {
                    e0.b0.X(view, top - view.getTop());
                }
                this.P = new WeakReference(b0(view));
                return true;
            }
            iD0 = this.B;
        }
        e0.b0.X(view, iD0);
        this.P = new WeakReference(b0(view));
        return true;
    }

    public void m0(boolean z5) {
        this.F = z5;
    }

    public void n0(int i6) {
        if (i6 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.f5074x = i6;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean o(CoordinatorLayout coordinatorLayout, View view, View view2, float f6, float f7) {
        WeakReference weakReference = this.P;
        if (weakReference == null || view2 != weakReference.get()) {
            return false;
        }
        return this.G != 3 || super.o(coordinatorLayout, view, view2, f6, f7);
    }

    public void o0(boolean z5) {
        if (this.f5052b == z5) {
            return;
        }
        this.f5052b = z5;
        if (this.O != null) {
            T();
        }
        y0((this.f5052b && this.G == 6) ? 3 : this.G);
        E0();
    }

    public void p0(boolean z5) {
        this.f5063m = z5;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i6, int i7, int[] iArr, int i8) {
        int i9;
        if (i8 == 1) {
            return;
        }
        WeakReference weakReference = this.P;
        if (view2 != (weakReference != null ? (View) weakReference.get() : null)) {
            return;
        }
        int top = view.getTop();
        int i10 = top - i7;
        if (i7 > 0) {
            if (i10 < d0()) {
                int iD0 = top - d0();
                iArr[1] = iD0;
                e0.b0.X(view, -iD0);
                i9 = 3;
                y0(i9);
            } else {
                if (!this.F) {
                    return;
                }
                iArr[1] = i7;
                e0.b0.X(view, -i7);
                y0(1);
            }
        } else if (i7 < 0 && !view2.canScrollVertically(-1)) {
            int i11 = this.B;
            if (i10 > i11 && !this.D) {
                int i12 = top - i11;
                iArr[1] = i12;
                e0.b0.X(view, -i12);
                i9 = 4;
                y0(i9);
            } else {
                if (!this.F) {
                    return;
                }
                iArr[1] = i7;
                e0.b0.X(view, -i7);
                y0(1);
            }
        }
        a0(view.getTop());
        this.J = i7;
        this.K = true;
    }

    public void q0(float f6) {
        if (f6 <= 0.0f || f6 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.A = f6;
        if (this.O != null) {
            U();
        }
    }

    public void r0(boolean z5) {
        if (this.D != z5) {
            this.D = z5;
            if (!z5 && this.G == 5) {
                x0(4);
            }
            E0();
        }
    }

    public void s0(int i6) {
        this.f5061k = i6;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void t(CoordinatorLayout coordinatorLayout, View view, View view2, int i6, int i7, int i8, int i9, int i10, int[] iArr) {
    }

    public void t0(int i6) {
        u0(i6, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u0(int i6, boolean z5) {
        boolean z6 = true;
        if (i6 == -1) {
            if (this.f5056f) {
                z6 = false;
            } else {
                this.f5056f = true;
            }
        } else if (this.f5056f || this.f5055e != i6) {
            this.f5056f = false;
            this.f5055e = Math.max(0, i6);
        }
        if (z6) {
            H0(z5);
        }
    }

    public void v0(int i6) {
        this.f5051a = i6;
    }

    public void w0(boolean z5) {
        this.E = z5;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public void x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        h hVar = (h) parcelable;
        super.x(coordinatorLayout, view, hVar.e());
        l0(hVar);
        int i6 = hVar.f5089c;
        if (i6 == 1 || i6 == 2) {
            i6 = 4;
        }
        this.G = i6;
    }

    public void x0(int i6) {
        if (i6 == this.G) {
            return;
        }
        if (this.O != null) {
            B0(i6);
            return;
        }
        if (i6 == 4 || i6 == 3 || i6 == 6 || (this.D && i6 == 5)) {
            this.G = i6;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public Parcelable y(CoordinatorLayout coordinatorLayout, View view) {
        return new h(super.y(coordinatorLayout, view), this);
    }

    void y0(int i6) {
        View view;
        if (this.G == i6) {
            return;
        }
        this.G = i6;
        WeakReference weakReference = this.O;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        if (i6 == 3) {
            G0(true);
        } else if (i6 == 6 || i6 == 5 || i6 == 4) {
            G0(false);
        }
        F0(i6);
        for (int i7 = 0; i7 < this.Q.size(); i7++) {
            ((g) this.Q.get(i7)).b(view, i6);
        }
        E0();
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i6;
        super(context, attributeSet);
        this.f5051a = 0;
        this.f5052b = true;
        this.f5053c = false;
        this.f5061k = -1;
        this.f5072v = null;
        this.A = 0.5f;
        this.C = -1.0f;
        this.F = true;
        this.G = 4;
        this.Q = new ArrayList();
        this.W = -1;
        this.X = new e();
        this.f5058h = context.getResources().getDimensionPixelSize(u2.c.J);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f13994w);
        this.f5059i = typedArrayObtainStyledAttributes.hasValue(j.N);
        int i7 = j.f14012z;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i7);
        if (zHasValue) {
            Y(context, attributeSet, zHasValue, e3.c.a(context, typedArrayObtainStyledAttributes, i7));
        } else {
            X(context, attributeSet, zHasValue);
        }
        Z();
        this.C = typedArrayObtainStyledAttributes.getDimension(j.f14006y, -1.0f);
        int i8 = j.f14000x;
        if (typedArrayObtainStyledAttributes.hasValue(i8)) {
            s0(typedArrayObtainStyledAttributes.getDimensionPixelSize(i8, -1));
        }
        int i9 = j.F;
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(i9);
        if (typedValuePeekValue == null || (i6 = typedValuePeekValue.data) != -1) {
            t0(typedArrayObtainStyledAttributes.getDimensionPixelSize(i9, -1));
        } else {
            t0(i6);
        }
        r0(typedArrayObtainStyledAttributes.getBoolean(j.E, false));
        p0(typedArrayObtainStyledAttributes.getBoolean(j.I, false));
        o0(typedArrayObtainStyledAttributes.getBoolean(j.C, true));
        w0(typedArrayObtainStyledAttributes.getBoolean(j.H, false));
        m0(typedArrayObtainStyledAttributes.getBoolean(j.A, true));
        v0(typedArrayObtainStyledAttributes.getInt(j.G, 0));
        q0(typedArrayObtainStyledAttributes.getFloat(j.D, 0.5f));
        int i10 = j.B;
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(i10);
        n0((typedValuePeekValue2 == null || typedValuePeekValue2.type != 16) ? typedArrayObtainStyledAttributes.getDimensionPixelOffset(i10, 0) : typedValuePeekValue2.data);
        this.f5064n = typedArrayObtainStyledAttributes.getBoolean(j.J, false);
        this.f5065o = typedArrayObtainStyledAttributes.getBoolean(j.K, false);
        this.f5066p = typedArrayObtainStyledAttributes.getBoolean(j.L, false);
        this.f5067q = typedArrayObtainStyledAttributes.getBoolean(j.M, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f5054d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
