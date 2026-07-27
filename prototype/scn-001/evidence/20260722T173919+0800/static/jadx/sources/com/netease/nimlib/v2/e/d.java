package com.netease.nimlib.v2.e;

/* JADX INFO: loaded from: classes4.dex */
public class d extends com.netease.nimlib.v2.q.c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.netease.nimlib.net.a.b.c<Object> f17201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f17202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f17203c;
    private b d;
    private volatile boolean e;

    public d(b bVar, Object obj, com.netease.nimlib.net.a.b.c<Object> cVar) {
        super(null, null);
        this.f17202b = 0L;
        this.f17203c = null;
        this.e = false;
        this.d = bVar;
        this.f17203c = obj;
        this.f17201a = cVar;
    }

    public long a() {
        return this.f17202b;
    }

    @Override // com.netease.nimlib.v2.q.c.b
    public void b() {
        this.e = true;
        this.d.a((com.netease.nimlib.v2.q.c.b) this);
        com.netease.nimlib.net.a.b.c<Object> cVar = this.f17201a;
        if (cVar != null) {
            cVar.a(this.f17203c);
        }
    }

    @Override // com.netease.nimlib.v2.q.c.b
    public boolean c() {
        return this.e;
    }

    @Override // com.netease.nimlib.v2.q.c.b, java.lang.Runnable
    public void run() {
    }

    public void a(long j) {
        this.f17202b = j;
    }
}
