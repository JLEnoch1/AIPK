package h3;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final h3.c f10909m = new i(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    d f10910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    d f10911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    d f10912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    d f10913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    h3.c f10914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    h3.c f10915f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    h3.c f10916g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    h3.c f10917h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    f f10918i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    f f10919j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    f f10920k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    f f10921l;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f10922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private d f10923b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f10924c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d f10925d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private h3.c f10926e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private h3.c f10927f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private h3.c f10928g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private h3.c f10929h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private f f10930i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private f f10931j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private f f10932k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private f f10933l;

        public b() {
            this.f10922a = h.b();
            this.f10923b = h.b();
            this.f10924c = h.b();
            this.f10925d = h.b();
            this.f10926e = new h3.a(0.0f);
            this.f10927f = new h3.a(0.0f);
            this.f10928g = new h3.a(0.0f);
            this.f10929h = new h3.a(0.0f);
            this.f10930i = h.c();
            this.f10931j = h.c();
            this.f10932k = h.c();
            this.f10933l = h.c();
        }

        private static float n(d dVar) {
            if (dVar instanceof j) {
                return ((j) dVar).f10908a;
            }
            if (dVar instanceof e) {
                return ((e) dVar).f10857a;
            }
            return -1.0f;
        }

        public b A(float f6) {
            this.f10926e = new h3.a(f6);
            return this;
        }

        public b B(h3.c cVar) {
            this.f10926e = cVar;
            return this;
        }

        public b C(int i6, h3.c cVar) {
            return D(h.a(i6)).F(cVar);
        }

        public b D(d dVar) {
            this.f10923b = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                E(fN);
            }
            return this;
        }

        public b E(float f6) {
            this.f10927f = new h3.a(f6);
            return this;
        }

        public b F(h3.c cVar) {
            this.f10927f = cVar;
            return this;
        }

        public k m() {
            return new k(this);
        }

        public b o(float f6) {
            return A(f6).E(f6).w(f6).s(f6);
        }

        public b p(h3.c cVar) {
            return B(cVar).F(cVar).x(cVar).t(cVar);
        }

        public b q(int i6, h3.c cVar) {
            return r(h.a(i6)).t(cVar);
        }

        public b r(d dVar) {
            this.f10925d = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                s(fN);
            }
            return this;
        }

        public b s(float f6) {
            this.f10929h = new h3.a(f6);
            return this;
        }

        public b t(h3.c cVar) {
            this.f10929h = cVar;
            return this;
        }

        public b u(int i6, h3.c cVar) {
            return v(h.a(i6)).x(cVar);
        }

        public b v(d dVar) {
            this.f10924c = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                w(fN);
            }
            return this;
        }

        public b w(float f6) {
            this.f10928g = new h3.a(f6);
            return this;
        }

        public b x(h3.c cVar) {
            this.f10928g = cVar;
            return this;
        }

        public b y(int i6, h3.c cVar) {
            return z(h.a(i6)).B(cVar);
        }

        public b z(d dVar) {
            this.f10922a = dVar;
            float fN = n(dVar);
            if (fN != -1.0f) {
                A(fN);
            }
            return this;
        }

        public b(k kVar) {
            this.f10922a = h.b();
            this.f10923b = h.b();
            this.f10924c = h.b();
            this.f10925d = h.b();
            this.f10926e = new h3.a(0.0f);
            this.f10927f = new h3.a(0.0f);
            this.f10928g = new h3.a(0.0f);
            this.f10929h = new h3.a(0.0f);
            this.f10930i = h.c();
            this.f10931j = h.c();
            this.f10932k = h.c();
            this.f10933l = h.c();
            this.f10922a = kVar.f10910a;
            this.f10923b = kVar.f10911b;
            this.f10924c = kVar.f10912c;
            this.f10925d = kVar.f10913d;
            this.f10926e = kVar.f10914e;
            this.f10927f = kVar.f10915f;
            this.f10928g = kVar.f10916g;
            this.f10929h = kVar.f10917h;
            this.f10930i = kVar.f10918i;
            this.f10931j = kVar.f10919j;
            this.f10932k = kVar.f10920k;
            this.f10933l = kVar.f10921l;
        }
    }

    public interface c {
        h3.c a(h3.c cVar);
    }

    public k() {
        this.f10910a = h.b();
        this.f10911b = h.b();
        this.f10912c = h.b();
        this.f10913d = h.b();
        this.f10914e = new h3.a(0.0f);
        this.f10915f = new h3.a(0.0f);
        this.f10916g = new h3.a(0.0f);
        this.f10917h = new h3.a(0.0f);
        this.f10918i = h.c();
        this.f10919j = h.c();
        this.f10920k = h.c();
        this.f10921l = h.c();
    }

    public static b a() {
        return new b();
    }

    public static b b(Context context, int i6, int i7) {
        return c(context, i6, i7, 0);
    }

    private static b c(Context context, int i6, int i7, int i8) {
        return d(context, i6, i7, new h3.a(i8));
    }

    private static b d(Context context, int i6, int i7, h3.c cVar) {
        if (i7 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i6);
            i6 = i7;
            context = contextThemeWrapper;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i6, u2.j.H3);
        try {
            int i8 = typedArrayObtainStyledAttributes.getInt(u2.j.I3, 0);
            int i9 = typedArrayObtainStyledAttributes.getInt(u2.j.L3, i8);
            int i10 = typedArrayObtainStyledAttributes.getInt(u2.j.M3, i8);
            int i11 = typedArrayObtainStyledAttributes.getInt(u2.j.K3, i8);
            int i12 = typedArrayObtainStyledAttributes.getInt(u2.j.J3, i8);
            h3.c cVarM = m(typedArrayObtainStyledAttributes, u2.j.N3, cVar);
            h3.c cVarM2 = m(typedArrayObtainStyledAttributes, u2.j.Q3, cVarM);
            h3.c cVarM3 = m(typedArrayObtainStyledAttributes, u2.j.R3, cVarM);
            h3.c cVarM4 = m(typedArrayObtainStyledAttributes, u2.j.P3, cVarM);
            return new b().y(i9, cVarM2).C(i10, cVarM3).u(i11, cVarM4).q(i12, m(typedArrayObtainStyledAttributes, u2.j.O3, cVarM));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static b e(Context context, AttributeSet attributeSet, int i6, int i7) {
        return f(context, attributeSet, i6, i7, 0);
    }

    public static b f(Context context, AttributeSet attributeSet, int i6, int i7, int i8) {
        return g(context, attributeSet, i6, i7, new h3.a(i8));
    }

    public static b g(Context context, AttributeSet attributeSet, int i6, int i7, h3.c cVar) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u2.j.P2, i6, i7);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(u2.j.Q2, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(u2.j.R2, 0);
        typedArrayObtainStyledAttributes.recycle();
        return d(context, resourceId, resourceId2, cVar);
    }

    private static h3.c m(TypedArray typedArray, int i6, h3.c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i6);
        if (typedValuePeekValue == null) {
            return cVar;
        }
        int i7 = typedValuePeekValue.type;
        return i7 == 5 ? new h3.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics())) : i7 == 6 ? new i(typedValuePeekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    public f h() {
        return this.f10920k;
    }

    public d i() {
        return this.f10913d;
    }

    public h3.c j() {
        return this.f10917h;
    }

    public d k() {
        return this.f10912c;
    }

    public h3.c l() {
        return this.f10916g;
    }

    public f n() {
        return this.f10921l;
    }

    public f o() {
        return this.f10919j;
    }

    public f p() {
        return this.f10918i;
    }

    public d q() {
        return this.f10910a;
    }

    public h3.c r() {
        return this.f10914e;
    }

    public d s() {
        return this.f10911b;
    }

    public h3.c t() {
        return this.f10915f;
    }

    public boolean u(RectF rectF) {
        boolean z5 = this.f10921l.getClass().equals(f.class) && this.f10919j.getClass().equals(f.class) && this.f10918i.getClass().equals(f.class) && this.f10920k.getClass().equals(f.class);
        float fA = this.f10914e.a(rectF);
        return z5 && ((this.f10915f.a(rectF) > fA ? 1 : (this.f10915f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f10917h.a(rectF) > fA ? 1 : (this.f10917h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f10916g.a(rectF) > fA ? 1 : (this.f10916g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f10911b instanceof j) && (this.f10910a instanceof j) && (this.f10912c instanceof j) && (this.f10913d instanceof j));
    }

    public b v() {
        return new b(this);
    }

    public k w(float f6) {
        return v().o(f6).m();
    }

    public k x(h3.c cVar) {
        return v().p(cVar).m();
    }

    public k y(c cVar) {
        return v().B(cVar.a(r())).F(cVar.a(t())).t(cVar.a(j())).x(cVar.a(l())).m();
    }

    private k(b bVar) {
        this.f10910a = bVar.f10922a;
        this.f10911b = bVar.f10923b;
        this.f10912c = bVar.f10924c;
        this.f10913d = bVar.f10925d;
        this.f10914e = bVar.f10926e;
        this.f10915f = bVar.f10927f;
        this.f10916g = bVar.f10928g;
        this.f10917h = bVar.f10929h;
        this.f10918i = bVar.f10930i;
        this.f10919j = bVar.f10931j;
        this.f10920k = bVar.f10932k;
        this.f10921l = bVar.f10933l;
    }
}
