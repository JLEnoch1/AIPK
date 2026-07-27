package com.netease.nimlib.biz.g;

import com.netease.nimlib.biz.e.a;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.v2.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f14843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f14844b = false;

    public d(a aVar) {
        this.f14843a = aVar == null ? null : new a(aVar);
    }

    public abstract void a(com.netease.nimlib.biz.e.a aVar);

    protected boolean a() {
        a(b());
        return true;
    }

    public abstract com.netease.nimlib.biz.d.a b();

    public boolean c() {
        a aVar = this.f14843a;
        return aVar != null && aVar.a() > 0;
    }

    public boolean d() {
        return b() != null;
    }

    public int e() {
        a aVar = this.f14843a;
        if (aVar != null) {
            return aVar.b();
        }
        return 0;
    }

    public boolean f() {
        a aVar = this.f14843a;
        if (aVar == null) {
            return false;
        }
        int iC = aVar.c();
        if (iC == -1 || this.f14844b) {
            a(f.d(b().i()));
            return false;
        }
        if (iC < -1) {
            return false;
        }
        return a();
    }

    public boolean g() {
        a aVar = this.f14843a;
        if (aVar == null || aVar.c() < -1) {
            return false;
        }
        this.f14844b = this.f14843a.a() == -1;
        return a();
    }

    public void a(int i) {
        i.a().a(a.C0543a.a(b().i(), i));
    }

    public void a(int i, boolean z) {
        i.a().a(a.C0543a.a(b().i(), i), z);
    }

    final void a(com.netease.nimlib.biz.d.a aVar) {
        aVar.i().b();
        i.a().a(this);
    }
}
