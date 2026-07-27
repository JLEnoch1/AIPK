package defpackage;

import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public final class hl2 implements ct1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f21920b;

    public hl2(@NonNull Object obj) {
        this.f21920b = pz2.d(obj);
    }

    @Override // defpackage.ct1
    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(this.f21920b.toString().getBytes(ct1.f19930a));
    }

    @Override // defpackage.ct1
    public boolean equals(Object obj) {
        if (obj instanceof hl2) {
            return this.f21920b.equals(((hl2) obj).f21920b);
        }
        return false;
    }

    @Override // defpackage.ct1
    public int hashCode() {
        return this.f21920b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f21920b + '}';
    }
}
