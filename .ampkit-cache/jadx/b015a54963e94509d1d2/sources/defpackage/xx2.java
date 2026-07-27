package defpackage;

import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
public class xx2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zx2 f27891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ay2 f27892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zx2 f27893c;
    private final c72 d;
    private final zx2 e;
    private final ay2 f;
    private final zx2 g;
    private final ay2 h;
    private final String i;
    private final int j;
    private final int k;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private zx2 f27894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ay2 f27895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private zx2 f27896c;
        private c72 d;
        private zx2 e;
        private ay2 f;
        private zx2 g;
        private ay2 h;
        private String i;
        private int j;
        private int k;

        public xx2 l() {
            return new xx2(this);
        }

        private b() {
        }
    }

    public static b l() {
        return new b();
    }

    public int a() {
        return this.k;
    }

    public int b() {
        return this.j;
    }

    public zx2 c() {
        return this.f27891a;
    }

    public ay2 d() {
        return this.f27892b;
    }

    public String e() {
        return this.i;
    }

    public zx2 f() {
        return this.f27893c;
    }

    public zx2 g() {
        return this.e;
    }

    public ay2 h() {
        return this.f;
    }

    public c72 i() {
        return this.d;
    }

    public zx2 j() {
        return this.g;
    }

    public ay2 k() {
        return this.h;
    }

    private xx2(b bVar) {
        if (z21.d()) {
            z21.a("PoolConfig()");
        }
        this.f27891a = bVar.f27894a == null ? vd0.a() : bVar.f27894a;
        this.f27892b = bVar.f27895b == null ? df2.h() : bVar.f27895b;
        this.f27893c = bVar.f27896c == null ? xe0.b() : bVar.f27896c;
        this.d = bVar.d == null ? bf2.b() : bVar.d;
        this.e = bVar.e == null ? of0.a() : bVar.e;
        this.f = bVar.f == null ? df2.h() : bVar.f;
        this.g = bVar.g == null ? wd0.a() : bVar.g;
        this.h = bVar.h == null ? df2.h() : bVar.h;
        this.i = bVar.i == null ? "legacy" : bVar.i;
        this.j = bVar.j;
        this.k = bVar.k > 0 ? bVar.k : 4194304;
        if (z21.d()) {
            z21.b();
        }
    }
}
