package freemarker.cache;

import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes5.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final URL f20912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private URLConnection f20913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f20914c;

    Boolean a() {
        return this.f20914c;
    }

    void b(boolean z) {
        URLConnection uRLConnection = this.f20913b;
        if (uRLConnection != null) {
            uRLConnection.setUseCaches(z);
            this.f20914c = Boolean.valueOf(z);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f20912a.equals(((e) obj).f20912a);
        }
        return false;
    }

    public int hashCode() {
        return this.f20912a.hashCode();
    }

    public String toString() {
        return this.f20912a.toString();
    }
}
