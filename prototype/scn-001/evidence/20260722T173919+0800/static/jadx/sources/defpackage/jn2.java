package defpackage;

/* JADX INFO: loaded from: classes4.dex */
class jn2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    long f23122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f23123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f23124c;
    int d;

    jn2(String str) {
        this.f23124c = str;
    }

    void a(int i) {
        this.d = i;
    }

    void b(long j) {
        this.f23122a = j;
    }

    void c(String str) {
        this.f23123b = str;
    }

    boolean d() {
        return this.f23122a > System.currentTimeMillis();
    }

    void e() {
        this.f23122a = 0L;
    }
}
