package com.netease.nimlib.biz.b;

/* JADX INFO: loaded from: classes4.dex */
public class c extends com.netease.nimlib.net.a.b.f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.netease.nimlib.net.a.b.c<Object> f14386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f14387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f14388c;
    private volatile boolean d;

    public c(Object obj, com.netease.nimlib.net.a.b.c<Object> cVar) {
        super(null, null);
        this.f14387b = 0L;
        this.f14388c = null;
        this.d = false;
        this.f14388c = obj;
        this.f14386a = cVar;
    }

    public long a() {
        return this.f14387b;
    }

    @Override // com.netease.nimlib.net.a.b.f.b
    public void b() {
        this.d = true;
        b.a().a((com.netease.nimlib.net.a.b.f.b) this);
        com.netease.nimlib.net.a.b.c<Object> cVar = this.f14386a;
        if (cVar != null) {
            cVar.a(this.f14388c);
        }
    }

    @Override // com.netease.nimlib.net.a.b.f.b
    public boolean c() {
        return this.d;
    }

    @Override // com.netease.nimlib.net.a.b.f.b, java.lang.Runnable
    public void run() {
    }

    public void a(long j) {
        this.f14387b = j;
    }
}
