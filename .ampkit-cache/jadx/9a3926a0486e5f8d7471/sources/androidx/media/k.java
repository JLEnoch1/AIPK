package androidx.media;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
class k implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2116c;

    k(String str, int i6, int i7) {
        this.f2114a = str;
        this.f2115b = i6;
        this.f2116c = i7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return TextUtils.equals(this.f2114a, kVar.f2114a) && this.f2115b == kVar.f2115b && this.f2116c == kVar.f2116c;
    }

    public int hashCode() {
        return d0.d.b(this.f2114a, Integer.valueOf(this.f2115b), Integer.valueOf(this.f2116c));
    }
}
