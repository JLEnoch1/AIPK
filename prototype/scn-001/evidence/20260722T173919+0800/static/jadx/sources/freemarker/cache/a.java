package freemarker.cache;

import defpackage.wt3;

/* JADX INFO: loaded from: classes5.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f20902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final wt3 f20903b;

    Object a() {
        return this.f20902a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return aVar.f20903b.equals(this.f20903b) && aVar.f20902a.equals(this.f20902a);
    }

    public int hashCode() {
        return this.f20903b.hashCode() + (this.f20902a.hashCode() * 31);
    }

    public String toString() {
        return this.f20902a.toString();
    }
}
