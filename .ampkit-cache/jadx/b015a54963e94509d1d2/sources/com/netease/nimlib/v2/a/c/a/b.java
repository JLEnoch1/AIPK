package com.netease.nimlib.v2.a.c.a;

import androidx.annotation.NonNull;
import com.netease.nimlib.v2.a.c.a.a;
import com.netease.nimlib.v2.a.c.a.c;
import com.netease.nimlib.v2.a.c.b.d;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b<T> {
    public abstract void a(a aVar);

    public final void a(T t, boolean z, boolean z2, boolean z3) {
        a((a) new a.C0580a(t, z, z2, true, z3));
    }

    public final void b(com.netease.nimlib.biz.e.a aVar) {
        a((a) new c.e(aVar));
    }

    public final void c(@NonNull com.netease.nimlib.biz.e.a aVar) {
        a((a) new c.d(aVar));
    }

    public final void e() {
        a((a) new c.f());
    }

    public final void p() {
        a((a) new a.b());
    }

    public final void q() {
        a((a) new c.a());
    }

    public final void a(com.netease.nimlib.biz.e.a aVar) {
        a((a) new c.C0581c(aVar));
    }

    public final void a(T t) {
        a((a) new c.g(t));
    }

    public final synchronized void a(d.a aVar) {
        com.netease.nimlib.log.c.b.a.d("V2LoginEventTrigger", String.format("onDisconnect %s", aVar));
        a((a) new c.b(aVar));
    }
}
