package io.sentry.android.replay.viewhierarchy;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import com.sun.jna.Callback;
import defpackage.ce0;
import defpackage.e31;
import defpackage.n8;
import defpackage.ov3;
import defpackage.pn1;
import defpackage.ra4;
import io.sentry.SentryOptions;
import io.sentry.android.replay.R;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred(parameters = 0)
@TargetApi(26)
public abstract class b {
    public static final a m = new a(null);
    public static final int n = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f22604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f22605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f22606c;
    private final int d;
    private final float e;
    private final int f;
    private final b g;
    private final boolean h;
    private boolean i;
    private final boolean j;
    private final Rect k;
    private List<? extends b> l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        private final boolean b(Class<?> cls, Set<String> set) {
            while (cls != null) {
                if (set.contains(cls.getName())) {
                    return true;
                }
                cls = cls.getSuperclass();
            }
            return false;
        }

        private final boolean c(View view, SentryOptions sentryOptions) {
            String strF = sentryOptions.getSessionReplay().f();
            if (strF == null) {
                return false;
            }
            return pn1.a(view.getClass().getName(), strF);
        }

        private final boolean d(ViewParent viewParent, SentryOptions sentryOptions) {
            String strN = sentryOptions.getSessionReplay().n();
            if (strN == null) {
                return false;
            }
            return pn1.a(viewParent.getClass().getName(), strN);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final boolean e(View view, SentryOptions sentryOptions) {
            boolean z;
            boolean z2;
            Object tag = view.getTag();
            String str = tag instanceof String ? (String) tag : null;
            if (str != null) {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                pn1.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                z = lowerCase != null && StringsKt__StringsKt.C(lowerCase, "sentry-unmask", false, 2, null);
            }
            if (!z) {
                int i = R.id.sentry_privacy;
                if (!pn1.a(view.getTag(i), "unmask")) {
                    Object tag2 = view.getTag();
                    String str2 = tag2 instanceof String ? (String) tag2 : null;
                    if (str2 != null) {
                        String lowerCase2 = str2.toLowerCase(Locale.ROOT);
                        pn1.e(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        z2 = lowerCase2 != null && StringsKt__StringsKt.C(lowerCase2, "sentry-mask", false, 2, null);
                    }
                    if (z2 || pn1.a(view.getTag(i), "mask")) {
                        return true;
                    }
                    if (!c(view, sentryOptions) && view.getParent() != null) {
                        ViewParent parent = view.getParent();
                        pn1.e(parent, "this.parent");
                        if (d(parent, sentryOptions)) {
                            return false;
                        }
                    }
                    Class<?> cls = view.getClass();
                    Set<String> setM = sentryOptions.getSessionReplay().m();
                    pn1.e(setM, "options.sessionReplay.unmaskViewClasses");
                    if (b(cls, setM)) {
                        return false;
                    }
                    Class<?> cls2 = view.getClass();
                    Set<String> setE = sentryOptions.getSessionReplay().e();
                    pn1.e(setE, "options.sessionReplay.maskViewClasses");
                    return b(cls2, setE);
                }
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x00cf  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final b a(View view, b bVar, int i, SentryOptions sentryOptions) {
            boolean z;
            pn1.f(view, "view");
            pn1.f(sentryOptions, "options");
            Pair<Boolean, Rect> pairE = ra4.e(view);
            boolean zBooleanValue = pairE.component1().booleanValue();
            Rect rectComponent2 = pairE.component2();
            boolean z2 = zBooleanValue && e(view, sentryOptions);
            if (view instanceof TextView) {
                if (bVar != null) {
                    bVar.l(true);
                }
                TextView textView = (TextView) view;
                Layout layout = textView.getLayout();
                return new e(layout != null ? new n8(layout) : null, Integer.valueOf(ra4.g(textView.getCurrentTextColor())), textView.getTotalPaddingLeft(), ra4.b(textView), textView.getX(), textView.getY(), textView.getWidth(), textView.getHeight(), (bVar != null ? bVar.d() : 0.0f) + textView.getElevation(), i, bVar, z2, true, zBooleanValue, rectComponent2);
            }
            if (!(view instanceof ImageView)) {
                return new C0693b(view.getX(), view.getY(), view.getWidth(), view.getHeight(), (bVar != null ? bVar.d() : 0.0f) + view.getElevation(), i, bVar, z2, false, zBooleanValue, rectComponent2);
            }
            if (bVar != null) {
                bVar.l(true);
            }
            ImageView imageView = (ImageView) view;
            float x = imageView.getX();
            float y = imageView.getY();
            int width = imageView.getWidth();
            int height = imageView.getHeight();
            float elevation = imageView.getElevation() + (bVar != null ? bVar.d() : 0.0f);
            if (z2) {
                Drawable drawable = imageView.getDrawable();
                if (drawable != null && ra4.d(drawable)) {
                    z = true;
                }
            } else {
                z = false;
            }
            return new c(x, y, width, height, elevation, i, bVar, z, true, zBooleanValue, rectComponent2);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.viewhierarchy.b$b, reason: collision with other inner class name */
    @StabilityInferred(parameters = 0)
    public static final class C0693b extends b {
        public C0693b(float f, float f2, int i, int i2, float f3, int i3, b bVar, boolean z, boolean z2, boolean z3, Rect rect) {
            super(f, f2, i, i2, f3, i3, bVar, z, z2, z3, rect, null);
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class c extends b {
        public c(float f, float f2, int i, int i2, float f3, int i3, b bVar, boolean z, boolean z2, boolean z3, Rect rect) {
            super(f, f2, i, i2, f3, i3, bVar, z, z2, z3, rect, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f22607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f22608b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f22609c;

        public d(b bVar, b bVar2, b bVar3) {
            this.f22607a = bVar;
            this.f22608b = bVar2;
            this.f22609c = bVar3;
        }

        public final b a() {
            return this.f22607a;
        }

        public final b b() {
            return this.f22608b;
        }

        public final b c() {
            return this.f22609c;
        }

        public final b d() {
            return this.f22607a;
        }

        public final b e() {
            return this.f22608b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return pn1.a(this.f22607a, dVar.f22607a) && pn1.a(this.f22608b, dVar.f22608b) && pn1.a(this.f22609c, dVar.f22609c);
        }

        public final b f() {
            return this.f22609c;
        }

        public int hashCode() {
            b bVar = this.f22607a;
            int iHashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
            b bVar2 = this.f22608b;
            int iHashCode2 = (iHashCode + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
            b bVar3 = this.f22609c;
            return iHashCode2 + (bVar3 != null ? bVar3.hashCode() : 0);
        }

        public String toString() {
            return "LCAResult(lca=" + this.f22607a + ", nodeSubtree=" + this.f22608b + ", otherNodeSubtree=" + this.f22609c + ')';
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class e extends b {
        private final ov3 o;
        private final Integer p;
        private final int q;
        private final int r;

        public /* synthetic */ e(ov3 ov3Var, Integer num, int i, int i2, float f, float f2, int i3, int i4, float f3, int i5, b bVar, boolean z, boolean z2, boolean z3, Rect rect, int i6, ce0 ce0Var) {
            this((i6 & 1) != 0 ? null : ov3Var, (i6 & 2) != 0 ? null : num, (i6 & 4) != 0 ? 0 : i, (i6 & 8) != 0 ? 0 : i2, f, f2, i3, i4, f3, i5, (i6 & 1024) != 0 ? null : bVar, (i6 & 2048) != 0 ? false : z, (i6 & 4096) != 0 ? false : z2, (i6 & 8192) != 0 ? false : z3, (i6 & 16384) != 0 ? null : rect);
        }

        public final Integer n() {
            return this.p;
        }

        public final ov3 o() {
            return this.o;
        }

        public final int p() {
            return this.q;
        }

        public final int q() {
            return this.r;
        }

        public e(ov3 ov3Var, Integer num, int i, int i2, float f, float f2, int i3, int i4, float f3, int i5, b bVar, boolean z, boolean z2, boolean z3, Rect rect) {
            super(f, f2, i3, i4, f3, i5, bVar, z, z2, z3, rect, null);
            this.o = ov3Var;
            this.p = num;
            this.q = i;
            this.r = i2;
        }
    }

    private b(float f, float f2, int i, int i2, float f3, int i3, b bVar, boolean z, boolean z2, boolean z3, Rect rect) {
        this.f22604a = f;
        this.f22605b = f2;
        this.f22606c = i;
        this.d = i2;
        this.e = f3;
        this.f = i3;
        this.g = bVar;
        this.h = z;
        this.i = z2;
        this.j = z3;
        this.k = rect;
    }

    public /* synthetic */ b(float f, float f2, int i, int i2, float f3, int i3, b bVar, boolean z, boolean z2, boolean z3, Rect rect, ce0 ce0Var) {
        this(f, f2, i, i2, f3, i3, bVar, z, z2, z3, rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final d b(b bVar, b bVar2) {
        b bVar3 = null;
        b bVar4 = pn1.a(this, bVar) ? this : null;
        b bVar5 = pn1.a(this, bVar2) ? this : null;
        List<? extends b> list = this.l;
        if (list != null) {
            pn1.c(list);
            for (b bVar6 : list) {
                d dVarB = bVar6.b(bVar, bVar2);
                if (dVarB.d() != null) {
                    return dVarB;
                }
                if (dVarB.e() != null) {
                    bVar4 = bVar6;
                }
                if (dVarB.f() != null) {
                    bVar5 = bVar6;
                }
            }
        }
        if (bVar4 != null && bVar5 != null) {
            bVar3 = this;
        }
        return new d(bVar3, bVar4, bVar5);
    }

    public final int c() {
        return this.f;
    }

    public final float d() {
        return this.e;
    }

    public final int e() {
        return this.d;
    }

    public final boolean f() {
        return this.h;
    }

    public final Rect g() {
        return this.k;
    }

    public final int h() {
        return this.f22606c;
    }

    public final boolean i() {
        return this.i;
    }

    public final boolean j() {
        return this.j;
    }

    public final void k(List<? extends b> list) {
        this.l = list;
    }

    public final void l(boolean z) {
        for (b bVar = this.g; bVar != null; bVar = bVar.g) {
            bVar.i = z;
        }
    }

    public final void m(e31<? super b, Boolean> e31Var) {
        List<? extends b> list;
        pn1.f(e31Var, Callback.METHOD_NAME);
        if (!e31Var.invoke(this).booleanValue() || (list = this.l) == null) {
            return;
        }
        pn1.c(list);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((b) it.next()).m(e31Var);
        }
    }
}
