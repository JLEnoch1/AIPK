package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.SingleRequest;
import defpackage.ar0;
import defpackage.ha4;
import defpackage.is3;
import defpackage.m41;
import defpackage.m8;
import defpackage.n63;
import defpackage.o54;
import defpackage.pz2;
import defpackage.q63;
import defpackage.qi0;
import defpackage.t63;
import defpackage.v63;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class f<TranscodeType> extends com.bumptech.glide.request.a<f<TranscodeType>> {
    protected static final v63 O = new v63().f(qi0.f25581c).a0(Priority.LOW).j0(true);
    private final Context A;
    private final g B;
    private final Class<TranscodeType> C;
    private final com.bumptech.glide.a D;
    private final c E;

    @NonNull
    private h<?, ? super TranscodeType> F;

    @Nullable
    private Object G;

    @Nullable
    private List<t63<TranscodeType>> H;

    @Nullable
    private f<TranscodeType> I;

    @Nullable
    private f<TranscodeType> J;

    @Nullable
    private Float K;
    private boolean L = true;
    private boolean M;
    private boolean N;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f7739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f7740b;

        static {
            int[] iArr = new int[Priority.values().length];
            f7740b = iArr;
            try {
                iArr[Priority.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7740b[Priority.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7740b[Priority.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7740b[Priority.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f7739a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7739a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7739a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7739a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7739a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7739a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f7739a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f7739a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @SuppressLint({"CheckResult"})
    protected f(@NonNull com.bumptech.glide.a aVar, g gVar, Class<TranscodeType> cls, Context context) {
        this.D = aVar;
        this.B = gVar;
        this.C = cls;
        this.A = context;
        this.F = gVar.p(cls);
        this.E = aVar.i();
        y0(gVar.f());
        a(gVar.o());
    }

    private <Y extends is3<TranscodeType>> Y A0(@NonNull Y y, @Nullable t63<TranscodeType> t63Var, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        pz2.d(y);
        if (!this.M) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        n63 n63VarT0 = t0(y, t63Var, aVar, executor);
        n63 n63VarG = y.g();
        if (n63VarT0.h(n63VarG) && !D0(aVar, n63VarG)) {
            if (!((n63) pz2.d(n63VarG)).isRunning()) {
                n63VarG.j();
            }
            return y;
        }
        this.B.e(y);
        y.l(n63VarT0);
        this.B.w(y, n63VarT0);
        return y;
    }

    private boolean D0(com.bumptech.glide.request.a<?> aVar, n63 n63Var) {
        return !aVar.F() && n63Var.g();
    }

    @NonNull
    private f<TranscodeType> H0(@Nullable Object obj) {
        if (E()) {
            return clone().H0(obj);
        }
        this.G = obj;
        this.M = true;
        return f0();
    }

    private f<TranscodeType> I0(@Nullable Uri uri, f<TranscodeType> fVar) {
        return (uri == null || !"android.resource".equals(uri.getScheme())) ? fVar : s0(fVar);
    }

    private n63 J0(Object obj, is3<TranscodeType> is3Var, t63<TranscodeType> t63Var, com.bumptech.glide.request.a<?> aVar, RequestCoordinator requestCoordinator, h<?, ? super TranscodeType> hVar, Priority priority, int i, int i2, Executor executor) {
        Context context = this.A;
        c cVar = this.E;
        return SingleRequest.y(context, cVar, obj, this.G, this.C, aVar, i, i2, priority, is3Var, t63Var, this.H, requestCoordinator, cVar.f(), hVar.b(), executor);
    }

    private f<TranscodeType> s0(f<TranscodeType> fVar) {
        return fVar.k0(this.A.getTheme()).h0(m8.c(this.A));
    }

    private n63 t0(is3<TranscodeType> is3Var, @Nullable t63<TranscodeType> t63Var, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        return u0(new Object(), is3Var, t63Var, null, this.F, aVar.w(), aVar.t(), aVar.s(), aVar, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private n63 u0(Object obj, is3<TranscodeType> is3Var, @Nullable t63<TranscodeType> t63Var, @Nullable RequestCoordinator requestCoordinator, h<?, ? super TranscodeType> hVar, Priority priority, int i, int i2, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        RequestCoordinator requestCoordinator2;
        RequestCoordinator bVar;
        if (this.J != null) {
            bVar = new com.bumptech.glide.request.b(obj, requestCoordinator);
            requestCoordinator2 = bVar;
        } else {
            requestCoordinator2 = null;
            bVar = requestCoordinator;
        }
        n63 n63VarV0 = v0(obj, is3Var, t63Var, bVar, hVar, priority, i, i2, aVar, executor);
        if (requestCoordinator2 == null) {
            return n63VarV0;
        }
        int iT = this.J.t();
        int iS = this.J.s();
        if (o54.t(i, i2) && !this.J.N()) {
            iT = aVar.t();
            iS = aVar.s();
        }
        f<TranscodeType> fVar = this.J;
        com.bumptech.glide.request.b bVar2 = requestCoordinator2;
        bVar2.o(n63VarV0, fVar.u0(obj, is3Var, t63Var, bVar2, fVar.F, fVar.w(), iT, iS, this.J, executor));
        return bVar2;
    }

    private n63 v0(Object obj, is3<TranscodeType> is3Var, t63<TranscodeType> t63Var, @Nullable RequestCoordinator requestCoordinator, h<?, ? super TranscodeType> hVar, Priority priority, int i, int i2, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        f<TranscodeType> fVar = this.I;
        if (fVar == null) {
            if (this.K == null) {
                return J0(obj, is3Var, t63Var, aVar, requestCoordinator, hVar, priority, i, i2, executor);
            }
            com.bumptech.glide.request.c cVar = new com.bumptech.glide.request.c(obj, requestCoordinator);
            cVar.n(J0(obj, is3Var, t63Var, aVar, cVar, hVar, priority, i, i2, executor), J0(obj, is3Var, t63Var, aVar.d().i0(this.K.floatValue()), cVar, hVar, x0(priority), i, i2, executor));
            return cVar;
        }
        if (this.N) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        h<?, ? super TranscodeType> hVar2 = fVar.L ? hVar : fVar.F;
        Priority priorityW = fVar.G() ? this.I.w() : x0(priority);
        int iT = this.I.t();
        int iS = this.I.s();
        if (o54.t(i, i2) && !this.I.N()) {
            iT = aVar.t();
            iS = aVar.s();
        }
        com.bumptech.glide.request.c cVar2 = new com.bumptech.glide.request.c(obj, requestCoordinator);
        n63 n63VarJ0 = J0(obj, is3Var, t63Var, aVar, cVar2, hVar, priority, i, i2, executor);
        this.N = true;
        f<TranscodeType> fVar2 = this.I;
        n63 n63VarU0 = fVar2.u0(obj, is3Var, t63Var, cVar2, hVar2, priorityW, iT, iS, fVar2, executor);
        this.N = false;
        cVar2.n(n63VarJ0, n63VarU0);
        return cVar2;
    }

    @NonNull
    private Priority x0(@NonNull Priority priority) {
        int i = a.f7740b[priority.ordinal()];
        if (i == 1) {
            return Priority.NORMAL;
        }
        if (i == 2) {
            return Priority.HIGH;
        }
        if (i == 3 || i == 4) {
            return Priority.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + w());
    }

    @SuppressLint({"CheckResult"})
    private void y0(List<t63<Object>> list) {
        Iterator<t63<Object>> it = list.iterator();
        while (it.hasNext()) {
            q0((t63) it.next());
        }
    }

    @NonNull
    <Y extends is3<TranscodeType>> Y B0(@NonNull Y y, @Nullable t63<TranscodeType> t63Var, Executor executor) {
        return (Y) A0(y, t63Var, this, executor);
    }

    @NonNull
    public ha4<ImageView, TranscodeType> C0(@NonNull ImageView imageView) {
        com.bumptech.glide.request.a aVarP;
        o54.b();
        pz2.d(imageView);
        if (!M() && K() && imageView.getScaleType() != null) {
            switch (a.f7739a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVarP = d().P();
                    break;
                case 2:
                    aVarP = d().Q();
                    break;
                case 3:
                case 4:
                case 5:
                    aVarP = d().R();
                    break;
                case 6:
                    aVarP = d().Q();
                    break;
                default:
                    aVarP = this;
                    break;
            }
        } else {
            aVarP = this;
        }
        return (ha4) A0(this.E.a(imageView, this.C), null, aVarP, ar0.b());
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> E0(@Nullable Uri uri) {
        return I0(uri, H0(uri));
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> F0(@Nullable Object obj) {
        return H0(obj);
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> G0(@Nullable String str) {
        return H0(str);
    }

    @NonNull
    public m41<TranscodeType> K0(int i, int i2) {
        q63 q63Var = new q63(i, i2);
        return (m41) B0(q63Var, q63Var, ar0.a());
    }

    @Override // com.bumptech.glide.request.a
    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return super.equals(fVar) && Objects.equals(this.C, fVar.C) && this.F.equals(fVar.F) && Objects.equals(this.G, fVar.G) && Objects.equals(this.H, fVar.H) && Objects.equals(this.I, fVar.I) && Objects.equals(this.J, fVar.J) && Objects.equals(this.K, fVar.K) && this.L == fVar.L && this.M == fVar.M;
    }

    @Override // com.bumptech.glide.request.a
    public int hashCode() {
        return o54.p(this.M, o54.p(this.L, o54.o(this.K, o54.o(this.J, o54.o(this.I, o54.o(this.H, o54.o(this.G, o54.o(this.F, o54.o(this.C, super.hashCode())))))))));
    }

    @NonNull
    @CheckResult
    public f<TranscodeType> q0(@Nullable t63<TranscodeType> t63Var) {
        if (E()) {
            return clone().q0(t63Var);
        }
        if (t63Var != null) {
            if (this.H == null) {
                this.H = new ArrayList();
            }
            this.H.add(t63Var);
        }
        return f0();
    }

    @Override // com.bumptech.glide.request.a
    @NonNull
    @CheckResult
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public f<TranscodeType> a(@NonNull com.bumptech.glide.request.a<?> aVar) {
        pz2.d(aVar);
        return (f) super.a(aVar);
    }

    @Override // com.bumptech.glide.request.a
    @CheckResult
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public f<TranscodeType> d() {
        f<TranscodeType> fVar = (f) super.d();
        fVar.F = fVar.F.clone();
        if (fVar.H != null) {
            fVar.H = new ArrayList(fVar.H);
        }
        f<TranscodeType> fVar2 = fVar.I;
        if (fVar2 != null) {
            fVar.I = fVar2.clone();
        }
        f<TranscodeType> fVar3 = fVar.J;
        if (fVar3 != null) {
            fVar.J = fVar3.clone();
        }
        return fVar;
    }

    @NonNull
    public <Y extends is3<TranscodeType>> Y z0(@NonNull Y y) {
        return (Y) B0(y, null, ar0.b());
    }
}
