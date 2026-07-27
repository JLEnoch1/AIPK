package defpackage;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.database.ContentObserver;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.baidu.mapapi.map.WeightedLatLng;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.cntrust.securecore.bean.Algorithm;
import com.zcy.android.lib.filepicker.R;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class op3 {
    private static final int p = R.id.immersion_status_bar_view;
    private static final int q = R.id.immersion_navigation_bar_view;
    private static Map<String, op3> r = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f24893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Window f24894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ViewGroup f24895c;
    private ViewGroup d;
    private yj f;
    private String g;
    private int h = 0;
    private int i = 0;
    private boolean j = true;
    private ContentObserver k = null;
    private Map<String, ak> l = new HashMap();
    private boolean m = false;
    private int n = 0;
    private boolean o = false;
    private ak e = new ak();

    class a extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f24896a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Handler handler, View view) {
            super(handler);
            this.f24896a = view;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            int i;
            if (!op3.this.e.z || !op3.this.e.A) {
                this.f24896a.setVisibility(8);
                return;
            }
            op3 op3Var = op3.this;
            op3Var.f = new yj(op3Var.f24893a);
            int paddingBottom = op3.this.d.getPaddingBottom();
            int paddingRight = op3.this.d.getPaddingRight();
            if (op3.this.f24893a != null && op3.this.f24893a.getContentResolver() != null) {
                if (Settings.System.getInt(op3.this.f24893a.getContentResolver(), "navigationbar_is_min", 0) == 1) {
                    this.f24896a.setVisibility(8);
                    paddingBottom = 0;
                    paddingRight = 0;
                } else {
                    if (op3.this.h == 0) {
                        op3 op3Var2 = op3.this;
                        op3Var2.h = op3Var2.f.d();
                    }
                    if (op3.this.i == 0) {
                        op3 op3Var3 = op3.this;
                        op3Var3.i = op3Var3.f.f();
                    }
                    if (!op3.this.e.g) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f24896a.getLayoutParams();
                        if (op3.this.f.l()) {
                            layoutParams.height = op3.this.h;
                            layoutParams.gravity = 80;
                            i = op3.this.h;
                            paddingRight = 0;
                        } else {
                            layoutParams.width = op3.this.i;
                            layoutParams.gravity = GravityCompat.END;
                            paddingRight = op3.this.i;
                            i = 0;
                        }
                        this.f24896a.setLayoutParams(layoutParams);
                        this.f24896a.setVisibility(0);
                        paddingBottom = i;
                    }
                }
            }
            op3.this.d.setPadding(0, op3.this.d.getPaddingTop(), paddingRight, paddingBottom);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup.LayoutParams f24898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f24899b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Activity f24900c;

        b(ViewGroup.LayoutParams layoutParams, View view, Activity activity) {
            this.f24898a = layoutParams;
            this.f24899b = view;
            this.f24900c = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f24898a.height = this.f24899b.getHeight() + op3.o(this.f24900c);
            View view = this.f24899b;
            view.setPadding(view.getPaddingLeft(), this.f24899b.getPaddingTop() + op3.o(this.f24900c), this.f24899b.getPaddingRight(), this.f24899b.getPaddingBottom());
        }
    }

    private op3(Activity activity) {
        this.f24893a = activity;
        this.f24894b = activity.getWindow();
        this.g = this.f24893a.toString();
        ViewGroup viewGroup = (ViewGroup) this.f24894b.getDecorView();
        this.f24895c = viewGroup;
        this.d = (ViewGroup) viewGroup.findViewById(android.R.id.content);
    }

    public static void A(Activity activity, View view) {
        if (activity == null || view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = o(activity);
        view.setLayoutParams(layoutParams);
    }

    public static void B(Activity activity, View view) {
        if (activity == null || view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i = layoutParams.height;
        if (i == -2 || i == -1) {
            view.post(new b(layoutParams, view, activity));
        } else {
            layoutParams.height = i + o(activity);
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop() + o(activity), view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    public static void C(Activity activity, View view) {
        if (activity == null || view == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin + o(activity), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
    }

    private void D() {
        FrameLayout.LayoutParams layoutParams;
        ViewGroup viewGroup = this.f24895c;
        int i = q;
        View viewFindViewById = viewGroup.findViewById(i);
        if (viewFindViewById == null) {
            viewFindViewById = new View(this.f24893a);
            viewFindViewById.setId(i);
            this.f24895c.addView(viewFindViewById);
        }
        if (this.f.l()) {
            layoutParams = new FrameLayout.LayoutParams(-1, this.f.d());
            layoutParams.gravity = 80;
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.f.f(), -1);
            layoutParams.gravity = GravityCompat.END;
        }
        viewFindViewById.setLayoutParams(layoutParams);
        ak akVar = this.e;
        viewFindViewById.setBackgroundColor(ColorUtils.blendARGB(akVar.f1305b, akVar.l, akVar.e));
        ak akVar2 = this.e;
        if (akVar2.z && akVar2.A && !akVar2.g) {
            viewFindViewById.setVisibility(0);
        } else {
            viewFindViewById.setVisibility(8);
        }
    }

    private void E() {
        ViewGroup viewGroup = this.f24895c;
        int i = p;
        View viewFindViewById = viewGroup.findViewById(i);
        if (viewFindViewById == null) {
            viewFindViewById = new View(this.f24893a);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.f.i());
            layoutParams.gravity = 48;
            viewFindViewById.setLayoutParams(layoutParams);
            viewFindViewById.setVisibility(0);
            viewFindViewById.setId(i);
            this.f24895c.addView(viewFindViewById);
        }
        ak akVar = this.e;
        if (akVar.j) {
            viewFindViewById.setBackgroundColor(ColorUtils.blendARGB(akVar.f1304a, akVar.k, akVar.d));
        } else {
            viewFindViewById.setBackgroundColor(ColorUtils.blendARGB(akVar.f1304a, 0, akVar.d));
        }
    }

    private void J() {
        if (this.e.m.size() != 0) {
            for (Map.Entry<View, Map<Integer, Integer>> entry : this.e.m.entrySet()) {
                View key = entry.getKey();
                Map<Integer, Integer> value = entry.getValue();
                Integer numValueOf = Integer.valueOf(this.e.f1304a);
                Integer numValueOf2 = Integer.valueOf(this.e.k);
                for (Map.Entry<Integer, Integer> entry2 : value.entrySet()) {
                    Integer key2 = entry2.getKey();
                    numValueOf2 = entry2.getValue();
                    numValueOf = key2;
                }
                if (key != null) {
                    if (Math.abs(this.e.n - 0.0f) == 0.0f) {
                        key.setBackgroundColor(ColorUtils.blendARGB(numValueOf.intValue(), numValueOf2.intValue(), this.e.d));
                    } else {
                        key.setBackgroundColor(ColorUtils.blendARGB(numValueOf.intValue(), numValueOf2.intValue(), this.e.n));
                    }
                }
            }
        }
    }

    public static op3 K(@NonNull Activity activity) {
        op3 op3Var = r.get(activity.toString());
        if (op3Var != null) {
            return op3Var;
        }
        op3 op3Var2 = new op3(activity);
        r.put(activity.toString(), op3Var2);
        return op3Var2;
    }

    private void j() {
        if (this.m) {
            return;
        }
        int i = this.n;
        if (i == 1) {
            B(this.f24893a, this.e.t);
            this.m = true;
        } else if (i == 2) {
            C(this.f24893a, this.e.t);
            this.m = true;
        } else {
            if (i != 3) {
                return;
            }
            A(this.f24893a, this.e.u);
            this.m = true;
        }
    }

    private void k() {
        if (!zj.h()) {
            l();
            return;
        }
        m();
        if (this.j) {
            if (zj.g() || zj.h()) {
                n();
            }
        }
    }

    private void l() {
        int childCount = this.d.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.d.getChildAt(i);
            if ((childAt instanceof ViewGroup) && !(childAt instanceof DrawerLayout) && childAt.getFitsSystemWindows()) {
                this.d.setPadding(0, this.e.w ? this.f.a() : 0, 0, 0);
                return;
            }
        }
        int i2 = (this.e.s && this.n == 4) ? this.f.i() : 0;
        if (this.e.w) {
            i2 = this.f.i() + this.f.a();
        }
        this.d.setPadding(0, i2, 0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m() {
        /*
            r5 = this;
            android.view.ViewGroup r0 = r5.d
            int r0 = r0.getChildCount()
            r1 = 0
            r2 = 0
        L8:
            if (r2 >= r0) goto L36
            android.view.ViewGroup r3 = r5.d
            android.view.View r3 = r3.getChildAt(r2)
            boolean r4 = r3 instanceof android.view.ViewGroup
            if (r4 == 0) goto L33
            boolean r4 = r3 instanceof androidx.drawerlayout.widget.DrawerLayout
            if (r4 == 0) goto L19
            goto L33
        L19:
            boolean r3 = r3.getFitsSystemWindows()
            if (r3 == 0) goto L33
            ak r0 = r5.e
            boolean r0 = r0.w
            if (r0 == 0) goto L2c
            yj r0 = r5.f
            int r0 = r0.a()
            goto L2d
        L2c:
            r0 = 0
        L2d:
            android.view.ViewGroup r2 = r5.d
            r2.setPadding(r1, r0, r1, r1)
            return
        L33:
            int r2 = r2 + 1
            goto L8
        L36:
            ak r0 = r5.e
            boolean r0 = r0.s
            if (r0 == 0) goto L48
            int r0 = r5.n
            r2 = 4
            if (r0 != r2) goto L48
            yj r0 = r5.f
            int r0 = r0.i()
            goto L49
        L48:
            r0 = 0
        L49:
            ak r2 = r5.e
            boolean r2 = r2.w
            if (r2 == 0) goto L5c
            yj r0 = r5.f
            int r0 = r0.i()
            yj r2 = r5.f
            int r2 = r2.a()
            int r0 = r0 + r2
        L5c:
            yj r2 = r5.f
            boolean r2 = r2.k()
            if (r2 == 0) goto Lac
            ak r2 = r5.e
            boolean r3 = r2.z
            if (r3 == 0) goto Lac
            boolean r3 = r2.A
            if (r3 == 0) goto Lac
            boolean r2 = r2.f
            if (r2 != 0) goto L8a
            yj r2 = r5.f
            boolean r2 = r2.l()
            if (r2 == 0) goto L83
            yj r2 = r5.f
            int r2 = r2.d()
            r3 = r2
            r2 = 0
            goto L8c
        L83:
            yj r2 = r5.f
            int r2 = r2.f()
            goto L8b
        L8a:
            r2 = 0
        L8b:
            r3 = 0
        L8c:
            ak r4 = r5.e
            boolean r4 = r4.g
            if (r4 == 0) goto L9d
            yj r4 = r5.f
            boolean r4 = r4.l()
            if (r4 == 0) goto L9b
            goto Lad
        L9b:
            r2 = 0
            goto Lae
        L9d:
            yj r4 = r5.f
            boolean r4 = r4.l()
            if (r4 != 0) goto Lae
            yj r2 = r5.f
            int r2 = r2.f()
            goto Lae
        Lac:
            r2 = 0
        Lad:
            r3 = 0
        Lae:
            android.view.ViewGroup r4 = r5.d
            r4.setPadding(r1, r0, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.op3.m():void");
    }

    private void n() {
        View viewFindViewById = this.f24895c.findViewById(q);
        if (viewFindViewById == null || this.k != null) {
            return;
        }
        this.k = new a(new Handler(), viewFindViewById);
        Activity activity = this.f24893a;
        if (activity == null || activity.getContentResolver() == null || this.k == null) {
            return;
        }
        this.f24893a.getContentResolver().registerContentObserver(Settings.System.getUriFor("navigationbar_is_min"), true, this.k);
    }

    @TargetApi(14)
    public static int o(@NonNull Activity activity) {
        return new yj(activity).i();
    }

    private int p(int i) {
        int i2 = this.e.h;
        if (i2 == 0) {
            i |= Algorithm.SGD_SM4_CFB_ID;
        } else if (i2 == 1) {
            i |= 514;
        } else if (i2 == 2) {
            i |= 518;
        } else if (i2 == 3) {
            i |= 0;
        }
        return i | 4096;
    }

    @RequiresApi(api = 21)
    private int r(int i) {
        if (!this.o) {
            this.e.f1306c = this.f24894b.getNavigationBarColor();
            this.o = true;
        }
        int i2 = i | 1024;
        ak akVar = this.e;
        if (akVar.f && akVar.z) {
            i2 |= 512;
        }
        this.f24894b.clearFlags(TTAdConstant.KEY_CLICK_AREA);
        if (this.f.k()) {
            this.f24894b.clearFlags(134217728);
        }
        this.f24894b.addFlags(Integer.MIN_VALUE);
        ak akVar2 = this.e;
        if (akVar2.j) {
            this.f24894b.setStatusBarColor(ColorUtils.blendARGB(akVar2.f1304a, akVar2.k, akVar2.d));
        } else {
            this.f24894b.setStatusBarColor(ColorUtils.blendARGB(akVar2.f1304a, 0, akVar2.d));
        }
        ak akVar3 = this.e;
        if (akVar3.z) {
            this.f24894b.setNavigationBarColor(ColorUtils.blendARGB(akVar3.f1305b, akVar3.l, akVar3.e));
        } else {
            this.f24894b.setNavigationBarColor(akVar3.f1306c);
        }
        return i2;
    }

    private void s() {
        this.f24894b.addFlags(TTAdConstant.KEY_CLICK_AREA);
        E();
        if (this.f.k() || zj.h() || zj.g()) {
            ak akVar = this.e;
            if (akVar.z && akVar.A) {
                this.f24894b.addFlags(134217728);
            } else {
                this.f24894b.clearFlags(134217728);
            }
            if (this.h == 0) {
                this.h = this.f.d();
            }
            if (this.i == 0) {
                this.i = this.f.f();
            }
            D();
        }
    }

    public static boolean t() {
        return zj.l() || zj.j() || Build.VERSION.SDK_INT >= 23;
    }

    private void u() {
        ak akVar = this.e;
        if (akVar.D == null) {
            akVar.D = kt1.q(this.f24893a, this.f24894b);
        }
        ak akVar2 = this.e;
        akVar2.D.r(akVar2);
        ak akVar3 = this.e;
        if (akVar3.x) {
            akVar3.D.p(akVar3.y);
        } else {
            akVar3.D.o(akVar3.y);
        }
    }

    private void x() {
        this.f = new yj(this.f24893a);
        if (!this.j) {
            op3 op3Var = r.get(this.f24893a.toString());
            Objects.requireNonNull(op3Var);
            op3Var.e.z = this.e.z;
            op3 op3Var2 = r.get(this.f24893a.toString());
            Objects.requireNonNull(op3Var2);
            op3Var2.e.A = this.e.A;
        }
        int i = Build.VERSION.SDK_INT;
        int iZ = 256;
        if (zj.h()) {
            s();
        } else {
            iZ = z(r(256));
        }
        int iP = p(iZ);
        k();
        this.f24894b.getDecorView().setSystemUiVisibility(iP);
        if (zj.l()) {
            y(this.f24894b, this.e.i);
        }
        if (zj.j()) {
            ak akVar = this.e;
            int i2 = akVar.v;
            if (i2 != 0) {
                n11.d(this.f24893a, i2);
            } else if (i < 23) {
                n11.e(this.f24893a, akVar.i);
            }
        }
    }

    @SuppressLint({"PrivateApi"})
    private void y(Window window, boolean z) {
        if (window != null) {
            Class<?> cls = window.getClass();
            try {
                Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
                int i = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
                Class<?> cls3 = Integer.TYPE;
                Method method = cls.getMethod("setExtraFlags", cls3, cls3);
                if (z) {
                    method.invoke(window, Integer.valueOf(i), Integer.valueOf(i));
                } else {
                    method.invoke(window, 0, Integer.valueOf(i));
                }
            } catch (Exception unused) {
            }
        }
    }

    private int z(int i) {
        return (Build.VERSION.SDK_INT < 23 || !this.e.i) ? i : i | 8192;
    }

    public op3 F(@ColorRes int i) {
        return G(ContextCompat.getColor(this.f24893a, i));
    }

    public op3 G(@ColorInt int i) {
        this.e.f1304a = i;
        return this;
    }

    public op3 H(boolean z) {
        return I(z, 0.0f);
    }

    public op3 I(boolean z, @FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY) float f) {
        ak akVar = this.e;
        akVar.i = z;
        if (!z) {
            akVar.v = 0;
        }
        if (t()) {
            this.e.d = 0.0f;
        } else {
            this.e.d = f;
        }
        return this;
    }

    public void q() {
        x();
        j();
        J();
        u();
    }

    public op3 v(@ColorRes int i) {
        return w(ContextCompat.getColor(this.f24893a, i));
    }

    public op3 w(@ColorInt int i) {
        ak akVar = this.e;
        akVar.f1305b = i;
        akVar.r = i;
        return this;
    }
}
