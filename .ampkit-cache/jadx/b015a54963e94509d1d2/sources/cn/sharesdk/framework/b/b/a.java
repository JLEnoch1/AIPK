package cn.sharesdk.framework.b.b;

/* JADX INFO: loaded from: classes.dex */
public class a extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f2697c;
    private static long d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2699b;

    @Override // cn.sharesdk.framework.b.b.c
    protected String a() {
        return "[API]";
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected void a(long j) {
        d = j;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected int b() {
        return 5000;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected int c() {
        return 50;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected long d() {
        return f2697c;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected long e() {
        return d;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected void f() {
        f2697c++;
    }

    @Override // cn.sharesdk.framework.b.b.c
    public String toString() {
        return super.toString() + '|' + this.f2698a + '|' + this.f2699b;
    }
}
