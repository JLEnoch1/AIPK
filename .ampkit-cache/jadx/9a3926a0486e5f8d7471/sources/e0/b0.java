package e0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import e0.a;
import e0.v0;
import f0.y;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Field f9536c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static ThreadLocal f9538e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicInteger f9534a = new AtomicInteger(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static WeakHashMap f9535b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f9537d = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f9539f = {s.b.f13295b, s.b.f13296c, s.b.f13307n, s.b.f13318y, s.b.B, s.b.C, s.b.D, s.b.E, s.b.F, s.b.G, s.b.f13297d, s.b.f13298e, s.b.f13299f, s.b.f13300g, s.b.f13301h, s.b.f13302i, s.b.f13303j, s.b.f13304k, s.b.f13305l, s.b.f13306m, s.b.f13308o, s.b.f13309p, s.b.f13310q, s.b.f13311r, s.b.f13312s, s.b.f13313t, s.b.f13314u, s.b.f13315v, s.b.f13316w, s.b.f13317x, s.b.f13319z, s.b.A};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final v f9540g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static f f9541h = new f();

    class a implements v {
        a() {
        }
    }

    class b extends g {
        b(int i6, Class cls, int i7) {
            super(i6, cls, i7);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // e0.b0.g
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Boolean d(View view) {
            return Boolean.valueOf(view.isScreenReaderFocusable());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // e0.b0.g
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void e(View view, Boolean bool) {
            view.setScreenReaderFocusable(bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // e0.b0.g
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean h(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    class c extends g {
        c(int i6, Class cls, int i7, int i8) {
            super(i6, cls, i7, i8);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // e0.b0.g
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public CharSequence d(View view) {
            return view.getAccessibilityPaneTitle();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // e0.b0.g
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void e(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // e0.b0.g
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean h(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    class d extends g {
        d(int i6, Class cls, int i7, int i8) {
            super(i6, cls, i7, i8);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // e0.b0.g
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public CharSequence d(View view) {
            return view.getStateDescription();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // e0.b0.g
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void e(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // e0.b0.g
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean h(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    class e extends g {
        e(int i6, Class cls, int i7) {
            super(i6, cls, i7);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // e0.b0.g
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Boolean d(View view) {
            return Boolean.valueOf(view.isAccessibilityHeading());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // e0.b0.g
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void e(View view, Boolean bool) {
            view.setAccessibilityHeading(bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // e0.b0.g
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public boolean h(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    static class f implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WeakHashMap f9542b = new WeakHashMap();

        f() {
        }

        private void a(View view, boolean z5) {
            boolean z6 = view.getVisibility() == 0;
            if (z5 != z6) {
                b0.V(view, z6 ? 16 : 32);
                this.f9542b.put(view, Boolean.valueOf(z6));
            }
        }

        private void b(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                for (Map.Entry entry : this.f9542b.entrySet()) {
                    a((View) entry.getKey(), ((Boolean) entry.getValue()).booleanValue());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            b(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    static abstract class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f9543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f9544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f9545c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f9546d;

        g(int i6, Class cls, int i7) {
            this(i6, cls, 0, i7);
        }

        private boolean b() {
            return true;
        }

        private boolean c() {
            return Build.VERSION.SDK_INT >= this.f9545c;
        }

        boolean a(Boolean bool, Boolean bool2) {
            return (bool == null ? false : bool.booleanValue()) == (bool2 == null ? false : bool2.booleanValue());
        }

        abstract Object d(View view);

        abstract void e(View view, Object obj);

        Object f(View view) {
            if (c()) {
                return d(view);
            }
            if (!b()) {
                return null;
            }
            Object tag = view.getTag(this.f9543a);
            if (this.f9544b.isInstance(tag)) {
                return tag;
            }
            return null;
        }

        void g(View view, Object obj) {
            if (c()) {
                e(view, obj);
            } else if (b() && h(f(view), obj)) {
                b0.E(view);
                view.setTag(this.f9543a, obj);
                b0.V(view, this.f9546d);
            }
        }

        abstract boolean h(Object obj, Object obj2);

        g(int i6, Class cls, int i7, int i8) {
            this.f9543a = i6;
            this.f9544b = cls;
            this.f9546d = i7;
            this.f9545c = i8;
        }
    }

    private static class h {

        class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            v0 f9547a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f9548b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ u f9549c;

            a(View view, u uVar) {
                this.f9548b = view;
                this.f9549c = uVar;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                v0 v0VarT = v0.t(windowInsets, view);
                int i6 = Build.VERSION.SDK_INT;
                if (i6 < 30) {
                    h.a(windowInsets, this.f9548b);
                    if (v0VarT.equals(this.f9547a)) {
                        return this.f9549c.a(view, v0VarT).r();
                    }
                }
                this.f9547a = v0VarT;
                v0 v0VarA = this.f9549c.a(view, v0VarT);
                if (i6 >= 30) {
                    return v0VarA.r();
                }
                b0.i0(view);
                return v0VarA.r();
            }
        }

        static void a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(s.b.Q);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        static v0 b(View view, v0 v0Var, Rect rect) {
            WindowInsets windowInsetsR = v0Var.r();
            if (windowInsetsR != null) {
                return v0.t(view.computeSystemWindowInsets(windowInsetsR, rect), view);
            }
            rect.setEmpty();
            return v0Var;
        }

        public static v0 c(View view) {
            return v0.a.a(view);
        }

        static void d(View view, u uVar) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(s.b.L, uVar);
            }
            if (uVar == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(s.b.Q));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, uVar));
            }
        }
    }

    private static class i {
        public static v0 a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            v0 v0VarS = v0.s(rootWindowInsets);
            v0VarS.p(v0VarS);
            v0VarS.d(view.getRootView());
            return v0VarS;
        }
    }

    private static class j {
        static void a(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i6, int i7) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i6, i7);
        }
    }

    static class k {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final ArrayList f9550d = new ArrayList();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakHashMap f9551a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SparseArray f9552b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WeakReference f9553c = null;

        k() {
        }

        static k a(View view) {
            int i6 = s.b.O;
            k kVar = (k) view.getTag(i6);
            if (kVar != null) {
                return kVar;
            }
            k kVar2 = new k();
            view.setTag(i6, kVar2);
            return kVar2;
        }

        private View c(View view, KeyEvent keyEvent) {
            WeakHashMap weakHashMap = this.f9551a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewC = c(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewC != null) {
                            return viewC;
                        }
                    }
                }
                if (e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        private SparseArray d() {
            if (this.f9552b == null) {
                this.f9552b = new SparseArray();
            }
            return this.f9552b;
        }

        private boolean e(View view, KeyEvent keyEvent) {
            int size;
            ArrayList arrayList = (ArrayList) view.getTag(s.b.P);
            if (arrayList == null || arrayList.size() - 1 < 0) {
                return false;
            }
            android.support.v4.media.a.a(arrayList.get(size));
            throw null;
        }

        private void g() {
            WeakHashMap weakHashMap = this.f9551a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList = f9550d;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                if (this.f9551a == null) {
                    this.f9551a = new WeakHashMap();
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ArrayList arrayList2 = f9550d;
                    View view = (View) ((WeakReference) arrayList2.get(size)).get();
                    if (view == null) {
                        arrayList2.remove(size);
                    } else {
                        this.f9551a.put(view, Boolean.TRUE);
                        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                            this.f9551a.put((View) parent, Boolean.TRUE);
                        }
                    }
                }
            }
        }

        boolean b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                g();
            }
            View viewC = c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewC != null && !KeyEvent.isModifierKey(keyCode)) {
                    d().put(keyCode, new WeakReference(viewC));
                }
            }
            return viewC != null;
        }

        boolean f(KeyEvent keyEvent) {
            WeakReference weakReference;
            int iIndexOfKey;
            WeakReference weakReference2 = this.f9553c;
            if (weakReference2 != null && weakReference2.get() == keyEvent) {
                return false;
            }
            this.f9553c = new WeakReference(keyEvent);
            SparseArray sparseArrayD = d();
            if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArrayD.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReference = null;
            } else {
                weakReference = (WeakReference) sparseArrayD.valueAt(iIndexOfKey);
                sparseArrayD.removeAt(iIndexOfKey);
            }
            if (weakReference == null) {
                weakReference = (WeakReference) sparseArrayD.get(keyEvent.getKeyCode());
            }
            if (weakReference == null) {
                return false;
            }
            View view = (View) weakReference.get();
            if (view != null && b0.Q(view)) {
                e(view, keyEvent);
            }
            return true;
        }
    }

    public static int A(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return view.getImportantForAutofill();
        }
        return 0;
    }

    private static void A0(View view) {
        if (z(view) == 0) {
            u0(view, 1);
        }
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            if (z((View) parent) == 4) {
                u0(view, 2);
                return;
            }
        }
    }

    public static int B(View view) {
        return view.getLayoutDirection();
    }

    private static g B0() {
        return new d(s.b.N, CharSequence.class, 64, 30);
    }

    public static int C(View view) {
        return view.getMinimumHeight();
    }

    public static void C0(View view) {
        view.stopNestedScroll();
    }

    public static int D(View view) {
        return view.getMinimumWidth();
    }

    private static void D0(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    static e0.a E(View view) {
        e0.a aVarL = l(view);
        if (aVarL == null) {
            aVarL = new e0.a();
        }
        l0(view, aVarL);
        return aVarL;
    }

    public static int F(View view) {
        return view.getPaddingEnd();
    }

    public static int G(View view) {
        return view.getPaddingStart();
    }

    public static v0 H(View view) {
        return Build.VERSION.SDK_INT >= 23 ? i.a(view) : h.c(view);
    }

    public static final CharSequence I(View view) {
        return (CharSequence) B0().f(view);
    }

    public static String J(View view) {
        return view.getTransitionName();
    }

    public static int K(View view) {
        return view.getWindowSystemUiVisibility();
    }

    public static float L(View view) {
        return view.getZ();
    }

    public static boolean M(View view) {
        return view.hasOnClickListeners();
    }

    public static boolean N(View view) {
        return view.hasOverlappingRendering();
    }

    public static boolean O(View view) {
        return view.hasTransientState();
    }

    public static boolean P(View view) {
        Boolean bool = (Boolean) a().f(view);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static boolean Q(View view) {
        return view.isAttachedToWindow();
    }

    public static boolean R(View view) {
        return view.isLaidOut();
    }

    public static boolean S(View view) {
        return view.isNestedScrollingEnabled();
    }

    public static boolean T(View view) {
        return view.isPaddingRelative();
    }

    public static boolean U(View view) {
        Boolean bool = (Boolean) k0().f(view);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    static void V(View view, int i6) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z5 = p(view) != null && view.getVisibility() == 0;
            if (o(view) != 0 || z5) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z5 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i6);
                if (z5) {
                    accessibilityEventObtain.getText().add(p(view));
                    A0(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i6 == 32) {
                AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.setEventType(32);
                accessibilityEventObtain2.setContentChangeTypes(i6);
                accessibilityEventObtain2.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.getText().add(p(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i6);
                } catch (AbstractMethodError e6) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e6);
                }
            }
        }
    }

    public static void W(View view, int i6) {
        boolean z5;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetLeftAndRight(i6);
            return;
        }
        Rect rectX = x();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            rectX.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z5 = !rectX.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z5 = false;
        }
        e(view, i6);
        if (z5 && rectX.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(rectX);
        }
    }

    public static void X(View view, int i6) {
        boolean z5;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetTopAndBottom(i6);
            return;
        }
        Rect rectX = x();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            rectX.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z5 = !rectX.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z5 = false;
        }
        f(view, i6);
        if (z5 && rectX.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(rectX);
        }
    }

    public static v0 Y(View view, v0 v0Var) {
        WindowInsets windowInsetsR = v0Var.r();
        if (windowInsetsR != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsetsR);
            if (!windowInsetsOnApplyWindowInsets.equals(windowInsetsR)) {
                return v0.t(windowInsetsOnApplyWindowInsets, view);
            }
        }
        return v0Var;
    }

    public static void Z(View view, f0.y yVar) {
        view.onInitializeAccessibilityNodeInfo(yVar.v0());
    }

    private static g a() {
        return new e(s.b.J, Boolean.class, 28);
    }

    private static g a0() {
        return new c(s.b.K, CharSequence.class, 8, 28);
    }

    public static int b(View view, CharSequence charSequence, f0.b0 b0Var) {
        int iR = r(view);
        if (iR != -1) {
            c(view, new y.a(iR, charSequence, b0Var));
        }
        return iR;
    }

    public static boolean b0(View view, int i6, Bundle bundle) {
        return view.performAccessibilityAction(i6, bundle);
    }

    private static void c(View view, y.a aVar) {
        E(view);
        g0(aVar.b(), view);
        q(view).add(aVar);
        V(view, 0);
    }

    public static void c0(View view) {
        view.postInvalidateOnAnimation();
    }

    public static r0 d(View view) {
        if (f9535b == null) {
            f9535b = new WeakHashMap();
        }
        r0 r0Var = (r0) f9535b.get(view);
        if (r0Var != null) {
            return r0Var;
        }
        r0 r0Var2 = new r0(view);
        f9535b.put(view, r0Var2);
        return r0Var2;
    }

    public static void d0(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    private static void e(View view, int i6) {
        view.offsetLeftAndRight(i6);
        if (view.getVisibility() == 0) {
            D0(view);
            Object parent = view.getParent();
            if (parent instanceof View) {
                D0((View) parent);
            }
        }
    }

    public static void e0(View view, Runnable runnable, long j6) {
        view.postOnAnimationDelayed(runnable, j6);
    }

    private static void f(View view, int i6) {
        view.offsetTopAndBottom(i6);
        if (view.getVisibility() == 0) {
            D0(view);
            Object parent = view.getParent();
            if (parent instanceof View) {
                D0((View) parent);
            }
        }
    }

    public static void f0(View view, int i6) {
        g0(i6, view);
        V(view, 0);
    }

    public static v0 g(View view, v0 v0Var, Rect rect) {
        return h.b(view, v0Var, rect);
    }

    private static void g0(int i6, View view) {
        List listQ = q(view);
        for (int i7 = 0; i7 < listQ.size(); i7++) {
            if (((y.a) listQ.get(i7)).b() == i6) {
                listQ.remove(i7);
                return;
            }
        }
    }

    public static v0 h(View view, v0 v0Var) {
        WindowInsets windowInsetsR = v0Var.r();
        if (windowInsetsR != null) {
            WindowInsets windowInsetsDispatchApplyWindowInsets = view.dispatchApplyWindowInsets(windowInsetsR);
            if (!windowInsetsDispatchApplyWindowInsets.equals(windowInsetsR)) {
                return v0.t(windowInsetsDispatchApplyWindowInsets, view);
            }
        }
        return v0Var;
    }

    public static void h0(View view, y.a aVar, CharSequence charSequence, f0.b0 b0Var) {
        if (b0Var == null && charSequence == null) {
            f0(view, aVar.b());
        } else {
            c(view, aVar.a(charSequence, b0Var));
        }
    }

    static boolean i(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return k.a(view).b(view, keyEvent);
    }

    public static void i0(View view) {
        view.requestApplyInsets();
    }

    static boolean j(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return k.a(view).f(keyEvent);
    }

    public static void j0(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i6, int i7) {
        if (Build.VERSION.SDK_INT >= 29) {
            j.a(view, context, iArr, attributeSet, typedArray, i6, i7);
        }
    }

    public static int k() {
        return View.generateViewId();
    }

    private static g k0() {
        return new b(s.b.M, Boolean.class, 28);
    }

    public static e0.a l(View view) {
        View.AccessibilityDelegate accessibilityDelegateM = m(view);
        if (accessibilityDelegateM == null) {
            return null;
        }
        return accessibilityDelegateM instanceof a.C0155a ? ((a.C0155a) accessibilityDelegateM).f9530a : new e0.a(accessibilityDelegateM);
    }

    public static void l0(View view, e0.a aVar) {
        if (aVar == null && (m(view) instanceof a.C0155a)) {
            aVar = new e0.a();
        }
        view.setAccessibilityDelegate(aVar == null ? null : aVar.d());
    }

    private static View.AccessibilityDelegate m(View view) {
        return Build.VERSION.SDK_INT >= 29 ? view.getAccessibilityDelegate() : n(view);
    }

    public static void m0(View view, boolean z5) {
        a().g(view, Boolean.valueOf(z5));
    }

    private static View.AccessibilityDelegate n(View view) {
        if (f9537d) {
            return null;
        }
        if (f9536c == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f9536c = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f9537d = true;
                return null;
            }
        }
        try {
            Object obj = f9536c.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f9537d = true;
            return null;
        }
    }

    public static void n0(View view, int i6) {
        view.setAccessibilityLiveRegion(i6);
    }

    public static int o(View view) {
        return view.getAccessibilityLiveRegion();
    }

    public static void o0(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static CharSequence p(View view) {
        return (CharSequence) a0().f(view);
    }

    public static void p0(View view, ColorStateList colorStateList) {
        int i6 = Build.VERSION.SDK_INT;
        view.setBackgroundTintList(colorStateList);
        if (i6 == 21) {
            Drawable background = view.getBackground();
            boolean z5 = (view.getBackgroundTintList() == null && view.getBackgroundTintMode() == null) ? false : true;
            if (background == null || !z5) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            view.setBackground(background);
        }
    }

    private static List q(View view) {
        int i6 = s.b.H;
        ArrayList arrayList = (ArrayList) view.getTag(i6);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(i6, arrayList2);
        return arrayList2;
    }

    public static void q0(View view, PorterDuff.Mode mode) {
        int i6 = Build.VERSION.SDK_INT;
        view.setBackgroundTintMode(mode);
        if (i6 == 21) {
            Drawable background = view.getBackground();
            boolean z5 = (view.getBackgroundTintList() == null && view.getBackgroundTintMode() == null) ? false : true;
            if (background == null || !z5) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            view.setBackground(background);
        }
    }

    private static int r(View view) {
        List listQ = q(view);
        int i6 = 0;
        int i7 = -1;
        while (true) {
            int[] iArr = f9539f;
            if (i6 >= iArr.length || i7 != -1) {
                break;
            }
            int i8 = iArr[i6];
            boolean z5 = true;
            for (int i9 = 0; i9 < listQ.size(); i9++) {
                z5 &= ((y.a) listQ.get(i9)).b() != i8;
            }
            if (z5) {
                i7 = i8;
            }
            i6++;
        }
        return i7;
    }

    public static void r0(View view, Rect rect) {
        view.setClipBounds(rect);
    }

    public static ColorStateList s(View view) {
        return view.getBackgroundTintList();
    }

    public static void s0(View view, float f6) {
        view.setElevation(f6);
    }

    public static PorterDuff.Mode t(View view) {
        return view.getBackgroundTintMode();
    }

    public static void t0(View view, boolean z5) {
        view.setHasTransientState(z5);
    }

    public static Rect u(View view) {
        return view.getClipBounds();
    }

    public static void u0(View view, int i6) {
        view.setImportantForAccessibility(i6);
    }

    public static Display v(View view) {
        return view.getDisplay();
    }

    public static void v0(View view, int i6) {
        if (Build.VERSION.SDK_INT >= 26) {
            view.setImportantForAutofill(i6);
        }
    }

    public static float w(View view) {
        return view.getElevation();
    }

    public static void w0(View view, u uVar) {
        h.d(view, uVar);
    }

    private static Rect x() {
        if (f9538e == null) {
            f9538e = new ThreadLocal();
        }
        Rect rect = (Rect) f9538e.get();
        if (rect == null) {
            rect = new Rect();
            f9538e.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    public static void x0(View view, int i6, int i7, int i8, int i9) {
        view.setPaddingRelative(i6, i7, i8, i9);
    }

    public static boolean y(View view) {
        return view.getFitsSystemWindows();
    }

    public static void y0(View view, int i6, int i7) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.setScrollIndicators(i6, i7);
        }
    }

    public static int z(View view) {
        return view.getImportantForAccessibility();
    }

    public static void z0(View view, String str) {
        view.setTransitionName(str);
    }
}
