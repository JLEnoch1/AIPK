package i0;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import e0.b0;
import e0.q0;
import f0.a0;
import f0.y;
import f0.z;
import i0.b;
import java.util.ArrayList;
import java.util.List;
import l.h;
import okhttp3.dnsoverhttps.DnsOverHttps;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends e0.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Rect f11034n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final b.a f11035o = new C0174a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final b.InterfaceC0175b f11036p = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AccessibilityManager f11041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final View f11042i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f11043j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f11037d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f11038e = new Rect();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Rect f11039f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f11040g = new int[2];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f11044k = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f11045l = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f11046m = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i0.a$a, reason: collision with other inner class name */
    static class C0174a implements b.a {
        C0174a() {
        }

        @Override // i0.b.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(y yVar, Rect rect) {
            yVar.l(rect);
        }
    }

    static class b implements b.InterfaceC0175b {
        b() {
        }

        @Override // i0.b.InterfaceC0175b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public y a(h hVar, int i6) {
            return (y) hVar.l(i6);
        }

        @Override // i0.b.InterfaceC0175b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int b(h hVar) {
            return hVar.k();
        }
    }

    private class c extends z {
        c() {
        }

        @Override // f0.z
        public y b(int i6) {
            return y.M(a.this.H(i6));
        }

        @Override // f0.z
        public y d(int i6) {
            int i7 = i6 == 2 ? a.this.f11044k : a.this.f11045l;
            if (i7 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i7);
        }

        @Override // f0.z
        public boolean f(int i6, int i7, Bundle bundle) {
            return a.this.P(i6, i7, bundle);
        }
    }

    public a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f11042i = view;
        this.f11041h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (b0.z(view) == 0) {
            b0.u0(view, 1);
        }
    }

    private static Rect D(View view, int i6, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i6 == 17) {
            rect.set(width, 0, width, height);
        } else if (i6 == 33) {
            rect.set(0, height, width, height);
        } else if (i6 == 66) {
            rect.set(-1, 0, -1, height);
        } else {
            if (i6 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            rect.set(0, -1, width, -1);
        }
        return rect;
    }

    private boolean E(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f11042i.getWindowVisibility() != 0) {
            return false;
        }
        View view = this.f11042i;
        do {
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                return parent != null;
            }
            view = (View) parent;
            if (view.getAlpha() <= 0.0f) {
                break;
            }
        } while (view.getVisibility() == 0);
        return false;
    }

    private static int F(int i6) {
        if (i6 == 19) {
            return 33;
        }
        if (i6 != 21) {
            return i6 != 22 ? 130 : 66;
        }
        return 17;
    }

    private boolean G(int i6, Rect rect) {
        Object objD;
        h hVarY = y();
        int i7 = this.f11045l;
        y yVar = i7 == Integer.MIN_VALUE ? null : (y) hVarY.e(i7);
        if (i6 == 1 || i6 == 2) {
            objD = i0.b.d(hVarY, f11036p, f11035o, yVar, i6, b0.B(this.f11042i) == 1, false);
        } else {
            if (i6 != 17 && i6 != 33 && i6 != 66 && i6 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i8 = this.f11045l;
            if (i8 != Integer.MIN_VALUE) {
                z(i8, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                D(this.f11042i, i6, rect2);
            }
            objD = i0.b.c(hVarY, f11036p, f11035o, yVar, rect2, i6);
        }
        y yVar2 = (y) objD;
        return T(yVar2 != null ? hVarY.h(hVarY.g(yVar2)) : Integer.MIN_VALUE);
    }

    private boolean Q(int i6, int i7, Bundle bundle) {
        return i7 != 1 ? i7 != 2 ? i7 != 64 ? i7 != 128 ? J(i6, i7, bundle) : n(i6) : S(i6) : o(i6) : T(i6);
    }

    private boolean R(int i6, Bundle bundle) {
        return b0.b0(this.f11042i, i6, bundle);
    }

    private boolean S(int i6) {
        int i7;
        if (!this.f11041h.isEnabled() || !this.f11041h.isTouchExplorationEnabled() || (i7 = this.f11044k) == i6) {
            return false;
        }
        if (i7 != Integer.MIN_VALUE) {
            n(i7);
        }
        this.f11044k = i6;
        this.f11042i.invalidate();
        U(i6, 32768);
        return true;
    }

    private void V(int i6) {
        int i7 = this.f11046m;
        if (i7 == i6) {
            return;
        }
        this.f11046m = i6;
        U(i6, 128);
        U(i7, 256);
    }

    private boolean n(int i6) {
        if (this.f11044k != i6) {
            return false;
        }
        this.f11044k = Integer.MIN_VALUE;
        this.f11042i.invalidate();
        U(i6, DnsOverHttps.MAX_RESPONSE_SIZE);
        return true;
    }

    private boolean p() {
        int i6 = this.f11045l;
        return i6 != Integer.MIN_VALUE && J(i6, 16, null);
    }

    private AccessibilityEvent q(int i6, int i7) {
        return i6 != -1 ? r(i6, i7) : s(i7);
    }

    private AccessibilityEvent r(int i6, int i7) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i7);
        y yVarH = H(i6);
        accessibilityEventObtain.getText().add(yVarH.v());
        accessibilityEventObtain.setContentDescription(yVarH.q());
        accessibilityEventObtain.setScrollable(yVarH.H());
        accessibilityEventObtain.setPassword(yVarH.G());
        accessibilityEventObtain.setEnabled(yVarH.C());
        accessibilityEventObtain.setChecked(yVarH.A());
        L(i6, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(yVarH.o());
        a0.c(accessibilityEventObtain, this.f11042i, i6);
        accessibilityEventObtain.setPackageName(this.f11042i.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    private AccessibilityEvent s(int i6) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i6);
        this.f11042i.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    private y t(int i6) {
        y yVarK = y.K();
        yVarK.c0(true);
        yVarK.e0(true);
        yVarK.W("android.view.View");
        Rect rect = f11034n;
        yVarK.S(rect);
        yVarK.T(rect);
        yVarK.l0(this.f11042i);
        N(i6, yVarK);
        if (yVarK.v() == null && yVarK.q() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        yVarK.l(this.f11038e);
        if (this.f11038e.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int iJ = yVarK.j();
        if ((iJ & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iJ & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        yVarK.j0(this.f11042i.getContext().getPackageName());
        yVarK.q0(this.f11042i, i6);
        if (this.f11044k == i6) {
            yVarK.Q(true);
            yVarK.a(128);
        } else {
            yVarK.Q(false);
            yVarK.a(64);
        }
        boolean z5 = this.f11045l == i6;
        if (z5) {
            yVarK.a(2);
        } else if (yVarK.D()) {
            yVarK.a(1);
        }
        yVarK.f0(z5);
        this.f11042i.getLocationOnScreen(this.f11040g);
        yVarK.m(this.f11037d);
        if (this.f11037d.equals(rect)) {
            yVarK.l(this.f11037d);
            if (yVarK.f9939b != -1) {
                y yVarK2 = y.K();
                for (int i7 = yVarK.f9939b; i7 != -1; i7 = yVarK2.f9939b) {
                    yVarK2.m0(this.f11042i, -1);
                    yVarK2.S(f11034n);
                    N(i7, yVarK2);
                    yVarK2.l(this.f11038e);
                    Rect rect2 = this.f11037d;
                    Rect rect3 = this.f11038e;
                    rect2.offset(rect3.left, rect3.top);
                }
                yVarK2.O();
            }
            this.f11037d.offset(this.f11040g[0] - this.f11042i.getScrollX(), this.f11040g[1] - this.f11042i.getScrollY());
        }
        if (this.f11042i.getLocalVisibleRect(this.f11039f)) {
            this.f11039f.offset(this.f11040g[0] - this.f11042i.getScrollX(), this.f11040g[1] - this.f11042i.getScrollY());
            if (this.f11037d.intersect(this.f11039f)) {
                yVarK.T(this.f11037d);
                if (E(this.f11037d)) {
                    yVarK.u0(true);
                }
            }
        }
        return yVarK;
    }

    private y u() {
        y yVarL = y.L(this.f11042i);
        b0.Z(this.f11042i, yVarL);
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        if (yVarL.n() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            yVarL.c(this.f11042i, ((Integer) arrayList.get(i6)).intValue());
        }
        return yVarL;
    }

    private h y() {
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        h hVar = new h();
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            hVar.i(i6, t(i6));
        }
        return hVar;
    }

    private void z(int i6, Rect rect) {
        H(i6).l(rect);
    }

    public final int A() {
        return this.f11045l;
    }

    protected abstract int B(float f6, float f7);

    protected abstract void C(List list);

    y H(int i6) {
        return i6 == -1 ? u() : t(i6);
    }

    public final void I(boolean z5, int i6, Rect rect) {
        int i7 = this.f11045l;
        if (i7 != Integer.MIN_VALUE) {
            o(i7);
        }
        if (z5) {
            G(i6, rect);
        }
    }

    protected abstract boolean J(int i6, int i7, Bundle bundle);

    protected void K(AccessibilityEvent accessibilityEvent) {
    }

    protected void L(int i6, AccessibilityEvent accessibilityEvent) {
    }

    protected abstract void M(y yVar);

    protected abstract void N(int i6, y yVar);

    protected abstract void O(int i6, boolean z5);

    boolean P(int i6, int i7, Bundle bundle) {
        return i6 != -1 ? Q(i6, i7, bundle) : R(i7, bundle);
    }

    public final boolean T(int i6) {
        int i7;
        if ((!this.f11042i.isFocused() && !this.f11042i.requestFocus()) || (i7 = this.f11045l) == i6) {
            return false;
        }
        if (i7 != Integer.MIN_VALUE) {
            o(i7);
        }
        this.f11045l = i6;
        O(i6, true);
        U(i6, 8);
        return true;
    }

    public final boolean U(int i6, int i7) {
        ViewParent parent;
        if (i6 == Integer.MIN_VALUE || !this.f11041h.isEnabled() || (parent = this.f11042i.getParent()) == null) {
            return false;
        }
        return q0.h(parent, this.f11042i, q(i6, i7));
    }

    @Override // e0.a
    public z b(View view) {
        if (this.f11043j == null) {
            this.f11043j = new c();
        }
        return this.f11043j;
    }

    @Override // e0.a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        K(accessibilityEvent);
    }

    @Override // e0.a
    public void g(View view, y yVar) {
        super.g(view, yVar);
        M(yVar);
    }

    public final boolean o(int i6) {
        if (this.f11045l != i6) {
            return false;
        }
        this.f11045l = Integer.MIN_VALUE;
        O(i6, false);
        U(i6, 8);
        return true;
    }

    public final boolean v(MotionEvent motionEvent) {
        if (!this.f11041h.isEnabled() || !this.f11041h.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iB = B(motionEvent.getX(), motionEvent.getY());
            V(iB);
            return iB != Integer.MIN_VALUE;
        }
        if (action != 10 || this.f11046m == Integer.MIN_VALUE) {
            return false;
        }
        V(Integer.MIN_VALUE);
        return true;
    }

    public final boolean w(KeyEvent keyEvent) {
        int i6 = 0;
        if (keyEvent.getAction() == 1) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 61) {
            if (keyEvent.hasNoModifiers()) {
                return G(2, null);
            }
            if (keyEvent.hasModifiers(1)) {
                return G(1, null);
            }
            return false;
        }
        if (keyCode != 66) {
            switch (keyCode) {
                case 19:
                case 20:
                case 21:
                case 22:
                    if (!keyEvent.hasNoModifiers()) {
                        return false;
                    }
                    int iF = F(keyCode);
                    int repeatCount = keyEvent.getRepeatCount() + 1;
                    boolean z5 = false;
                    while (i6 < repeatCount && G(iF, null)) {
                        i6++;
                        z5 = true;
                    }
                    return z5;
                case 23:
                    break;
                default:
                    return false;
            }
        }
        if (!keyEvent.hasNoModifiers() || keyEvent.getRepeatCount() != 0) {
            return false;
        }
        p();
        return true;
    }

    public final int x() {
        return this.f11044k;
    }
}
