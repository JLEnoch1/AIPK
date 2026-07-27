package com.bumptech.glide;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.bumptech.glide.a;
import com.bumptech.glide.d;
import com.bumptech.glide.manager.i;
import defpackage.a72;
import defpackage.ao;
import defpackage.be0;
import defpackage.e02;
import defpackage.ef;
import defpackage.f02;
import defpackage.hn1;
import defpackage.k02;
import defpackage.mi0;
import defpackage.p20;
import defpackage.pa1;
import defpackage.qa1;
import defpackage.s62;
import defpackage.t63;
import defpackage.v63;
import defpackage.yd;
import defpackage.zn;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.load.engine.h f7729c;
    private zn d;
    private ef e;
    private s62 f;
    private pa1 g;
    private pa1 h;
    private mi0.a i;
    private a72 j;
    private p20 k;

    @Nullable
    private i.b n;
    private pa1 o;
    private boolean p;

    @Nullable
    private List<t63<Object>> q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, h<?, ?>> f7727a = new ArrayMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d.a f7728b = new d.a();
    private int l = 4;
    private a.InterfaceC0166a m = new a();

    class a implements a.InterfaceC0166a {
        a() {
        }

        @Override // com.bumptech.glide.a.InterfaceC0166a
        @NonNull
        public v63 build() {
            return new v63();
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.b$b, reason: collision with other inner class name */
    static final class C0167b implements d.b {
        C0167b() {
        }
    }

    public static final class c implements d.b {
    }

    public static final class d implements d.b {
        private d() {
        }
    }

    @NonNull
    com.bumptech.glide.a a(@NonNull Context context, List<qa1> list, yd ydVar) {
        if (this.g == null) {
            this.g = pa1.h();
        }
        if (this.h == null) {
            this.h = pa1.f();
        }
        if (this.o == null) {
            this.o = pa1.d();
        }
        if (this.j == null) {
            this.j = new a72.a(context).a();
        }
        if (this.k == null) {
            this.k = new be0();
        }
        if (this.d == null) {
            int iB = this.j.b();
            if (iB > 0) {
                this.d = new f02(iB);
            } else {
                this.d = new ao();
            }
        }
        if (this.e == null) {
            this.e = new e02(this.j.a());
        }
        if (this.f == null) {
            this.f = new k02(this.j.d());
        }
        if (this.i == null) {
            this.i = new hn1(context);
        }
        if (this.f7729c == null) {
            this.f7729c = new com.bumptech.glide.load.engine.h(this.f, this.i, this.h, this.g, pa1.i(), this.o, this.p);
        }
        List<t63<Object>> list2 = this.q;
        if (list2 == null) {
            this.q = Collections.emptyList();
        } else {
            this.q = Collections.unmodifiableList(list2);
        }
        com.bumptech.glide.d dVarC = this.f7728b.c();
        return new com.bumptech.glide.a(context, this.f7729c, this.f, this.d, this.e, new i(this.n, dVarC), this.k, this.l, this.m, this.f7727a, this.q, list, ydVar, dVarC);
    }

    void b(@Nullable i.b bVar) {
        this.n = bVar;
    }
}
