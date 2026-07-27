package com.facebook.imagepipeline.memory;

import defpackage.kz2;
import defpackage.su0;
import java.util.LinkedList;
import java.util.Queue;
import javax.annotation.Nullable;
import javax.annotation.concurrent.NotThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@NotThreadSafe
class a<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Queue f9084c;
    private final boolean d;
    private int e;

    public a(int i, int i2, int i3, boolean z) {
        kz2.i(i > 0);
        kz2.i(i2 >= 0);
        kz2.i(i3 >= 0);
        this.f9082a = i;
        this.f9083b = i2;
        this.f9084c = new LinkedList();
        this.e = i3;
        this.d = z;
    }

    void a(V v) {
        this.f9084c.add(v);
    }

    public void b() {
        kz2.i(this.e > 0);
        this.e--;
    }

    @Nullable
    @Deprecated
    public V c() {
        V vG = g();
        if (vG != null) {
            this.e++;
        }
        return vG;
    }

    int d() {
        return this.f9084c.size();
    }

    public void e() {
        this.e++;
    }

    public boolean f() {
        return this.e + d() > this.f9083b;
    }

    @Nullable
    public V g() {
        return (V) this.f9084c.poll();
    }

    public void h(V v) {
        kz2.g(v);
        if (this.d) {
            kz2.i(this.e > 0);
            this.e--;
            a(v);
        } else {
            int i = this.e;
            if (i <= 0) {
                su0.i("BUCKET", "Tried to release value %s from an empty bucket!", v);
            } else {
                this.e = i - 1;
                a(v);
            }
        }
    }
}
