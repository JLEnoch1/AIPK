package defpackage;

import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
final class kx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23749b;

    kx(String str, String str2) {
        this.f23748a = str;
        this.f23749b = str2;
    }

    public String a() {
        return this.f23749b;
    }

    public String b() {
        return this.f23748a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kx)) {
            return false;
        }
        kx kxVar = (kx) obj;
        return tl2.a(b(), kxVar.b()) && tl2.a(a(), kxVar.a());
    }

    public int hashCode() {
        return tl2.b(b(), a());
    }
}
