package freemarker.core;

import defpackage.ap2;
import defpackage.fq2;
import freemarker.template.Version;

/* JADX INFO: loaded from: classes5.dex */
class m6 implements fq2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f21134c;
    private final boolean d;
    private final boolean e;
    private c f;
    private Integer g;
    private ap2 h;
    private Boolean i;
    private Integer j;
    private final Version k;

    void a(c cVar) {
        if (this.f == null) {
            this.f = cVar;
        }
    }

    void b(int i) {
        if (this.g == null) {
            this.g = Integer.valueOf(i);
        }
    }

    void c(ap2 ap2Var) {
        if (this.h == null) {
            this.h = ap2Var;
        }
    }

    void d(boolean z) {
        if (this.i == null) {
            this.i = Boolean.valueOf(z);
        }
    }

    void e(int i) {
        if (this.j == null) {
            this.j = Integer.valueOf(i);
        }
    }

    @Override // defpackage.fq2
    public ap2 f() {
        ap2 ap2Var = this.h;
        if (ap2Var != null) {
            return ap2Var;
        }
        throw new IllegalStateException();
    }

    @Override // defpackage.fq2
    public boolean g() {
        Boolean bool = this.i;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw new IllegalStateException();
    }

    @Override // defpackage.fq2
    public boolean h() {
        return this.d;
    }

    @Override // defpackage.fq2
    public int i() {
        Integer num = this.j;
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException();
    }

    @Override // defpackage.fq2
    public boolean k() {
        return this.e;
    }

    @Override // defpackage.fq2
    public int l() {
        Integer num = this.g;
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException();
    }

    @Override // defpackage.fq2
    public Version n() {
        return this.k;
    }

    @Override // defpackage.fq2
    public int o() {
        return this.f21133b;
    }

    @Override // defpackage.fq2
    public int p() {
        return this.f21134c;
    }

    @Override // defpackage.fq2
    public c q() {
        c cVar = this.f;
        if (cVar != null) {
            return cVar;
        }
        throw new IllegalStateException();
    }

    @Override // defpackage.fq2
    public int s() {
        return this.f21132a;
    }
}
