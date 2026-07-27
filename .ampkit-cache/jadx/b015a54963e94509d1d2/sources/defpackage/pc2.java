package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class pc2 implements xr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<xr> f25211a;

    @Override // defpackage.xr
    public String a() {
        return this.f25211a.get(0).a();
    }

    public List<xr> b() {
        return this.f25211a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof pc2) {
            return this.f25211a.equals(((pc2) obj).f25211a);
        }
        return false;
    }

    public int hashCode() {
        return this.f25211a.hashCode();
    }

    public String toString() {
        return "MultiCacheKey:" + this.f25211a.toString();
    }
}
