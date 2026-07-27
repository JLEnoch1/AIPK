package com.bumptech.glide.request;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.baidu.mapapi.map.WeightedLatLng;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.a;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import defpackage.b04;
import defpackage.ct1;
import defpackage.eo0;
import defpackage.ha1;
import defpackage.l73;
import defpackage.nl0;
import defpackage.o54;
import defpackage.po2;
import defpackage.pz2;
import defpackage.qi0;
import defpackage.qx0;
import defpackage.rn2;
import defpackage.sv;
import defpackage.uv;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a<T extends a<T>> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7923a;

    @Nullable
    private Drawable e;
    private int f;

    @Nullable
    private Drawable g;
    private int h;
    private boolean m;

    @Nullable
    private Drawable o;
    private int p;
    private boolean t;

    @Nullable
    private Resources.Theme u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f7924b = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private qi0 f7925c = qi0.e;

    @NonNull
    private Priority d = Priority.NORMAL;
    private boolean i = true;
    private int j = -1;
    private int k = -1;

    @NonNull
    private ct1 l = eo0.c();
    private boolean n = true;

    @NonNull
    private po2 q = new po2();

    @NonNull
    private Map<Class<?>, b04<?>> r = new CachedHashCodeArrayMap();

    @NonNull
    private Class<?> s = Object.class;
    private boolean y = true;

    private boolean I(int i) {
        return J(this.f7923a, i);
    }

    private static boolean J(int i, int i2) {
        return (i & i2) != 0;
    }

    @NonNull
    private T W(@NonNull DownsampleStrategy downsampleStrategy, @NonNull b04<Bitmap> b04Var) {
        return (T) d0(downsampleStrategy, b04Var, false);
    }

    @NonNull
    private T d0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull b04<Bitmap> b04Var, boolean z) {
        T t = z ? (T) n0(downsampleStrategy, b04Var) : (T) X(downsampleStrategy, b04Var);
        t.y = true;
        return t;
    }

    private T e0() {
        return this;
    }

    @Nullable
    public final Resources.Theme A() {
        return this.u;
    }

    @NonNull
    public final Map<Class<?>, b04<?>> B() {
        return this.r;
    }

    public final boolean C() {
        return this.z;
    }

    public final boolean D() {
        return this.w;
    }

    protected final boolean E() {
        return this.v;
    }

    public final boolean F() {
        return this.i;
    }

    public final boolean G() {
        return I(8);
    }

    boolean H() {
        return this.y;
    }

    public final boolean K() {
        return this.n;
    }

    public final boolean L() {
        return this.m;
    }

    public final boolean M() {
        return I(2048);
    }

    public final boolean N() {
        return o54.t(this.k, this.j);
    }

    @NonNull
    public T O() {
        this.t = true;
        return (T) e0();
    }

    @NonNull
    @CheckResult
    public T P() {
        return (T) X(DownsampleStrategy.e, new sv());
    }

    @NonNull
    @CheckResult
    public T Q() {
        return (T) W(DownsampleStrategy.d, new uv());
    }

    @NonNull
    @CheckResult
    public T R() {
        return (T) W(DownsampleStrategy.f7863c, new qx0());
    }

    @NonNull
    final T X(@NonNull DownsampleStrategy downsampleStrategy, @NonNull b04<Bitmap> b04Var) {
        if (this.v) {
            return (T) d().X(downsampleStrategy, b04Var);
        }
        g(downsampleStrategy);
        return (T) m0(b04Var, false);
    }

    @NonNull
    @CheckResult
    public T Y(int i, int i2) {
        if (this.v) {
            return (T) d().Y(i, i2);
        }
        this.k = i;
        this.j = i2;
        this.f7923a |= 512;
        return (T) f0();
    }

    @NonNull
    @CheckResult
    public T Z(@DrawableRes int i) {
        if (this.v) {
            return (T) d().Z(i);
        }
        this.h = i;
        int i2 = this.f7923a | 128;
        this.g = null;
        this.f7923a = i2 & (-65);
        return (T) f0();
    }

    @NonNull
    @CheckResult
    public T a(@NonNull a<?> aVar) {
        if (this.v) {
            return (T) d().a(aVar);
        }
        if (J(aVar.f7923a, 2)) {
            this.f7924b = aVar.f7924b;
        }
        if (J(aVar.f7923a, 262144)) {
            this.w = aVar.w;
        }
        if (J(aVar.f7923a, 1048576)) {
            this.z = aVar.z;
        }
        if (J(aVar.f7923a, 4)) {
            this.f7925c = aVar.f7925c;
        }
        if (J(aVar.f7923a, 8)) {
            this.d = aVar.d;
        }
        if (J(aVar.f7923a, 16)) {
            this.e = aVar.e;
            this.f = 0;
            this.f7923a &= -33;
        }
        if (J(aVar.f7923a, 32)) {
            this.f = aVar.f;
            this.e = null;
            this.f7923a &= -17;
        }
        if (J(aVar.f7923a, 64)) {
            this.g = aVar.g;
            this.h = 0;
            this.f7923a &= -129;
        }
        if (J(aVar.f7923a, 128)) {
            this.h = aVar.h;
            this.g = null;
            this.f7923a &= -65;
        }
        if (J(aVar.f7923a, 256)) {
            this.i = aVar.i;
        }
        if (J(aVar.f7923a, 512)) {
            this.k = aVar.k;
            this.j = aVar.j;
        }
        if (J(aVar.f7923a, 1024)) {
            this.l = aVar.l;
        }
        if (J(aVar.f7923a, 4096)) {
            this.s = aVar.s;
        }
        if (J(aVar.f7923a, 8192)) {
            this.o = aVar.o;
            this.p = 0;
            this.f7923a &= -16385;
        }
        if (J(aVar.f7923a, 16384)) {
            this.p = aVar.p;
            this.o = null;
            this.f7923a &= -8193;
        }
        if (J(aVar.f7923a, 32768)) {
            this.u = aVar.u;
        }
        if (J(aVar.f7923a, 65536)) {
            this.n = aVar.n;
        }
        if (J(aVar.f7923a, 131072)) {
            this.m = aVar.m;
        }
        if (J(aVar.f7923a, 2048)) {
            this.r.putAll(aVar.r);
            this.y = aVar.y;
        }
        if (J(aVar.f7923a, 524288)) {
            this.x = aVar.x;
        }
        if (!this.n) {
            this.r.clear();
            int i = this.f7923a & (-2049);
            this.m = false;
            this.f7923a = i & (-131073);
            this.y = true;
        }
        this.f7923a |= aVar.f7923a;
        this.q.d(aVar.q);
        return (T) f0();
    }

    @NonNull
    @CheckResult
    public T a0(@NonNull Priority priority) {
        if (this.v) {
            return (T) d().a0(priority);
        }
        this.d = (Priority) pz2.d(priority);
        this.f7923a |= 8;
        return (T) f0();
    }

    @NonNull
    public T b() {
        if (this.t && !this.v) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.v = true;
        return (T) O();
    }

    @NonNull
    @CheckResult
    public T c() {
        return (T) n0(DownsampleStrategy.e, new sv());
    }

    T c0(@NonNull rn2<?> rn2Var) {
        if (this.v) {
            return (T) d().c0(rn2Var);
        }
        this.q.e(rn2Var);
        return (T) f0();
    }

    @Override // 
    @CheckResult
    public T d() {
        try {
            T t = (T) super.clone();
            po2 po2Var = new po2();
            t.q = po2Var;
            po2Var.d(this.q);
            CachedHashCodeArrayMap cachedHashCodeArrayMap = new CachedHashCodeArrayMap();
            t.r = cachedHashCodeArrayMap;
            cachedHashCodeArrayMap.putAll(this.r);
            t.t = false;
            t.v = false;
            return t;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    @NonNull
    @CheckResult
    public T e(@NonNull Class<?> cls) {
        if (this.v) {
            return (T) d().e(cls);
        }
        this.s = (Class) pz2.d(cls);
        this.f7923a |= 4096;
        return (T) f0();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(aVar.f7924b, this.f7924b) == 0 && this.f == aVar.f && o54.d(this.e, aVar.e) && this.h == aVar.h && o54.d(this.g, aVar.g) && this.p == aVar.p && o54.d(this.o, aVar.o) && this.i == aVar.i && this.j == aVar.j && this.k == aVar.k && this.m == aVar.m && this.n == aVar.n && this.w == aVar.w && this.x == aVar.x && this.f7925c.equals(aVar.f7925c) && this.d == aVar.d && this.q.equals(aVar.q) && this.r.equals(aVar.r) && this.s.equals(aVar.s) && o54.d(this.l, aVar.l) && o54.d(this.u, aVar.u);
    }

    @NonNull
    @CheckResult
    public T f(@NonNull qi0 qi0Var) {
        if (this.v) {
            return (T) d().f(qi0Var);
        }
        this.f7925c = (qi0) pz2.d(qi0Var);
        this.f7923a |= 4;
        return (T) f0();
    }

    @NonNull
    protected final T f0() {
        if (this.t) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return (T) e0();
    }

    @NonNull
    @CheckResult
    public T g(@NonNull DownsampleStrategy downsampleStrategy) {
        return (T) g0(DownsampleStrategy.h, pz2.d(downsampleStrategy));
    }

    @NonNull
    @CheckResult
    public <Y> T g0(@NonNull rn2<Y> rn2Var, @NonNull Y y) {
        if (this.v) {
            return (T) d().g0(rn2Var, y);
        }
        pz2.d(rn2Var);
        pz2.d(y);
        this.q.f(rn2Var, y);
        return (T) f0();
    }

    @NonNull
    @CheckResult
    public T h(@IntRange(from = 0) long j) {
        return (T) g0(VideoDecoder.d, Long.valueOf(j));
    }

    @NonNull
    @CheckResult
    public T h0(@NonNull ct1 ct1Var) {
        if (this.v) {
            return (T) d().h0(ct1Var);
        }
        this.l = (ct1) pz2.d(ct1Var);
        this.f7923a |= 1024;
        return (T) f0();
    }

    public int hashCode() {
        return o54.o(this.u, o54.o(this.l, o54.o(this.s, o54.o(this.r, o54.o(this.q, o54.o(this.d, o54.o(this.f7925c, o54.p(this.x, o54.p(this.w, o54.p(this.n, o54.p(this.m, o54.n(this.k, o54.n(this.j, o54.p(this.i, o54.o(this.o, o54.n(this.p, o54.o(this.g, o54.n(this.h, o54.o(this.e, o54.n(this.f, o54.l(this.f7924b)))))))))))))))))))));
    }

    @NonNull
    public final qi0 i() {
        return this.f7925c;
    }

    @NonNull
    @CheckResult
    public T i0(@FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY) float f) {
        if (this.v) {
            return (T) d().i0(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f7924b = f;
        this.f7923a |= 2;
        return (T) f0();
    }

    @NonNull
    @CheckResult
    public T j0(boolean z) {
        if (this.v) {
            return (T) d().j0(true);
        }
        this.i = !z;
        this.f7923a |= 256;
        return (T) f0();
    }

    public final int k() {
        return this.f;
    }

    @NonNull
    @CheckResult
    public T k0(@Nullable Resources.Theme theme) {
        if (this.v) {
            return (T) d().k0(theme);
        }
        this.u = theme;
        if (theme != null) {
            this.f7923a |= 32768;
            return (T) g0(l73.f23837b, theme);
        }
        this.f7923a &= -32769;
        return (T) c0(l73.f23837b);
    }

    @Nullable
    public final Drawable l() {
        return this.e;
    }

    @NonNull
    @CheckResult
    public T l0(@NonNull b04<Bitmap> b04Var) {
        return (T) m0(b04Var, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    T m0(@NonNull b04<Bitmap> b04Var, boolean z) {
        if (this.v) {
            return (T) d().m0(b04Var, z);
        }
        nl0 nl0Var = new nl0(b04Var, z);
        o0(Bitmap.class, b04Var, z);
        o0(Drawable.class, nl0Var, z);
        o0(BitmapDrawable.class, nl0Var.c(), z);
        o0(GifDrawable.class, new ha1(b04Var), z);
        return (T) f0();
    }

    @Nullable
    public final Drawable n() {
        return this.o;
    }

    @NonNull
    @CheckResult
    final T n0(@NonNull DownsampleStrategy downsampleStrategy, @NonNull b04<Bitmap> b04Var) {
        if (this.v) {
            return (T) d().n0(downsampleStrategy, b04Var);
        }
        g(downsampleStrategy);
        return (T) l0(b04Var);
    }

    public final int o() {
        return this.p;
    }

    @NonNull
    <Y> T o0(@NonNull Class<Y> cls, @NonNull b04<Y> b04Var, boolean z) {
        if (this.v) {
            return (T) d().o0(cls, b04Var, z);
        }
        pz2.d(cls);
        pz2.d(b04Var);
        this.r.put(cls, b04Var);
        int i = this.f7923a | 2048;
        this.n = true;
        int i2 = i | 65536;
        this.f7923a = i2;
        this.y = false;
        if (z) {
            this.f7923a = i2 | 131072;
            this.m = true;
        }
        return (T) f0();
    }

    public final boolean p() {
        return this.x;
    }

    @NonNull
    @CheckResult
    public T p0(boolean z) {
        if (this.v) {
            return (T) d().p0(z);
        }
        this.z = z;
        this.f7923a |= 1048576;
        return (T) f0();
    }

    @NonNull
    public final po2 q() {
        return this.q;
    }

    public final int s() {
        return this.j;
    }

    public final int t() {
        return this.k;
    }

    @Nullable
    public final Drawable u() {
        return this.g;
    }

    public final int v() {
        return this.h;
    }

    @NonNull
    public final Priority w() {
        return this.d;
    }

    @NonNull
    public final Class<?> x() {
        return this.s;
    }

    @NonNull
    public final ct1 y() {
        return this.l;
    }

    public final float z() {
        return this.f7924b;
    }
}
