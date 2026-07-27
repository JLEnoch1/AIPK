package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.c2;
import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.i2;
import androidx.appcompat.widget.j2;
import androidx.lifecycle.c;
import e0.b0;
import e0.e;
import e0.r0;
import e0.t0;
import e0.u;
import e0.v0;
import h.b;
import h.f;
import java.util.List;
import okio.Segment;
import okio.internal._BufferKt;
import org.xmlpull.v1.XmlPullParser;
import v.f;

/* JADX INFO: loaded from: classes.dex */
class d extends androidx.appcompat.app.c implements e.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final l.g f327b0 = new l.g();

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final boolean f328c0 = false;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final int[] f329d0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final boolean f330e0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final boolean f331f0 = true;
    private boolean A;
    boolean B;
    boolean C;
    boolean D;
    boolean E;
    boolean F;
    private boolean G;
    private q[] H;
    private q I;
    private boolean J;
    private boolean K;
    private boolean L;
    private boolean M;
    boolean N;
    private int O;
    private int P;
    private boolean Q;
    private boolean R;
    private j S;
    private j T;
    boolean U;
    int V;
    private final Runnable W;
    private boolean X;
    private Rect Y;
    private Rect Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private androidx.appcompat.app.e f332a0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Object f333e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Context f334f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Window f335g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private h f336h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final d.a f337i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    androidx.appcompat.app.a f338j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    MenuInflater f339k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private CharSequence f340l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private d1 f341m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private f f342n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private r f343o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    h.b f344p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ActionBarContextView f345q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    PopupWindow f346r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    Runnable f347s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    r0 f348t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f349u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f350v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    ViewGroup f351w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextView f352x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View f353y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f354z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVar = d.this;
            if ((dVar.V & 1) != 0) {
                dVar.U(0);
            }
            d dVar2 = d.this;
            if ((dVar2.V & _BufferKt.SEGMENTING_THRESHOLD) != 0) {
                dVar2.U(108);
            }
            d dVar3 = d.this;
            dVar3.U = false;
            dVar3.V = 0;
        }
    }

    class b implements u {
        b() {
        }

        @Override // e0.u
        public v0 a(View view, v0 v0Var) {
            int i6 = v0Var.i();
            int iL0 = d.this.L0(v0Var, null);
            if (i6 != iL0) {
                v0Var = v0Var.m(v0Var.g(), iL0, v0Var.h(), v0Var.f());
            }
            return b0.Y(view, v0Var);
        }
    }

    class c implements ContentFrameLayout.a {
        c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            d.this.S();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.d$d, reason: collision with other inner class name */
    class RunnableC0009d implements Runnable {

        /* JADX INFO: renamed from: androidx.appcompat.app.d$d$a */
        class a extends t0 {
            a() {
            }

            @Override // e0.s0
            public void b(View view) {
                d.this.f345q.setAlpha(1.0f);
                d.this.f348t.f(null);
                d.this.f348t = null;
            }

            @Override // e0.t0, e0.s0
            public void c(View view) {
                d.this.f345q.setVisibility(0);
            }
        }

        RunnableC0009d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVar = d.this;
            dVar.f346r.showAtLocation(dVar.f345q, 55, 0, 0);
            d.this.V();
            if (!d.this.D0()) {
                d.this.f345q.setAlpha(1.0f);
                d.this.f345q.setVisibility(0);
            } else {
                d.this.f345q.setAlpha(0.0f);
                d dVar2 = d.this;
                dVar2.f348t = b0.d(dVar2.f345q).a(1.0f);
                d.this.f348t.f(new a());
            }
        }
    }

    class e extends t0 {
        e() {
        }

        @Override // e0.s0
        public void b(View view) {
            d.this.f345q.setAlpha(1.0f);
            d.this.f348t.f(null);
            d.this.f348t = null;
        }

        @Override // e0.t0, e0.s0
        public void c(View view) {
            d.this.f345q.setVisibility(0);
            d.this.f345q.sendAccessibilityEvent(32);
            if (d.this.f345q.getParent() instanceof View) {
                b0.i0((View) d.this.f345q.getParent());
            }
        }
    }

    private final class f implements j.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z5) {
            d.this.L(eVar);
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackF0 = d.this.f0();
            if (callbackF0 == null) {
                return true;
            }
            callbackF0.onMenuOpened(108, eVar);
            return true;
        }
    }

    class g implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b.a f362a;

        class a extends t0 {
            a() {
            }

            @Override // e0.s0
            public void b(View view) {
                d.this.f345q.setVisibility(8);
                d dVar = d.this;
                PopupWindow popupWindow = dVar.f346r;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (dVar.f345q.getParent() instanceof View) {
                    b0.i0((View) d.this.f345q.getParent());
                }
                d.this.f345q.removeAllViews();
                d.this.f348t.f(null);
                d dVar2 = d.this;
                dVar2.f348t = null;
                b0.i0(dVar2.f351w);
            }
        }

        public g(b.a aVar) {
            this.f362a = aVar;
        }

        @Override // h.b.a
        public boolean a(h.b bVar, MenuItem menuItem) {
            return this.f362a.a(bVar, menuItem);
        }

        @Override // h.b.a
        public boolean b(h.b bVar, Menu menu) {
            return this.f362a.b(bVar, menu);
        }

        @Override // h.b.a
        public boolean c(h.b bVar, Menu menu) {
            b0.i0(d.this.f351w);
            return this.f362a.c(bVar, menu);
        }

        @Override // h.b.a
        public void d(h.b bVar) {
            this.f362a.d(bVar);
            d dVar = d.this;
            if (dVar.f346r != null) {
                dVar.f335g.getDecorView().removeCallbacks(d.this.f347s);
            }
            d dVar2 = d.this;
            if (dVar2.f345q != null) {
                dVar2.V();
                d dVar3 = d.this;
                dVar3.f348t = b0.d(dVar3.f345q).a(0.0f);
                d.this.f348t.f(new a());
            }
            d dVar4 = d.this;
            d.a aVar = dVar4.f337i;
            if (aVar != null) {
                aVar.i(dVar4.f344p);
            }
            d dVar5 = d.this;
            dVar5.f344p = null;
            b0.i0(dVar5.f351w);
        }
    }

    class h extends h.m {
        h(Window.Callback callback) {
            super(callback);
        }

        final ActionMode b(ActionMode.Callback callback) {
            f.a aVar = new f.a(d.this.f334f, callback);
            h.b bVarF0 = d.this.F0(aVar);
            if (bVarF0 != null) {
                return aVar.e(bVarF0);
            }
            return null;
        }

        @Override // h.m, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return d.this.T(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // h.m, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || d.this.r0(keyEvent.getKeyCode(), keyEvent);
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
        }

        @Override // h.m, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i6, Menu menu) {
            if (i6 != 0 || (menu instanceof androidx.appcompat.view.menu.e)) {
                return super.onCreatePanelMenu(i6, menu);
            }
            return false;
        }

        @Override // h.m, android.view.Window.Callback
        public boolean onMenuOpened(int i6, Menu menu) {
            super.onMenuOpened(i6, menu);
            d.this.u0(i6);
            return true;
        }

        @Override // h.m, android.view.Window.Callback
        public void onPanelClosed(int i6, Menu menu) {
            super.onPanelClosed(i6, menu);
            d.this.v0(i6);
        }

        @Override // h.m, android.view.Window.Callback
        public boolean onPreparePanel(int i6, View view, Menu menu) {
            androidx.appcompat.view.menu.e eVar = menu instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menu : null;
            if (i6 == 0 && eVar == null) {
                return false;
            }
            if (eVar != null) {
                eVar.a0(true);
            }
            boolean zOnPreparePanel = super.onPreparePanel(i6, view, menu);
            if (eVar != null) {
                eVar.a0(false);
            }
            return zOnPreparePanel;
        }

        @Override // h.m, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List list, Menu menu, int i6) {
            androidx.appcompat.view.menu.e eVar;
            q qVarD0 = d.this.d0(0, true);
            if (qVarD0 == null || (eVar = qVarD0.f383j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i6);
            } else {
                super.onProvideKeyboardShortcuts(list, eVar, i6);
            }
        }

        @Override // h.m, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            return d.this.m0() ? b(callback) : super.onWindowStartingActionMode(callback);
        }

        @Override // h.m, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i6) {
            return (d.this.m0() && i6 == 0) ? b(callback) : super.onWindowStartingActionMode(callback, i6);
        }
    }

    private class i extends j {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final PowerManager f366c;

        i(Context context) {
            super();
            this.f366c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.d.j
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.d.j
        public int c() {
            return this.f366c.isPowerSaveMode() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.d.j
        public void d() {
            d.this.F();
        }
    }

    abstract class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BroadcastReceiver f368a;

        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                j.this.d();
            }
        }

        j() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.f368a;
            if (broadcastReceiver != null) {
                try {
                    d.this.f334f.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f368a = null;
            }
        }

        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.f368a == null) {
                this.f368a = new a();
            }
            d.this.f334f.registerReceiver(this.f368a, intentFilterB);
        }
    }

    private class k extends j {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.appcompat.app.h f371c;

        k(androidx.appcompat.app.h hVar) {
            super();
            this.f371c = hVar;
        }

        @Override // androidx.appcompat.app.d.j
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.d.j
        public int c() {
            return this.f371c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.d.j
        public void d() {
            d.this.F();
        }
    }

    static class l {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i6 = configuration.densityDpi;
            int i7 = configuration2.densityDpi;
            if (i6 != i7) {
                configuration3.densityDpi = i7;
            }
        }
    }

    static class m {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }
    }

    static class n {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                configuration3.colorMode |= configuration2.colorMode & 3;
            }
            if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                configuration3.colorMode |= configuration2.colorMode & 12;
            }
        }
    }

    private static class o {
        static void a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    private class p extends ContentFrameLayout {
        public p(Context context) {
            super(context);
        }

        private boolean b(int i6, int i7) {
            return i6 < -5 || i7 < -5 || i6 > getWidth() + 5 || i7 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return d.this.T(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            d.this.N(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i6) {
            setBackgroundDrawable(e.b.d(getContext(), i6));
        }
    }

    protected static final class q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f375b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f376c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f377d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f378e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f379f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ViewGroup f380g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        View f381h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        View f382i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        androidx.appcompat.view.menu.e f383j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        androidx.appcompat.view.menu.c f384k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Context f385l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f386m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f387n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f388o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f389p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f390q = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f391r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Bundle f392s;

        q(int i6) {
            this.f374a = i6;
        }

        androidx.appcompat.view.menu.k a(j.a aVar) {
            if (this.f383j == null) {
                return null;
            }
            if (this.f384k == null) {
                androidx.appcompat.view.menu.c cVar = new androidx.appcompat.view.menu.c(this.f385l, b.g.f2813j);
                this.f384k = cVar;
                cVar.k(aVar);
                this.f383j.b(this.f384k);
            }
            return this.f384k.c(this.f380g);
        }

        public boolean b() {
            if (this.f381h == null) {
                return false;
            }
            return this.f382i != null || this.f384k.a().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.c cVar;
            androidx.appcompat.view.menu.e eVar2 = this.f383j;
            if (eVar == eVar2) {
                return;
            }
            if (eVar2 != null) {
                eVar2.O(this.f384k);
            }
            this.f383j = eVar;
            if (eVar == null || (cVar = this.f384k) == null) {
                return;
            }
            eVar.b(cVar);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(b.a.f2707a, typedValue, true);
            int i6 = typedValue.resourceId;
            if (i6 != 0) {
                themeNewTheme.applyStyle(i6, true);
            }
            themeNewTheme.resolveAttribute(b.a.B, typedValue, true);
            int i7 = typedValue.resourceId;
            if (i7 == 0) {
                i7 = b.i.f2837b;
            }
            themeNewTheme.applyStyle(i7, true);
            h.d dVar = new h.d(context, 0);
            dVar.getTheme().setTo(themeNewTheme);
            this.f385l = dVar;
            TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(b.j.f2966z0);
            this.f375b = typedArrayObtainStyledAttributes.getResourceId(b.j.C0, 0);
            this.f379f = typedArrayObtainStyledAttributes.getResourceId(b.j.B0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private final class r implements j.a {
        r() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z5) {
            androidx.appcompat.view.menu.e eVarD = eVar.D();
            boolean z6 = eVarD != eVar;
            d dVar = d.this;
            if (z6) {
                eVar = eVarD;
            }
            q qVarY = dVar.Y(eVar);
            if (qVarY != null) {
                if (!z6) {
                    d.this.O(qVarY, z5);
                } else {
                    d.this.K(qVarY.f374a, qVarY, eVarD);
                    d.this.O(qVarY, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackF0;
            if (eVar != eVar.D()) {
                return true;
            }
            d dVar = d.this;
            if (!dVar.B || (callbackF0 = dVar.f0()) == null || d.this.N) {
                return true;
            }
            callbackF0.onMenuOpened(108, eVar);
            return true;
        }
    }

    d(Activity activity, d.a aVar) {
        this(activity, null, aVar, activity);
    }

    private boolean A0(q qVar, KeyEvent keyEvent) {
        d1 d1Var;
        d1 d1Var2;
        d1 d1Var3;
        if (this.N) {
            return false;
        }
        if (qVar.f386m) {
            return true;
        }
        q qVar2 = this.I;
        if (qVar2 != null && qVar2 != qVar) {
            O(qVar2, false);
        }
        Window.Callback callbackF0 = f0();
        if (callbackF0 != null) {
            qVar.f382i = callbackF0.onCreatePanelView(qVar.f374a);
        }
        int i6 = qVar.f374a;
        boolean z5 = i6 == 0 || i6 == 108;
        if (z5 && (d1Var3 = this.f341m) != null) {
            d1Var3.c();
        }
        if (qVar.f382i == null) {
            if (z5) {
                y0();
            }
            androidx.appcompat.view.menu.e eVar = qVar.f383j;
            if (eVar == null || qVar.f391r) {
                if (eVar == null && (!j0(qVar) || qVar.f383j == null)) {
                    return false;
                }
                if (z5 && this.f341m != null) {
                    if (this.f342n == null) {
                        this.f342n = new f();
                    }
                    this.f341m.a(qVar.f383j, this.f342n);
                }
                qVar.f383j.d0();
                if (!callbackF0.onCreatePanelMenu(qVar.f374a, qVar.f383j)) {
                    qVar.c(null);
                    if (z5 && (d1Var = this.f341m) != null) {
                        d1Var.a(null, this.f342n);
                    }
                    return false;
                }
                qVar.f391r = false;
            }
            qVar.f383j.d0();
            Bundle bundle = qVar.f392s;
            if (bundle != null) {
                qVar.f383j.P(bundle);
                qVar.f392s = null;
            }
            if (!callbackF0.onPreparePanel(0, qVar.f382i, qVar.f383j)) {
                if (z5 && (d1Var2 = this.f341m) != null) {
                    d1Var2.a(null, this.f342n);
                }
                qVar.f383j.c0();
                return false;
            }
            boolean z6 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            qVar.f389p = z6;
            qVar.f383j.setQwertyMode(z6);
            qVar.f383j.c0();
        }
        qVar.f386m = true;
        qVar.f387n = false;
        this.I = qVar;
        return true;
    }

    private void B0(boolean z5) {
        d1 d1Var = this.f341m;
        if (d1Var == null || !d1Var.g() || (ViewConfiguration.get(this.f334f).hasPermanentMenuKey() && !this.f341m.d())) {
            q qVarD0 = d0(0, true);
            qVarD0.f390q = true;
            O(qVarD0, false);
            x0(qVarD0, null);
            return;
        }
        Window.Callback callbackF0 = f0();
        if (this.f341m.b() && z5) {
            this.f341m.e();
            if (this.N) {
                return;
            }
            callbackF0.onPanelClosed(108, d0(0, true).f383j);
            return;
        }
        if (callbackF0 == null || this.N) {
            return;
        }
        if (this.U && (this.V & 1) != 0) {
            this.f335g.getDecorView().removeCallbacks(this.W);
            this.W.run();
        }
        q qVarD02 = d0(0, true);
        androidx.appcompat.view.menu.e eVar = qVarD02.f383j;
        if (eVar == null || qVarD02.f391r || !callbackF0.onPreparePanel(0, qVarD02.f382i, eVar)) {
            return;
        }
        callbackF0.onMenuOpened(108, qVarD02.f383j);
        this.f341m.f();
    }

    private int C0(int i6) {
        if (i6 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i6 != 9) {
            return i6;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    private boolean E0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f335g.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || b0.Q((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private boolean G(boolean z5) {
        if (this.N) {
            return false;
        }
        int iJ = J();
        boolean zJ0 = J0(n0(this.f334f, iJ), z5);
        if (iJ == 0) {
            c0(this.f334f).e();
        } else {
            j jVar = this.S;
            if (jVar != null) {
                jVar.a();
            }
        }
        if (iJ == 3) {
            b0(this.f334f).e();
        } else {
            j jVar2 = this.T;
            if (jVar2 != null) {
                jVar2.a();
            }
        }
        return zJ0;
    }

    private void H() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f351w.findViewById(R.id.content);
        View decorView = this.f335g.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f334f.obtainStyledAttributes(b.j.f2966z0);
        typedArrayObtainStyledAttributes.getValue(b.j.L0, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(b.j.M0, contentFrameLayout.getMinWidthMinor());
        int i6 = b.j.J0;
        if (typedArrayObtainStyledAttributes.hasValue(i6)) {
            typedArrayObtainStyledAttributes.getValue(i6, contentFrameLayout.getFixedWidthMajor());
        }
        int i7 = b.j.K0;
        if (typedArrayObtainStyledAttributes.hasValue(i7)) {
            typedArrayObtainStyledAttributes.getValue(i7, contentFrameLayout.getFixedWidthMinor());
        }
        int i8 = b.j.H0;
        if (typedArrayObtainStyledAttributes.hasValue(i8)) {
            typedArrayObtainStyledAttributes.getValue(i8, contentFrameLayout.getFixedHeightMajor());
        }
        int i9 = b.j.I0;
        if (typedArrayObtainStyledAttributes.hasValue(i9)) {
            typedArrayObtainStyledAttributes.getValue(i9, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void H0() {
        if (this.f350v) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private void I(Window window) {
        if (this.f335g != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof h) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        h hVar = new h(callback);
        this.f336h = hVar;
        window.setCallback(hVar);
        c2 c2VarU = c2.u(this.f334f, null, f329d0);
        Drawable drawableH = c2VarU.h(0);
        if (drawableH != null) {
            window.setBackgroundDrawable(drawableH);
        }
        c2VarU.w();
        this.f335g = window;
    }

    private AppCompatActivity I0() {
        for (Context baseContext = this.f334f; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof AppCompatActivity) {
                return (AppCompatActivity) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    private int J() {
        int i6 = this.O;
        return i6 != -100 ? i6 : androidx.appcompat.app.c.j();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean J0(int i6, boolean z5) {
        boolean z6;
        Configuration configurationP = P(this.f334f, i6, null);
        boolean zL0 = l0();
        int i7 = this.f334f.getResources().getConfiguration().uiMode & 48;
        int i8 = configurationP.uiMode & 48;
        boolean z7 = true;
        if (i7 != i8 && z5 && !zL0 && this.K && (f330e0 || this.L)) {
            Object obj = this.f333e;
            if ((obj instanceof Activity) && !((Activity) obj).isChild()) {
                t.a.k((Activity) this.f333e);
                z6 = true;
            }
        } else {
            z6 = false;
        }
        if (z6 || i7 == i8) {
            z7 = z6;
        } else {
            K0(i8, zL0, null);
        }
        if (z7) {
            Object obj2 = this.f333e;
            if (obj2 instanceof AppCompatActivity) {
                ((AppCompatActivity) obj2).x(i6);
            }
        }
        return z7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void K0(int i6, boolean z5, Configuration configuration) {
        Resources resources = this.f334f.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i6 | (resources.getConfiguration().uiMode & (-49));
        resources.updateConfiguration(configuration2, null);
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < 26) {
            androidx.appcompat.app.f.a(resources);
        }
        int i8 = this.P;
        if (i8 != 0) {
            this.f334f.setTheme(i8);
            if (i7 >= 23) {
                this.f334f.getTheme().applyStyle(this.P, true);
            }
        }
        if (z5) {
            Object obj = this.f333e;
            if (obj instanceof Activity) {
                Activity activity = (Activity) obj;
                if (activity instanceof androidx.lifecycle.f) {
                    if (!((androidx.lifecycle.f) activity).h().b().isAtLeast(c.b.STARTED)) {
                        return;
                    }
                } else if (!this.M) {
                    return;
                }
                activity.onConfigurationChanged(configuration2);
            }
        }
    }

    private void M() {
        j jVar = this.S;
        if (jVar != null) {
            jVar.a();
        }
        j jVar2 = this.T;
        if (jVar2 != null) {
            jVar2.a();
        }
    }

    private void M0(View view) {
        Context context;
        int i6;
        if ((b0.K(view) & Segment.SIZE) != 0) {
            context = this.f334f;
            i6 = b.c.f2735b;
        } else {
            context = this.f334f;
            i6 = b.c.f2734a;
        }
        view.setBackgroundColor(u.c.a(context, i6));
    }

    private Configuration P(Context context, int i6, Configuration configuration) {
        int i7 = i6 != 1 ? i6 != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i7 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    private ViewGroup Q() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f334f.obtainStyledAttributes(b.j.f2966z0);
        int i6 = b.j.E0;
        if (!typedArrayObtainStyledAttributes.hasValue(i6)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(b.j.N0, false)) {
            z(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(i6, false)) {
            z(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(b.j.F0, false)) {
            z(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(b.j.G0, false)) {
            z(10);
        }
        this.E = typedArrayObtainStyledAttributes.getBoolean(b.j.A0, false);
        typedArrayObtainStyledAttributes.recycle();
        X();
        this.f335g.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f334f);
        if (this.F) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(this.D ? b.g.f2818o : b.g.f2817n, (ViewGroup) null);
        } else if (this.E) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(b.g.f2809f, (ViewGroup) null);
            this.C = false;
            this.B = false;
        } else if (this.B) {
            TypedValue typedValue = new TypedValue();
            this.f334f.getTheme().resolveAttribute(b.a.f2710d, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new h.d(this.f334f, typedValue.resourceId) : this.f334f).inflate(b.g.f2819p, (ViewGroup) null);
            d1 d1Var = (d1) viewGroup.findViewById(b.f.f2793p);
            this.f341m = d1Var;
            d1Var.setWindowCallback(f0());
            if (this.C) {
                this.f341m.k(109);
            }
            if (this.f354z) {
                this.f341m.k(2);
            }
            if (this.A) {
                this.f341m.k(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.B + ", windowActionBarOverlay: " + this.C + ", android:windowIsFloating: " + this.E + ", windowActionModeOverlay: " + this.D + ", windowNoTitle: " + this.F + " }");
        }
        b0.w0(viewGroup, new b());
        if (this.f341m == null) {
            this.f352x = (TextView) viewGroup.findViewById(b.f.M);
        }
        j2.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(b.f.f2779b);
        ViewGroup viewGroup2 = (ViewGroup) this.f335g.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f335g.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    private void W() {
        if (this.f350v) {
            return;
        }
        this.f351w = Q();
        CharSequence charSequenceE0 = e0();
        if (!TextUtils.isEmpty(charSequenceE0)) {
            d1 d1Var = this.f341m;
            if (d1Var != null) {
                d1Var.setWindowTitle(charSequenceE0);
            } else if (y0() != null) {
                y0().t(charSequenceE0);
            } else {
                TextView textView = this.f352x;
                if (textView != null) {
                    textView.setText(charSequenceE0);
                }
            }
        }
        H();
        w0(this.f351w);
        this.f350v = true;
        q qVarD0 = d0(0, false);
        if (this.N) {
            return;
        }
        if (qVarD0 == null || qVarD0.f383j == null) {
            k0(108);
        }
    }

    private void X() {
        if (this.f335g == null) {
            Object obj = this.f333e;
            if (obj instanceof Activity) {
                I(((Activity) obj).getWindow());
            }
        }
        if (this.f335g == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private static Configuration Z(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f6 = configuration.fontScale;
            float f7 = configuration2.fontScale;
            if (f6 != f7) {
                configuration3.fontScale = f7;
            }
            int i6 = configuration.mcc;
            int i7 = configuration2.mcc;
            if (i6 != i7) {
                configuration3.mcc = i7;
            }
            int i8 = configuration.mnc;
            int i9 = configuration2.mnc;
            if (i8 != i9) {
                configuration3.mnc = i9;
            }
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 24) {
                m.a(configuration, configuration2, configuration3);
            } else if (!d0.d.a(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i11 = configuration.touchscreen;
            int i12 = configuration2.touchscreen;
            if (i11 != i12) {
                configuration3.touchscreen = i12;
            }
            int i13 = configuration.keyboard;
            int i14 = configuration2.keyboard;
            if (i13 != i14) {
                configuration3.keyboard = i14;
            }
            int i15 = configuration.keyboardHidden;
            int i16 = configuration2.keyboardHidden;
            if (i15 != i16) {
                configuration3.keyboardHidden = i16;
            }
            int i17 = configuration.navigation;
            int i18 = configuration2.navigation;
            if (i17 != i18) {
                configuration3.navigation = i18;
            }
            int i19 = configuration.navigationHidden;
            int i20 = configuration2.navigationHidden;
            if (i19 != i20) {
                configuration3.navigationHidden = i20;
            }
            int i21 = configuration.orientation;
            int i22 = configuration2.orientation;
            if (i21 != i22) {
                configuration3.orientation = i22;
            }
            int i23 = configuration.screenLayout & 15;
            int i24 = configuration2.screenLayout;
            if (i23 != (i24 & 15)) {
                configuration3.screenLayout |= i24 & 15;
            }
            int i25 = configuration.screenLayout & 192;
            int i26 = configuration2.screenLayout;
            if (i25 != (i26 & 192)) {
                configuration3.screenLayout |= i26 & 192;
            }
            int i27 = configuration.screenLayout & 48;
            int i28 = configuration2.screenLayout;
            if (i27 != (i28 & 48)) {
                configuration3.screenLayout |= i28 & 48;
            }
            int i29 = configuration.screenLayout & 768;
            int i30 = configuration2.screenLayout;
            if (i29 != (i30 & 768)) {
                configuration3.screenLayout |= i30 & 768;
            }
            if (i10 >= 26) {
                n.a(configuration, configuration2, configuration3);
            }
            int i31 = configuration.uiMode & 15;
            int i32 = configuration2.uiMode;
            if (i31 != (i32 & 15)) {
                configuration3.uiMode |= i32 & 15;
            }
            int i33 = configuration.uiMode & 48;
            int i34 = configuration2.uiMode;
            if (i33 != (i34 & 48)) {
                configuration3.uiMode |= i34 & 48;
            }
            int i35 = configuration.screenWidthDp;
            int i36 = configuration2.screenWidthDp;
            if (i35 != i36) {
                configuration3.screenWidthDp = i36;
            }
            int i37 = configuration.screenHeightDp;
            int i38 = configuration2.screenHeightDp;
            if (i37 != i38) {
                configuration3.screenHeightDp = i38;
            }
            int i39 = configuration.smallestScreenWidthDp;
            int i40 = configuration2.smallestScreenWidthDp;
            if (i39 != i40) {
                configuration3.smallestScreenWidthDp = i40;
            }
            l.a(configuration, configuration2, configuration3);
        }
        return configuration3;
    }

    private j b0(Context context) {
        if (this.T == null) {
            this.T = new i(context);
        }
        return this.T;
    }

    private j c0(Context context) {
        if (this.S == null) {
            this.S = new k(androidx.appcompat.app.h.a(context));
        }
        return this.S;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void g0() {
        androidx.appcompat.app.i iVar;
        androidx.appcompat.app.a aVar;
        W();
        if (!this.B || this.f338j != null) {
            return;
        }
        Object obj = this.f333e;
        if (!(obj instanceof Activity)) {
            if (obj instanceof Dialog) {
                iVar = new androidx.appcompat.app.i((Dialog) this.f333e);
            }
            aVar = this.f338j;
            if (aVar == null) {
                aVar.r(this.X);
                return;
            }
            return;
        }
        iVar = new androidx.appcompat.app.i((Activity) this.f333e, this.C);
        this.f338j = iVar;
        aVar = this.f338j;
        if (aVar == null) {
        }
    }

    private boolean h0(q qVar) {
        View view = qVar.f382i;
        if (view != null) {
            qVar.f381h = view;
            return true;
        }
        if (qVar.f383j == null) {
            return false;
        }
        if (this.f343o == null) {
            this.f343o = new r();
        }
        View view2 = (View) qVar.a(this.f343o);
        qVar.f381h = view2;
        return view2 != null;
    }

    private boolean i0(q qVar) {
        qVar.d(a0());
        qVar.f380g = new p(qVar.f385l);
        qVar.f376c = 81;
        return true;
    }

    private boolean j0(q qVar) {
        Resources.Theme themeNewTheme;
        Context context = this.f334f;
        int i6 = qVar.f374a;
        if ((i6 == 0 || i6 == 108) && this.f341m != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(b.a.f2710d, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(b.a.f2711e, typedValue, true);
            } else {
                theme.resolveAttribute(b.a.f2711e, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                h.d dVar = new h.d(context, 0);
                dVar.getTheme().setTo(themeNewTheme);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
        eVar.R(this);
        qVar.c(eVar);
        return true;
    }

    private void k0(int i6) {
        this.V = (1 << i6) | this.V;
        if (this.U) {
            return;
        }
        b0.d0(this.f335g.getDecorView(), this.W);
        this.U = true;
    }

    private boolean l0() {
        if (!this.R && (this.f333e instanceof Activity)) {
            PackageManager packageManager = this.f334f.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            try {
                int i6 = Build.VERSION.SDK_INT;
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(this.f334f, this.f333e.getClass()), i6 >= 29 ? 269221888 : i6 >= 24 ? 786432 : 0);
                this.Q = (activityInfo == null || (activityInfo.configChanges & 512) == 0) ? false : true;
            } catch (PackageManager.NameNotFoundException e6) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e6);
                this.Q = false;
            }
        }
        this.R = true;
        return this.Q;
    }

    private boolean q0(int i6, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        q qVarD0 = d0(i6, true);
        if (qVarD0.f388o) {
            return false;
        }
        return A0(qVarD0, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean t0(int i6, KeyEvent keyEvent) {
        boolean zA0;
        d1 d1Var;
        if (this.f344p != null) {
            return false;
        }
        boolean zE = true;
        q qVarD0 = d0(i6, true);
        if (i6 != 0 || (d1Var = this.f341m) == null || !d1Var.g() || ViewConfiguration.get(this.f334f).hasPermanentMenuKey()) {
            boolean z5 = qVarD0.f388o;
            if (z5 || qVarD0.f387n) {
                O(qVarD0, true);
                zE = z5;
            } else if (qVarD0.f386m) {
                if (qVarD0.f391r) {
                    qVarD0.f386m = false;
                    zA0 = A0(qVarD0, keyEvent);
                } else {
                    zA0 = true;
                }
                if (zA0) {
                    x0(qVarD0, keyEvent);
                }
            } else {
                zE = false;
            }
        } else if (this.f341m.b()) {
            zE = this.f341m.e();
        } else if (!this.N && A0(qVarD0, keyEvent)) {
            zE = this.f341m.f();
        }
        if (zE) {
            AudioManager audioManager = (AudioManager) this.f334f.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
            } else {
                Log.w("AppCompatDelegate", "Couldn't get audio manager");
            }
        }
        return zE;
    }

    private void x0(q qVar, KeyEvent keyEvent) {
        int i6;
        ViewGroup.LayoutParams layoutParams;
        if (qVar.f388o || this.N) {
            return;
        }
        if (qVar.f374a == 0) {
            if ((this.f334f.getResources().getConfiguration().screenLayout & 15) == 4) {
                return;
            }
        }
        Window.Callback callbackF0 = f0();
        if (callbackF0 != null && !callbackF0.onMenuOpened(qVar.f374a, qVar.f383j)) {
            O(qVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f334f.getSystemService("window");
        if (windowManager != null && A0(qVar, keyEvent)) {
            ViewGroup viewGroup = qVar.f380g;
            if (viewGroup != null && !qVar.f390q) {
                View view = qVar.f382i;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i6 = -1;
                }
                qVar.f387n = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i6, -2, qVar.f377d, qVar.f378e, 1002, 8519680, -3);
                layoutParams2.gravity = qVar.f376c;
                layoutParams2.windowAnimations = qVar.f379f;
                windowManager.addView(qVar.f380g, layoutParams2);
                qVar.f388o = true;
            }
            if (viewGroup == null) {
                if (!i0(qVar) || qVar.f380g == null) {
                    return;
                }
            } else if (qVar.f390q && viewGroup.getChildCount() > 0) {
                qVar.f380g.removeAllViews();
            }
            if (!h0(qVar) || !qVar.b()) {
                qVar.f390q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = qVar.f381h.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            qVar.f380g.setBackgroundResource(qVar.f375b);
            ViewParent parent = qVar.f381h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(qVar.f381h);
            }
            qVar.f380g.addView(qVar.f381h, layoutParams3);
            if (!qVar.f381h.hasFocus()) {
                qVar.f381h.requestFocus();
            }
            i6 = -2;
            qVar.f387n = false;
            WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i6, -2, qVar.f377d, qVar.f378e, 1002, 8519680, -3);
            layoutParams22.gravity = qVar.f376c;
            layoutParams22.windowAnimations = qVar.f379f;
            windowManager.addView(qVar.f380g, layoutParams22);
            qVar.f388o = true;
        }
    }

    private boolean z0(q qVar, int i6, KeyEvent keyEvent, int i7) {
        androidx.appcompat.view.menu.e eVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((qVar.f386m || A0(qVar, keyEvent)) && (eVar = qVar.f383j) != null) {
            zPerformShortcut = eVar.performShortcut(i6, keyEvent, i7);
        }
        if (zPerformShortcut && (i7 & 1) == 0 && this.f341m == null) {
            O(qVar, true);
        }
        return zPerformShortcut;
    }

    @Override // androidx.appcompat.app.c
    public void A(int i6) {
        W();
        ViewGroup viewGroup = (ViewGroup) this.f351w.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f334f).inflate(i6, viewGroup);
        this.f336h.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.c
    public void B(View view) {
        W();
        ViewGroup viewGroup = (ViewGroup) this.f351w.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f336h.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.c
    public void C(View view, ViewGroup.LayoutParams layoutParams) {
        W();
        ViewGroup viewGroup = (ViewGroup) this.f351w.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f336h.a().onContentChanged();
    }

    @Override // androidx.appcompat.app.c
    public void D(int i6) {
        this.P = i6;
    }

    final boolean D0() {
        ViewGroup viewGroup;
        return this.f350v && (viewGroup = this.f351w) != null && b0.R(viewGroup);
    }

    @Override // androidx.appcompat.app.c
    public final void E(CharSequence charSequence) {
        this.f340l = charSequence;
        d1 d1Var = this.f341m;
        if (d1Var != null) {
            d1Var.setWindowTitle(charSequence);
            return;
        }
        if (y0() != null) {
            y0().t(charSequence);
            return;
        }
        TextView textView = this.f352x;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public boolean F() {
        return G(true);
    }

    public h.b F0(b.a aVar) {
        d.a aVar2;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        h.b bVar = this.f344p;
        if (bVar != null) {
            bVar.c();
        }
        g gVar = new g(aVar);
        androidx.appcompat.app.a aVarM = m();
        if (aVarM != null) {
            h.b bVarU = aVarM.u(gVar);
            this.f344p = bVarU;
            if (bVarU != null && (aVar2 = this.f337i) != null) {
                aVar2.f(bVarU);
            }
        }
        if (this.f344p == null) {
            this.f344p = G0(gVar);
        }
        return this.f344p;
    }

    h.b G0(b.a aVar) {
        h.b bVarD;
        Context dVar;
        d.a aVar2;
        V();
        h.b bVar = this.f344p;
        if (bVar != null) {
            bVar.c();
        }
        if (!(aVar instanceof g)) {
            aVar = new g(aVar);
        }
        d.a aVar3 = this.f337i;
        if (aVar3 == null || this.N) {
            bVarD = null;
        } else {
            try {
                bVarD = aVar3.d(aVar);
            } catch (AbstractMethodError unused) {
                bVarD = null;
            }
        }
        if (bVarD != null) {
            this.f344p = bVarD;
        } else {
            if (this.f345q == null) {
                if (this.E) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f334f.getTheme();
                    theme.resolveAttribute(b.a.f2710d, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f334f.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        dVar = new h.d(this.f334f, 0);
                        dVar.getTheme().setTo(themeNewTheme);
                    } else {
                        dVar = this.f334f;
                    }
                    this.f345q = new ActionBarContextView(dVar);
                    PopupWindow popupWindow = new PopupWindow(dVar, (AttributeSet) null, b.a.f2712f);
                    this.f346r = popupWindow;
                    androidx.core.widget.k.b(popupWindow, 2);
                    this.f346r.setContentView(this.f345q);
                    this.f346r.setWidth(-1);
                    dVar.getTheme().resolveAttribute(b.a.f2708b, typedValue, true);
                    this.f345q.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, dVar.getResources().getDisplayMetrics()));
                    this.f346r.setHeight(-2);
                    this.f347s = new RunnableC0009d();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.f351w.findViewById(b.f.f2785h);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(a0()));
                        this.f345q = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (this.f345q != null) {
                V();
                this.f345q.k();
                h.e eVar = new h.e(this.f345q.getContext(), this.f345q, aVar, this.f346r == null);
                if (aVar.b(eVar, eVar.e())) {
                    eVar.k();
                    this.f345q.h(eVar);
                    this.f344p = eVar;
                    if (D0()) {
                        this.f345q.setAlpha(0.0f);
                        r0 r0VarA = b0.d(this.f345q).a(1.0f);
                        this.f348t = r0VarA;
                        r0VarA.f(new e());
                    } else {
                        this.f345q.setAlpha(1.0f);
                        this.f345q.setVisibility(0);
                        this.f345q.sendAccessibilityEvent(32);
                        if (this.f345q.getParent() instanceof View) {
                            b0.i0((View) this.f345q.getParent());
                        }
                    }
                    if (this.f346r != null) {
                        this.f335g.getDecorView().post(this.f347s);
                    }
                } else {
                    this.f344p = null;
                }
            }
        }
        h.b bVar2 = this.f344p;
        if (bVar2 != null && (aVar2 = this.f337i) != null) {
            aVar2.f(bVar2);
        }
        return this.f344p;
    }

    void K(int i6, q qVar, Menu menu) {
        if (menu == null) {
            if (qVar == null && i6 >= 0) {
                q[] qVarArr = this.H;
                if (i6 < qVarArr.length) {
                    qVar = qVarArr[i6];
                }
            }
            if (qVar != null) {
                menu = qVar.f383j;
            }
        }
        if ((qVar == null || qVar.f388o) && !this.N) {
            this.f336h.a().onPanelClosed(i6, menu);
        }
    }

    void L(androidx.appcompat.view.menu.e eVar) {
        if (this.G) {
            return;
        }
        this.G = true;
        this.f341m.l();
        Window.Callback callbackF0 = f0();
        if (callbackF0 != null && !this.N) {
            callbackF0.onPanelClosed(108, eVar);
        }
        this.G = false;
    }

    final int L0(v0 v0Var, Rect rect) {
        boolean z5;
        boolean z6;
        int i6 = v0Var != null ? v0Var.i() : rect != null ? rect.top : 0;
        ActionBarContextView actionBarContextView = this.f345q;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z5 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f345q.getLayoutParams();
            if (this.f345q.isShown()) {
                if (this.Y == null) {
                    this.Y = new Rect();
                    this.Z = new Rect();
                }
                Rect rect2 = this.Y;
                Rect rect3 = this.Z;
                if (v0Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(v0Var.g(), v0Var.i(), v0Var.h(), v0Var.f());
                }
                j2.a(this.f351w, rect2, rect3);
                int i7 = rect2.top;
                int i8 = rect2.left;
                int i9 = rect2.right;
                v0 v0VarH = b0.H(this.f351w);
                int iG = v0VarH == null ? 0 : v0VarH.g();
                int iH = v0VarH == null ? 0 : v0VarH.h();
                if (marginLayoutParams.topMargin == i7 && marginLayoutParams.leftMargin == i8 && marginLayoutParams.rightMargin == i9) {
                    z6 = false;
                } else {
                    marginLayoutParams.topMargin = i7;
                    marginLayoutParams.leftMargin = i8;
                    marginLayoutParams.rightMargin = i9;
                    z6 = true;
                }
                if (i7 <= 0 || this.f353y != null) {
                    View view = this.f353y;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i10 = marginLayoutParams2.height;
                        int i11 = marginLayoutParams.topMargin;
                        if (i10 != i11 || marginLayoutParams2.leftMargin != iG || marginLayoutParams2.rightMargin != iH) {
                            marginLayoutParams2.height = i11;
                            marginLayoutParams2.leftMargin = iG;
                            marginLayoutParams2.rightMargin = iH;
                            this.f353y.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f334f);
                    this.f353y = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iG;
                    layoutParams.rightMargin = iH;
                    this.f351w.addView(this.f353y, -1, layoutParams);
                }
                View view3 = this.f353y;
                z = view3 != null;
                if (z && view3.getVisibility() != 0) {
                    M0(this.f353y);
                }
                if (!this.D && z) {
                    i6 = 0;
                }
                z5 = z;
                z = z6;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z5 = false;
            } else {
                z5 = false;
                z = false;
            }
            if (z) {
                this.f345q.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.f353y;
        if (view4 != null) {
            view4.setVisibility(z5 ? 0 : 8);
        }
        return i6;
    }

    void N(int i6) {
        O(d0(i6, true), true);
    }

    void O(q qVar, boolean z5) {
        ViewGroup viewGroup;
        d1 d1Var;
        if (z5 && qVar.f374a == 0 && (d1Var = this.f341m) != null && d1Var.b()) {
            L(qVar.f383j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f334f.getSystemService("window");
        if (windowManager != null && qVar.f388o && (viewGroup = qVar.f380g) != null) {
            windowManager.removeView(viewGroup);
            if (z5) {
                K(qVar.f374a, qVar, null);
            }
        }
        qVar.f386m = false;
        qVar.f387n = false;
        qVar.f388o = false;
        qVar.f381h = null;
        qVar.f390q = true;
        if (this.I == qVar) {
            this.I = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View R(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z5;
        androidx.appcompat.app.e eVar;
        boolean zE0 = false;
        if (this.f332a0 == null) {
            String string = this.f334f.obtainStyledAttributes(b.j.f2966z0).getString(b.j.D0);
            if (string == null) {
                eVar = new androidx.appcompat.app.e();
            } else {
                try {
                    this.f332a0 = (androidx.appcompat.app.e) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    eVar = new androidx.appcompat.app.e();
                    this.f332a0 = eVar;
                }
            }
            this.f332a0 = eVar;
        }
        boolean z6 = f328c0;
        if (z6) {
            if (!(attributeSet instanceof XmlPullParser)) {
                zE0 = E0((ViewParent) view);
            } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                zE0 = true;
            }
            z5 = zE0;
        } else {
            z5 = false;
        }
        return this.f332a0.q(view, str, context, attributeSet, z5, z6, true, i2.b());
    }

    void S() {
        androidx.appcompat.view.menu.e eVar;
        d1 d1Var = this.f341m;
        if (d1Var != null) {
            d1Var.l();
        }
        if (this.f346r != null) {
            this.f335g.getDecorView().removeCallbacks(this.f347s);
            if (this.f346r.isShowing()) {
                try {
                    this.f346r.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f346r = null;
        }
        V();
        q qVarD0 = d0(0, false);
        if (qVarD0 == null || (eVar = qVarD0.f383j) == null) {
            return;
        }
        eVar.close();
    }

    boolean T(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f333e;
        if (((obj instanceof e.a) || (obj instanceof d.h)) && (decorView = this.f335g.getDecorView()) != null && e0.e.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f336h.a().dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? p0(keyCode, keyEvent) : s0(keyCode, keyEvent);
    }

    void U(int i6) {
        q qVarD0;
        q qVarD02 = d0(i6, true);
        if (qVarD02.f383j != null) {
            Bundle bundle = new Bundle();
            qVarD02.f383j.Q(bundle);
            if (bundle.size() > 0) {
                qVarD02.f392s = bundle;
            }
            qVarD02.f383j.d0();
            qVarD02.f383j.clear();
        }
        qVarD02.f391r = true;
        qVarD02.f390q = true;
        if ((i6 != 108 && i6 != 0) || this.f341m == null || (qVarD0 = d0(0, false)) == null) {
            return;
        }
        qVarD0.f386m = false;
        A0(qVarD0, null);
    }

    void V() {
        r0 r0Var = this.f348t;
        if (r0Var != null) {
            r0Var.b();
        }
    }

    q Y(Menu menu) {
        q[] qVarArr = this.H;
        int length = qVarArr != null ? qVarArr.length : 0;
        for (int i6 = 0; i6 < length; i6++) {
            q qVar = qVarArr[i6];
            if (qVar != null && qVar.f383j == menu) {
                return qVar;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        q qVarY;
        Window.Callback callbackF0 = f0();
        if (callbackF0 == null || this.N || (qVarY = Y(eVar.D())) == null) {
            return false;
        }
        return callbackF0.onMenuItemSelected(qVarY.f374a, menuItem);
    }

    final Context a0() {
        androidx.appcompat.app.a aVarM = m();
        Context contextK = aVarM != null ? aVarM.k() : null;
        return contextK == null ? this.f334f : contextK;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        B0(true);
    }

    @Override // androidx.appcompat.app.c
    public void d(View view, ViewGroup.LayoutParams layoutParams) {
        W();
        ((ViewGroup) this.f351w.findViewById(R.id.content)).addView(view, layoutParams);
        this.f336h.a().onContentChanged();
    }

    protected q d0(int i6, boolean z5) {
        q[] qVarArr = this.H;
        if (qVarArr == null || qVarArr.length <= i6) {
            q[] qVarArr2 = new q[i6 + 1];
            if (qVarArr != null) {
                System.arraycopy(qVarArr, 0, qVarArr2, 0, qVarArr.length);
            }
            this.H = qVarArr2;
            qVarArr = qVarArr2;
        }
        q qVar = qVarArr[i6];
        if (qVar != null) {
            return qVar;
        }
        q qVar2 = new q(i6);
        qVarArr[i6] = qVar2;
        return qVar2;
    }

    final CharSequence e0() {
        Object obj = this.f333e;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f340l;
    }

    @Override // androidx.appcompat.app.c
    public Context f(Context context) {
        this.K = true;
        int iN0 = n0(context, J());
        if (f331f0 && (context instanceof ContextThemeWrapper)) {
            try {
                o.a((ContextThemeWrapper) context, P(context, iN0, null));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof h.d) {
            try {
                ((h.d) context).a(P(context, iN0, null));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f330e0) {
            return super.f(context);
        }
        try {
            Configuration configuration = context.getPackageManager().getResourcesForApplication(context.getApplicationInfo()).getConfiguration();
            Configuration configuration2 = context.getResources().getConfiguration();
            Configuration configurationP = P(context, iN0, configuration.equals(configuration2) ? null : Z(configuration, configuration2));
            h.d dVar = new h.d(context, b.i.f2838c);
            dVar.a(configurationP);
            boolean z5 = false;
            try {
                z5 = context.getTheme() != null;
            } catch (NullPointerException unused3) {
            }
            if (z5) {
                f.b.a(dVar.getTheme());
            }
            return super.f(dVar);
        } catch (PackageManager.NameNotFoundException e6) {
            throw new RuntimeException("Application failed to obtain resources from itself", e6);
        }
    }

    final Window.Callback f0() {
        return this.f335g.getCallback();
    }

    @Override // androidx.appcompat.app.c
    public View i(int i6) {
        W();
        return this.f335g.findViewById(i6);
    }

    @Override // androidx.appcompat.app.c
    public int k() {
        return this.O;
    }

    @Override // androidx.appcompat.app.c
    public MenuInflater l() {
        if (this.f339k == null) {
            g0();
            androidx.appcompat.app.a aVar = this.f338j;
            this.f339k = new h.g(aVar != null ? aVar.k() : this.f334f);
        }
        return this.f339k;
    }

    @Override // androidx.appcompat.app.c
    public androidx.appcompat.app.a m() {
        g0();
        return this.f338j;
    }

    public boolean m0() {
        return this.f349u;
    }

    @Override // androidx.appcompat.app.c
    public void n() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f334f);
        if (layoutInflaterFrom.getFactory() == null) {
            e0.f.a(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof d) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    int n0(Context context, int i6) {
        j jVarC0;
        if (i6 == -100) {
            return -1;
        }
        if (i6 != -1) {
            if (i6 != 0) {
                if (i6 != 1 && i6 != 2) {
                    if (i6 != 3) {
                        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    }
                    jVarC0 = b0(context);
                }
            } else {
                if (Build.VERSION.SDK_INT >= 23 && ((UiModeManager) context.getApplicationContext().getSystemService(UiModeManager.class)).getNightMode() == 0) {
                    return -1;
                }
                jVarC0 = c0(context);
            }
            return jVarC0.c();
        }
        return i6;
    }

    @Override // androidx.appcompat.app.c
    public void o() {
        androidx.appcompat.app.a aVarM = m();
        if (aVarM == null || !aVarM.l()) {
            k0(0);
        }
    }

    boolean o0() {
        h.b bVar = this.f344p;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        androidx.appcompat.app.a aVarM = m();
        return aVarM != null && aVarM.h();
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return R(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.c
    public void p(Configuration configuration) {
        androidx.appcompat.app.a aVarM;
        if (this.B && this.f350v && (aVarM = m()) != null) {
            aVarM.m(configuration);
        }
        androidx.appcompat.widget.j.b().g(this.f334f);
        G(false);
    }

    boolean p0(int i6, KeyEvent keyEvent) {
        if (i6 == 4) {
            this.J = (keyEvent.getFlags() & 128) != 0;
        } else if (i6 == 82) {
            q0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.c
    public void q(Bundle bundle) {
        String strC;
        this.K = true;
        G(false);
        X();
        Object obj = this.f333e;
        if (obj instanceof Activity) {
            try {
                strC = t.j.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                androidx.appcompat.app.a aVarY0 = y0();
                if (aVarY0 == null) {
                    this.X = true;
                } else {
                    aVarY0.r(true);
                }
            }
            androidx.appcompat.app.c.c(this);
        }
        this.L = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    @Override // androidx.appcompat.app.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void r() {
        if (this.f333e instanceof Activity) {
            androidx.appcompat.app.c.x(this);
        }
        if (this.U) {
            this.f335g.getDecorView().removeCallbacks(this.W);
        }
        this.M = false;
        this.N = true;
        if (this.O != -100) {
            Object obj = this.f333e;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f327b0.put(this.f333e.getClass().getName(), Integer.valueOf(this.O));
            } else {
                f327b0.remove(this.f333e.getClass().getName());
            }
        }
        androidx.appcompat.app.a aVar = this.f338j;
        if (aVar != null) {
            aVar.n();
        }
        M();
    }

    boolean r0(int i6, KeyEvent keyEvent) {
        androidx.appcompat.app.a aVarM = m();
        if (aVarM != null && aVarM.o(i6, keyEvent)) {
            return true;
        }
        q qVar = this.I;
        if (qVar != null && z0(qVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            q qVar2 = this.I;
            if (qVar2 != null) {
                qVar2.f387n = true;
            }
            return true;
        }
        if (this.I == null) {
            q qVarD0 = d0(0, true);
            A0(qVarD0, keyEvent);
            boolean zZ0 = z0(qVarD0, keyEvent.getKeyCode(), keyEvent, 1);
            qVarD0.f386m = false;
            if (zZ0) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.c
    public void s(Bundle bundle) {
        W();
    }

    boolean s0(int i6, KeyEvent keyEvent) {
        if (i6 == 4) {
            boolean z5 = this.J;
            this.J = false;
            q qVarD0 = d0(0, false);
            if (qVarD0 != null && qVarD0.f388o) {
                if (!z5) {
                    O(qVarD0, true);
                }
                return true;
            }
            if (o0()) {
                return true;
            }
        } else if (i6 == 82) {
            t0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.c
    public void t() {
        androidx.appcompat.app.a aVarM = m();
        if (aVarM != null) {
            aVarM.s(true);
        }
    }

    @Override // androidx.appcompat.app.c
    public void u(Bundle bundle) {
    }

    void u0(int i6) {
        androidx.appcompat.app.a aVarM;
        if (i6 != 108 || (aVarM = m()) == null) {
            return;
        }
        aVarM.i(true);
    }

    @Override // androidx.appcompat.app.c
    public void v() {
        this.M = true;
        F();
    }

    void v0(int i6) {
        if (i6 == 108) {
            androidx.appcompat.app.a aVarM = m();
            if (aVarM != null) {
                aVarM.i(false);
                return;
            }
            return;
        }
        if (i6 == 0) {
            q qVarD0 = d0(i6, true);
            if (qVarD0.f388o) {
                O(qVarD0, false);
            }
        }
    }

    @Override // androidx.appcompat.app.c
    public void w() {
        this.M = false;
        androidx.appcompat.app.a aVarM = m();
        if (aVarM != null) {
            aVarM.s(false);
        }
    }

    void w0(ViewGroup viewGroup) {
    }

    final androidx.appcompat.app.a y0() {
        return this.f338j;
    }

    @Override // androidx.appcompat.app.c
    public boolean z(int i6) {
        int iC0 = C0(i6);
        if (this.F && iC0 == 108) {
            return false;
        }
        if (this.B && iC0 == 1) {
            this.B = false;
        }
        if (iC0 == 1) {
            H0();
            this.F = true;
            return true;
        }
        if (iC0 == 2) {
            H0();
            this.f354z = true;
            return true;
        }
        if (iC0 == 5) {
            H0();
            this.A = true;
            return true;
        }
        if (iC0 == 10) {
            H0();
            this.D = true;
            return true;
        }
        if (iC0 == 108) {
            H0();
            this.B = true;
            return true;
        }
        if (iC0 != 109) {
            return this.f335g.requestFeature(iC0);
        }
        H0();
        this.C = true;
        return true;
    }

    d(Dialog dialog, d.a aVar) {
        this(dialog.getContext(), dialog.getWindow(), aVar, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private d(Context context, Window window, d.a aVar, Object obj) {
        AppCompatActivity appCompatActivityI0;
        this.f348t = null;
        this.f349u = true;
        this.O = -100;
        this.W = new a();
        this.f334f = context;
        this.f337i = aVar;
        this.f333e = obj;
        if (this.O == -100 && (obj instanceof Dialog) && (appCompatActivityI0 = I0()) != null) {
            this.O = appCompatActivityI0.u().k();
        }
        if (this.O == -100) {
            l.g gVar = f327b0;
            Integer num = (Integer) gVar.get(obj.getClass().getName());
            if (num != null) {
                this.O = num.intValue();
                gVar.remove(obj.getClass().getName());
            }
        }
        if (window != null) {
            I(window);
        }
        androidx.appcompat.widget.j.h();
    }
}
