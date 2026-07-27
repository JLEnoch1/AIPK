package com.netease.nimlib.net.b.c;

import java.net.SocketAddress;

/* JADX INFO: loaded from: classes4.dex */
public class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.netease.nimlib.net.b.a.d f15798a;

    @Override // com.netease.nimlib.net.b.c.g
    public boolean a(SocketAddress socketAddress) throws Exception {
        g gVarF = this.f15798a.f();
        if (gVarF == null) {
            return false;
        }
        try {
            return gVarF.a(socketAddress);
        } catch (Throwable th) {
            gVarF.a(th);
            return false;
        }
    }

    @Override // com.netease.nimlib.net.b.c.g
    public void a(com.netease.nimlib.net.b.a.c cVar) {
        g gVarF = this.f15798a.f();
        if (gVarF != null) {
            try {
                gVarF.a(cVar);
            } catch (Throwable th) {
                this.f15798a.j().a(th);
            }
        }
    }

    @Override // com.netease.nimlib.net.b.c.g
    public void a(Object obj, com.netease.nimlib.net.b.a.c cVar) {
        g gVarF = this.f15798a.f();
        if (gVarF != null) {
            try {
                gVarF.a(obj, cVar);
            } catch (Throwable th) {
                this.f15798a.j().a(th);
            }
        }
    }

    @Override // com.netease.nimlib.net.b.c.c
    public void a(Throwable th) {
        if (this.f15798a.b() == null || this.f15798a.b().j() == null) {
            return;
        }
        this.f15798a.b().j().a(th);
    }

    @Override // com.netease.nimlib.net.b.c.c
    public void a(com.netease.nimlib.net.b.a.d dVar) {
        this.f15798a = dVar;
    }
}
