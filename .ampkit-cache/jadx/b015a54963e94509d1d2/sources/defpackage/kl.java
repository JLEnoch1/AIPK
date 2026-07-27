package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class kl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23394c;
    public final int d;

    public kl(String str, String str2, int i, int i2) {
        this.f23392a = str;
        this.f23393b = str2;
        this.f23394c = i;
        this.d = i2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kl)) {
            return false;
        }
        kl klVar = (kl) obj;
        return this.f23394c == klVar.f23394c && this.d == klVar.d && sl2.a(this.f23392a, klVar.f23392a) && sl2.a(this.f23393b, klVar.f23393b);
    }

    public int hashCode() {
        return sl2.b(this.f23392a, this.f23393b, Integer.valueOf(this.f23394c), Integer.valueOf(this.d));
    }
}
