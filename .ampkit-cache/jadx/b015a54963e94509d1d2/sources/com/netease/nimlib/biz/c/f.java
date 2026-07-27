package com.netease.nimlib.biz.c;

import android.util.SparseArray;
import com.netease.nimlib.biz.e.d.l;
import com.netease.nimlib.biz.e.d.s;
import com.netease.nimlib.v2.l.a.ab;
import com.netease.nimlib.v2.l.c.ad;
import com.netease.nimlib.v2.l.c.u;
import com.netease.nimlib.v2.l.c.v;
import com.netease.nimlib.v2.l.c.w;

/* JADX INFO: loaded from: classes4.dex */
class f extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SparseArray<Class<? extends com.netease.nimlib.biz.e.a>> f14409a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static f f14410a = new f();
    }

    private void b() {
        this.f14409a.append(e.a((byte) 4, (byte) 1), com.netease.nimlib.push.a.c.g.class);
        this.f14409a.append(e.a((byte) 4, (byte) 2), com.netease.nimlib.push.a.c.g.class);
    }

    @Override // com.netease.nimlib.biz.c.e
    protected void a() {
        a(com.netease.nimlib.push.a.c.d.class, new com.netease.nimlib.push.a.a.b(true));
        a(com.netease.nimlib.biz.e.i.a.class, new com.netease.nimlib.push.a.a.a());
        a(com.netease.nimlib.push.a.c.g.class, new com.netease.nimlib.push.a.a.d(true));
        a(com.netease.nimlib.push.a.c.e.class, new com.netease.nimlib.push.a.a.c());
        a(com.netease.nimlib.push.a.c.i.class, new com.netease.nimlib.push.a.a.e(true));
        a(l.class, (com.netease.nimlib.biz.c.a) null);
        a(s.class, (com.netease.nimlib.biz.c.a) null);
        a(u.class, new com.netease.nimlib.push.a.a.b(true));
        a(v.class, new com.netease.nimlib.v2.l.a.u());
        a(com.netease.nimlib.v2.l.c.b.class, new com.netease.nimlib.v2.l.a.b());
        a(w.class, new com.netease.nimlib.v2.l.a.v());
        a(ad.class, new ab(true));
    }

    boolean f(com.netease.nimlib.push.packet.a aVar) {
        return (a(aVar) && this.f14409a.get(e.e(aVar)) == null) ? false : true;
    }

    private f() {
        this.f14409a = new SparseArray<>();
        b();
    }
}
