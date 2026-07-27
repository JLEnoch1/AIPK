package io.sentry.android.replay.viewhierarchy;

import android.annotation.TargetApi;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.runtime.internal.StabilityInferred;
import com.sun.jna.Callback;
import defpackage.ce0;
import defpackage.e31;
import defpackage.ov3;
import defpackage.pn1;
import io.sentry.SentryOptions;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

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
            To view partially-correct add '--show-bad-code' argument
        */
        private final boolean e(android.view.View r9, io.sentry.SentryOptions r10) {
            /*
                r8 = this;
                java.lang.Object r0 = r9.getTag()
                boolean r1 = r0 instanceof java.lang.String
                r2 = 0
                if (r1 == 0) goto Lc
                java.lang.String r0 = (java.lang.String) r0
                goto Ld
            Lc:
                r0 = r2
            Ld:
                r1 = 2
                java.lang.String r3 = "this as java.lang.String).toLowerCase(Locale.ROOT)"
                r4 = 1
                r5 = 0
                if (r0 == 0) goto L29
                java.util.Locale r6 = java.util.Locale.ROOT
                java.lang.String r0 = r0.toLowerCase(r6)
                defpackage.pn1.e(r0, r3)
                if (r0 == 0) goto L29
                java.lang.String r6 = "sentry-unmask"
                boolean r0 = kotlin.text.h.C(r0, r6, r5, r1, r2)
                if (r0 != r4) goto L29
                r0 = 1
                goto L2a
            L29:
                r0 = 0
            L2a:
                if (r0 != 0) goto Lba
                int r0 = io.sentry.android.replay.R.id.sentry_privacy
                java.lang.Object r6 = r9.getTag(r0)
                java.lang.String r7 = "unmask"
                boolean r6 = defpackage.pn1.a(r6, r7)
                if (r6 == 0) goto L3c
                goto Lba
            L3c:
                java.lang.Object r6 = r9.getTag()
                boolean r7 = r6 instanceof java.lang.String
                if (r7 == 0) goto L47
                java.lang.String r6 = (java.lang.String) r6
                goto L48
            L47:
                r6 = r2
            L48:
                if (r6 == 0) goto L5f
                java.util.Locale r7 = java.util.Locale.ROOT
                java.lang.String r6 = r6.toLowerCase(r7)
                defpackage.pn1.e(r6, r3)
                if (r6 == 0) goto L5f
                java.lang.String r3 = "sentry-mask"
                boolean r1 = kotlin.text.h.C(r6, r3, r5, r1, r2)
                if (r1 != r4) goto L5f
                r1 = 1
                goto L60
            L5f:
                r1 = 0
            L60:
                if (r1 != 0) goto Lb9
                java.lang.Object r0 = r9.getTag(r0)
                java.lang.String r1 = "mask"
                boolean r0 = defpackage.pn1.a(r0, r1)
                if (r0 == 0) goto L6f
                goto Lb9
            L6f:
                boolean r0 = r8.c(r9, r10)
                if (r0 != 0) goto L8b
                android.view.ViewParent r0 = r9.getParent()
                if (r0 == 0) goto L8b
                android.view.ViewParent r0 = r9.getParent()
                java.lang.String r1 = "this.parent"
                defpackage.pn1.e(r0, r1)
                boolean r0 = r8.d(r0, r10)
                if (r0 == 0) goto L8b
                return r5
            L8b:
                java.lang.Class r0 = r9.getClass()
                io.sentry.SentryReplayOptions r1 = r10.getSessionReplay()
                java.util.Set r1 = r1.m()
                java.lang.String r2 = "options.sessionReplay.unmaskViewClasses"
                defpackage.pn1.e(r1, r2)
                boolean r0 = r8.b(r0, r1)
                if (r0 == 0) goto La3
                return r5
            La3:
                java.lang.Class r9 = r9.getClass()
                io.sentry.SentryReplayOptions r10 = r10.getSessionReplay()
                java.util.Set r10 = r10.e()
                java.lang.String r0 = "options.sessionReplay.maskViewClasses"
                defpackage.pn1.e(r10, r0)
                boolean r9 = r8.b(r9, r10)
                return r9
            Lb9:
                return r4
            Lba:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.viewhierarchy.b.a.e(android.view.View, io.sentry.SentryOptions):boolean");
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x00cf  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final io.sentry.android.replay.viewhierarchy.b a(android.view.View r19, io.sentry.android.replay.viewhierarchy.b r20, int r21, io.sentry.SentryOptions r22) {
            /*
                Method dump skipped, instruction units count: 273
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.viewhierarchy.b.a.a(android.view.View, io.sentry.android.replay.viewhierarchy.b, int, io.sentry.SentryOptions):io.sentry.android.replay.viewhierarchy.b");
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
