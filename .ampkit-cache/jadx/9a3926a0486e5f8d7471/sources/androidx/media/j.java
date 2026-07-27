package androidx.media;

import android.media.session.MediaSessionManager;

/* JADX INFO: loaded from: classes.dex */
final class j implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final MediaSessionManager.RemoteUserInfo f2113a;

    j(String str, int i6, int i7) {
        i.a();
        this.f2113a = h.a(str, i6, i7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            return this.f2113a.equals(((j) obj).f2113a);
        }
        return false;
    }

    public int hashCode() {
        return d0.d.b(this.f2113a);
    }
}
