package cn.sharesdk.framework.b.b;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class e extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f2706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f2707c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f2708a;

    @Override // cn.sharesdk.framework.b.b.c
    protected String a() {
        return "[EXT]";
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected void a(long j) {
        f2707c = j;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected int b() {
        return 5000;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected int c() {
        return 5;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected long d() {
        return f2706b;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected long e() {
        return f2707c;
    }

    @Override // cn.sharesdk.framework.b.b.c
    protected void f() {
        f2706b++;
    }

    @Override // cn.sharesdk.framework.b.b.c
    public boolean g() {
        cn.sharesdk.framework.b.a.e eVarA = cn.sharesdk.framework.b.a.e.a();
        f2706b = eVarA.j("insertExitEventCount");
        f2707c = eVarA.i("lastInsertExitEventTime");
        return super.g();
    }

    @Override // cn.sharesdk.framework.b.b.c
    public void h() {
        super.h();
        cn.sharesdk.framework.b.a.e eVarA = cn.sharesdk.framework.b.a.e.a();
        eVarA.a("lastInsertExitEventTime", Long.valueOf(f2707c));
        eVarA.a("insertExitEventCount", f2706b);
    }

    @Override // cn.sharesdk.framework.b.b.c
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append('|');
        if (!TextUtils.isEmpty(this.l)) {
            sb.append(this.l);
        }
        sb.append('|');
        sb.append(Math.round(this.f2708a / 1000.0f));
        return sb.toString();
    }
}
