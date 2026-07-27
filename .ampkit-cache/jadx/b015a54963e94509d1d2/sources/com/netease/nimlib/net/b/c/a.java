package com.netease.nimlib.net.b.c;

/* JADX INFO: loaded from: classes4.dex */
public class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.netease.nimlib.net.b.a.d f15797a;

    @Override // com.netease.nimlib.net.b.c.d
    public void a(Object obj) {
        d dVarE = this.f15797a.e();
        if (dVarE != null) {
            try {
                dVarE.a(obj);
            } catch (Throwable th) {
                dVarE.a(th);
            }
        }
    }

    @Override // com.netease.nimlib.net.b.c.d
    public void k() {
        d dVarE = this.f15797a.e();
        if (dVarE != null) {
            try {
                dVarE.k();
            } catch (Throwable th) {
                dVarE.a(th);
            }
        }
    }

    @Override // com.netease.nimlib.net.b.c.d
    public void l() {
        d dVarE = this.f15797a.e();
        if (dVarE != null) {
            try {
                dVarE.l();
            } catch (Throwable th) {
                dVarE.a(th);
            }
        }
    }

    @Override // com.netease.nimlib.net.b.c.c
    public void a(Throwable th) {
        if (this.f15797a.b() == null || this.f15797a.b().j() == null) {
            return;
        }
        this.f15797a.b().j().a(th);
    }

    @Override // com.netease.nimlib.net.b.c.c
    public void a(com.netease.nimlib.net.b.a.d dVar) {
        this.f15797a = dVar;
    }
}
