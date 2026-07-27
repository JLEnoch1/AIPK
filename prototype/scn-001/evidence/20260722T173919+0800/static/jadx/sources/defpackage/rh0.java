package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class rh0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f25915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f25916c;

    public rh0(String str, @Nullable String str2, @Nullable String str3) {
        this.f25914a = str;
        this.f25915b = str2;
        this.f25916c = str3;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rh0.class != obj.getClass()) {
            return false;
        }
        rh0 rh0Var = (rh0) obj;
        return p54.c(this.f25914a, rh0Var.f25914a) && p54.c(this.f25915b, rh0Var.f25915b) && p54.c(this.f25916c, rh0Var.f25916c);
    }

    public int hashCode() {
        int iHashCode = this.f25914a.hashCode() * 31;
        String str = this.f25915b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f25916c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
