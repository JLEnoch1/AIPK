package com.netease.nimlib.net.b;

import android.util.SparseArray;
import com.netease.nimlib.net.b.a.c;
import com.netease.nimlib.net.b.a.e;
import com.netease.nimlib.net.b.a.k;
import com.netease.nimlib.net.b.c.f;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f15763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f15764c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray<Object> f15762a = new SparseArray<>();
    private f d = new f();

    private com.netease.nimlib.net.b.a.a b() {
        return new k(this.d);
    }

    public <T> a a(int i, T t) {
        if (t == null) {
            synchronized (this.f15762a) {
                this.f15762a.remove(i);
            }
        } else {
            synchronized (this.f15762a) {
                this.f15762a.put(i, t);
            }
        }
        return this;
    }

    public a a(e eVar) {
        this.f15764c = eVar;
        return this;
    }

    public a a(long j) {
        this.f15763b = j;
        return this;
    }

    public c a(String str, int i) {
        return b().a().a(str, i, this.f15762a, this.f15764c, this.f15763b);
    }

    public void a() {
        f fVar = this.d;
        if (fVar != null) {
            fVar.i();
        }
    }
}
