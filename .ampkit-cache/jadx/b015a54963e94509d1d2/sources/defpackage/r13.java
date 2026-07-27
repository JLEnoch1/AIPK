package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class r13 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f25783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f25784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f25785c;

    @Nullable
    public final String d;

    @Nullable
    public final String e;

    public r13(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.f25783a = str;
        this.f25784b = str2;
        this.f25785c = str3;
        this.d = str4;
        this.e = str5;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r13)) {
            return false;
        }
        r13 r13Var = (r13) obj;
        return p54.c(this.f25783a, r13Var.f25783a) && p54.c(this.f25784b, r13Var.f25784b) && p54.c(this.f25785c, r13Var.f25785c) && p54.c(this.d, r13Var.d) && p54.c(this.e, r13Var.e);
    }

    public int hashCode() {
        String str = this.f25783a;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f25784b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f25785c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }
}
