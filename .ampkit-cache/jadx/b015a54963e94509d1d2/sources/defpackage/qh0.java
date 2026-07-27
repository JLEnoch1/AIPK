package defpackage;

import com.umeng.analytics.pro.f;

/* JADX INFO: loaded from: classes4.dex */
public final class qh0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f25573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f25574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f25575c;

    private qh0(Class<?> cls, int i, int i2) {
        this.f25573a = (Class) oz2.c(cls, "Null dependency anInterface.");
        this.f25574b = i;
        this.f25575c = i2;
    }

    private static String a(int i) {
        if (i == 0) {
            return "direct";
        }
        if (i == 1) {
            return f.M;
        }
        if (i == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i);
    }

    public static qh0 g(Class<?> cls) {
        return new qh0(cls, 1, 0);
    }

    public static qh0 h(Class<?> cls) {
        return new qh0(cls, 1, 1);
    }

    public static qh0 i(Class<?> cls) {
        return new qh0(cls, 2, 0);
    }

    public Class<?> b() {
        return this.f25573a;
    }

    public boolean c() {
        return this.f25575c == 2;
    }

    public boolean d() {
        return this.f25575c == 0;
    }

    public boolean e() {
        return this.f25574b == 1;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof qh0)) {
            return false;
        }
        qh0 qh0Var = (qh0) obj;
        return this.f25573a == qh0Var.f25573a && this.f25574b == qh0Var.f25574b && this.f25575c == qh0Var.f25575c;
    }

    public boolean f() {
        return this.f25574b == 2;
    }

    public int hashCode() {
        return ((((this.f25573a.hashCode() ^ 1000003) * 1000003) ^ this.f25574b) * 1000003) ^ this.f25575c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f25573a);
        sb.append(", type=");
        int i = this.f25574b;
        sb.append(i == 1 ? "required" : i == 0 ? "optional" : "set");
        sb.append(", injection=");
        sb.append(a(this.f25575c));
        sb.append("}");
        return sb.toString();
    }
}
