package com.facebook.drawee.controller;

import android.content.Context;
import android.graphics.drawable.Animatable;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.infer.annotation.ReturnsOwnership;
import defpackage.b80;
import defpackage.er3;
import defpackage.kz2;
import defpackage.qk;
import defpackage.ql2;
import defpackage.s40;
import defpackage.t40;
import defpackage.tl3;
import defpackage.w91;
import defpackage.wl0;
import defpackage.y70;
import defpackage.z21;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import javax.annotation.Nullable;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDraweeControllerBuilder<BUILDER extends AbstractDraweeControllerBuilder<BUILDER, REQUEST, IMAGE, INFO>, REQUEST, IMAGE, INFO> implements tl3 {
    private static final s40<Object> o = new a();
    private static final NullPointerException p = new NullPointerException("No image request was specified!");
    private static final AtomicLong q = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f9043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<s40> f9044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private Object f9045c;

    @Nullable
    private REQUEST d;

    @Nullable
    private REQUEST e;

    @Nullable
    private REQUEST[] f;
    private boolean g;

    @Nullable
    private er3<y70<IMAGE>> h;

    @Nullable
    private s40<? super INFO> i;
    private boolean j;
    private boolean k;
    private boolean l;
    private String m;

    @Nullable
    private wl0 n;

    public enum CacheLevel {
        FULL_FETCH,
        DISK_CACHE,
        BITMAP_MEMORY_CACHE
    }

    static class a extends qk<Object> {
        a() {
        }

        @Override // defpackage.qk, defpackage.s40
        public void d(String str, @Nullable Object obj, @Nullable Animatable animatable) {
            if (animatable != null) {
                animatable.start();
            }
        }
    }

    class b implements er3<y70<IMAGE>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ wl0 f9046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f9047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f9048c;
        final /* synthetic */ Object d;
        final /* synthetic */ CacheLevel e;

        b(wl0 wl0Var, String str, Object obj, Object obj2, CacheLevel cacheLevel) {
            this.f9046a = wl0Var;
            this.f9047b = str;
            this.f9048c = obj;
            this.d = obj2;
            this.e = cacheLevel;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.er3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public y70<IMAGE> get() {
            return AbstractDraweeControllerBuilder.this.i(this.f9046a, this.f9047b, this.f9048c, this.d, this.e);
        }

        public String toString() {
            return ql2.d(this).b(AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_REQUEST, this.f9048c.toString()).toString();
        }
    }

    protected AbstractDraweeControllerBuilder(Context context, Set<s40> set) {
        this.f9043a = context;
        this.f9044b = set;
        q();
    }

    protected static String e() {
        return String.valueOf(q.getAndIncrement());
    }

    private void q() {
        this.f9045c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = true;
        this.i = null;
        this.j = false;
        this.k = false;
        this.n = null;
        this.m = null;
    }

    protected void A() {
        boolean z = false;
        kz2.j(this.f == null || this.d == null, "Cannot specify both ImageRequest and FirstAvailableImageRequests!");
        if (this.h == null || (this.f == null && this.d == null && this.e == null)) {
            z = true;
        }
        kz2.j(z, "Cannot specify DataSourceSupplier with other ImageRequests! Use one or the other.");
    }

    @Override // defpackage.tl3
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.facebook.drawee.controller.a build() {
        REQUEST request;
        A();
        if (this.d == null && this.f == null && (request = this.e) != null) {
            this.d = request;
            this.e = null;
        }
        return d();
    }

    protected com.facebook.drawee.controller.a d() {
        if (z21.d()) {
            z21.a("AbstractDraweeControllerBuilder#buildController");
        }
        com.facebook.drawee.controller.a aVarU = u();
        aVarU.K(o());
        aVarU.G(g());
        h();
        aVarU.I(null);
        t(aVarU);
        r(aVarU);
        if (z21.d()) {
            z21.b();
        }
        return aVarU;
    }

    @Nullable
    public Object f() {
        return this.f9045c;
    }

    @Nullable
    public String g() {
        return this.m;
    }

    protected Context getContext() {
        return this.f9043a;
    }

    @Nullable
    public t40 h() {
        return null;
    }

    protected abstract y70<IMAGE> i(wl0 wl0Var, String str, REQUEST request, Object obj, CacheLevel cacheLevel);

    protected er3<y70<IMAGE>> j(wl0 wl0Var, String str, REQUEST request) {
        return k(wl0Var, str, request, CacheLevel.FULL_FETCH);
    }

    protected er3<y70<IMAGE>> k(wl0 wl0Var, String str, REQUEST request, CacheLevel cacheLevel) {
        return new b(wl0Var, str, request, f(), cacheLevel);
    }

    protected er3<y70<IMAGE>> l(wl0 wl0Var, String str, REQUEST[] requestArr, boolean z) {
        ArrayList arrayList = new ArrayList(requestArr.length * 2);
        if (z) {
            for (REQUEST request : requestArr) {
                arrayList.add(k(wl0Var, str, request, CacheLevel.BITMAP_MEMORY_CACHE));
            }
        }
        for (REQUEST request2 : requestArr) {
            arrayList.add(j(wl0Var, str, request2));
        }
        return com.facebook.datasource.a.b(arrayList);
    }

    @Nullable
    public REQUEST m() {
        return this.d;
    }

    @Nullable
    public wl0 n() {
        return this.n;
    }

    public boolean o() {
        return this.l;
    }

    protected final BUILDER p() {
        return this;
    }

    protected void r(com.facebook.drawee.controller.a aVar) {
        Set<s40> set = this.f9044b;
        if (set != null) {
            Iterator<s40> it = set.iterator();
            while (it.hasNext()) {
                aVar.g(it.next());
            }
        }
        s40<? super INFO> s40Var = this.i;
        if (s40Var != null) {
            aVar.g(s40Var);
        }
        if (this.k) {
            aVar.g(o);
        }
    }

    protected void s(com.facebook.drawee.controller.a aVar) {
        if (aVar.n() == null) {
            aVar.J(w91.c(this.f9043a));
        }
    }

    protected void t(com.facebook.drawee.controller.a aVar) {
        if (this.j) {
            aVar.s().d(this.j);
            s(aVar);
        }
    }

    @ReturnsOwnership
    protected abstract com.facebook.drawee.controller.a u();

    protected er3<y70<IMAGE>> v(wl0 wl0Var, String str) {
        er3<y70<IMAGE>> er3VarL;
        er3<y70<IMAGE>> er3Var = this.h;
        if (er3Var != null) {
            return er3Var;
        }
        REQUEST request = this.d;
        if (request != null) {
            er3VarL = j(wl0Var, str, request);
        } else {
            REQUEST[] requestArr = this.f;
            er3VarL = requestArr != null ? l(wl0Var, str, requestArr, this.g) : null;
        }
        if (er3VarL != null && this.e != null) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(er3VarL);
            arrayList.add(j(wl0Var, str, this.e));
            er3VarL = com.facebook.datasource.b.c(arrayList, false);
        }
        return er3VarL == null ? b80.a(p) : er3VarL;
    }

    public BUILDER w(Object obj) {
        this.f9045c = obj;
        return (BUILDER) p();
    }

    public BUILDER x(s40<? super INFO> s40Var) {
        this.i = s40Var;
        return (BUILDER) p();
    }

    public BUILDER y(REQUEST request) {
        this.d = request;
        return (BUILDER) p();
    }

    @Override // defpackage.tl3
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public BUILDER b(@Nullable wl0 wl0Var) {
        this.n = wl0Var;
        return (BUILDER) p();
    }
}
