package cn.sharesdk.framework.b.b;

/* JADX INFO: loaded from: classes.dex */
public class d extends c {
    private static int d;
    private static long m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2705c = "";

    @Override // cn.sharesdk.framework.b.b.c
    protected String a() {
        return "[EVT]";
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected void a(long j) {
        m = j;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected int b() {
        return 5000;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected int c() {
        return 30;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected long d() {
        return d;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected long e() {
        return m;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected void f() {
        d++;
    }

    @Override // cn.sharesdk.framework.b.b.c
    public String toString() {
        return super.toString() + '|' + this.f2703a + '|' + this.f2704b + '|' + this.f2705c;
    }
}
