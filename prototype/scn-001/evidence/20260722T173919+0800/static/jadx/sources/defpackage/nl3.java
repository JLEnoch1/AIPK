package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class nl3 implements xr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f24599a;

    public nl3(String str) {
        this.f24599a = (String) kz2.g(str);
    }

    @Override // defpackage.xr
    public String a() {
        return this.f24599a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof nl3) {
            return this.f24599a.equals(((nl3) obj).f24599a);
        }
        return false;
    }

    public int hashCode() {
        return this.f24599a.hashCode();
    }

    public String toString() {
        return this.f24599a;
    }
}
