package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public final class g63 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f21459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f21460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f21461c;

    public g63(File file, long j, String str) {
        pn1.f(file, "screenshot");
        this.f21459a = file;
        this.f21460b = j;
        this.f21461c = str;
    }

    public final String a() {
        return this.f21461c;
    }

    public final File b() {
        return this.f21459a;
    }

    public final long c() {
        return this.f21460b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g63)) {
            return false;
        }
        g63 g63Var = (g63) obj;
        return pn1.a(this.f21459a, g63Var.f21459a) && this.f21460b == g63Var.f21460b && pn1.a(this.f21461c, g63Var.f21461c);
    }

    public int hashCode() {
        int iHashCode = ((this.f21459a.hashCode() * 31) + lr4.a(this.f21460b)) * 31;
        String str = this.f21461c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ReplayFrame(screenshot=" + this.f21459a + ", timestamp=" + this.f21460b + ", screen=" + this.f21461c + ')';
    }
}
