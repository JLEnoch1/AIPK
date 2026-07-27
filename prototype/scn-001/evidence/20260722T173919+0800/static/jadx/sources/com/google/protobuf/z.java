package com.google.protobuf;

/* JADX INFO: loaded from: classes4.dex */
public class z {
    private static final o e = o.b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteString f11786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o f11787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected volatile k0 f11788c;
    private volatile ByteString d;

    protected void a(k0 k0Var) {
        if (this.f11788c != null) {
            return;
        }
        synchronized (this) {
            if (this.f11788c != null) {
                return;
            }
            try {
                if (this.f11786a != null) {
                    this.f11788c = k0Var.g().a(this.f11786a, this.f11787b);
                    this.d = this.f11786a;
                } else {
                    this.f11788c = k0Var;
                    this.d = ByteString.EMPTY;
                }
            } catch (InvalidProtocolBufferException unused) {
                this.f11788c = k0Var;
                this.d = ByteString.EMPTY;
            }
        }
    }

    public int b() {
        if (this.d != null) {
            return this.d.size();
        }
        ByteString byteString = this.f11786a;
        if (byteString != null) {
            return byteString.size();
        }
        if (this.f11788c != null) {
            return this.f11788c.b();
        }
        return 0;
    }

    public k0 c(k0 k0Var) {
        a(k0Var);
        return this.f11788c;
    }

    public k0 d(k0 k0Var) {
        k0 k0Var2 = this.f11788c;
        this.f11786a = null;
        this.d = null;
        this.f11788c = k0Var;
        return k0Var2;
    }

    public ByteString e() {
        if (this.d != null) {
            return this.d;
        }
        ByteString byteString = this.f11786a;
        if (byteString != null) {
            return byteString;
        }
        synchronized (this) {
            if (this.d != null) {
                return this.d;
            }
            if (this.f11788c == null) {
                this.d = ByteString.EMPTY;
            } else {
                this.d = this.f11788c.a();
            }
            return this.d;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        k0 k0Var = this.f11788c;
        k0 k0Var2 = zVar.f11788c;
        return (k0Var == null && k0Var2 == null) ? e().equals(zVar.e()) : (k0Var == null || k0Var2 == null) ? k0Var != null ? k0Var.equals(zVar.c(k0Var.e())) : c(k0Var2.e()).equals(k0Var2) : k0Var.equals(k0Var2);
    }

    public int hashCode() {
        return 1;
    }
}
