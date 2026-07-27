package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.a;
import defpackage.ef;
import defpackage.ha4;
import defpackage.ik1;
import defpackage.o91;
import defpackage.ra1;
import defpackage.t63;
import defpackage.v63;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class c extends ContextWrapper {

    @VisibleForTesting
    static final h<?, ?> k = new o91();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ef f7731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ra1.b<Registry> f7732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ik1 f7733c;
    private final a.InterfaceC0166a d;
    private final List<t63<Object>> e;
    private final Map<Class<?>, h<?, ?>> f;
    private final com.bumptech.glide.load.engine.h g;
    private final d h;
    private final int i;

    @Nullable
    @GuardedBy("this")
    private v63 j;

    public c(@NonNull Context context, @NonNull ef efVar, @NonNull ra1.b<Registry> bVar, @NonNull ik1 ik1Var, @NonNull a.InterfaceC0166a interfaceC0166a, @NonNull Map<Class<?>, h<?, ?>> map, @NonNull List<t63<Object>> list, @NonNull com.bumptech.glide.load.engine.h hVar, @NonNull d dVar, int i) {
        super(context.getApplicationContext());
        this.f7731a = efVar;
        this.f7733c = ik1Var;
        this.d = interfaceC0166a;
        this.e = list;
        this.f = map;
        this.g = hVar;
        this.h = dVar;
        this.i = i;
        this.f7732b = ra1.a(bVar);
    }

    @NonNull
    public <X> ha4<ImageView, X> a(@NonNull ImageView imageView, @NonNull Class<X> cls) {
        return this.f7733c.a(imageView, cls);
    }

    @NonNull
    public ef b() {
        return this.f7731a;
    }

    public List<t63<Object>> c() {
        return this.e;
    }

    public synchronized v63 d() {
        if (this.j == null) {
            this.j = this.d.build().O();
        }
        return this.j;
    }

    @NonNull
    public <T> h<?, T> e(@NonNull Class<T> cls) {
        h<?, T> hVar = (h) this.f.get(cls);
        if (hVar == null) {
            for (Map.Entry<Class<?>, h<?, ?>> entry : this.f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    hVar = (h) entry.getValue();
                }
            }
        }
        return hVar == null ? (h<?, T>) k : hVar;
    }

    @NonNull
    public com.bumptech.glide.load.engine.h f() {
        return this.g;
    }

    public d g() {
        return this.h;
    }

    public int h() {
        return this.i;
    }

    @NonNull
    public Registry i() {
        return this.f7732b.get();
    }
}
