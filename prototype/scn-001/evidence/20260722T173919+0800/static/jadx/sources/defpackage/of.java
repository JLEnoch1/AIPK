package defpackage;

import android.net.Uri;
import com.fluttercandies.photo_manager.core.utils.IDBUtils;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final class of {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f24811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f24813c;
    private final long d;
    private final int e;
    private final int f;
    private final int g;
    private final String h;
    private final long i;
    private final int j;
    private Double k;
    private Double l;
    private final String m;
    private final String n;

    public of(long j, String str, long j2, long j3, int i, int i2, int i3, String str2, long j4, int i4, Double d, Double d2, String str3, String str4) {
        pn1.f(str, FileAttachment.KEY_PATH);
        pn1.f(str2, "displayName");
        this.f24811a = j;
        this.f24812b = str;
        this.f24813c = j2;
        this.d = j3;
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.h = str2;
        this.i = j4;
        this.j = i4;
        this.k = d;
        this.l = d2;
        this.m = str3;
        this.n = str4;
    }

    public final long a() {
        return this.d;
    }

    public final String b() {
        return this.h;
    }

    public final long c() {
        return this.f24813c;
    }

    public final int d() {
        return this.f;
    }

    public final long e() {
        return this.f24811a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof of)) {
            return false;
        }
        of ofVar = (of) obj;
        return this.f24811a == ofVar.f24811a && pn1.a(this.f24812b, ofVar.f24812b) && this.f24813c == ofVar.f24813c && this.d == ofVar.d && this.e == ofVar.e && this.f == ofVar.f && this.g == ofVar.g && pn1.a(this.h, ofVar.h) && this.i == ofVar.i && this.j == ofVar.j && pn1.a(this.k, ofVar.k) && pn1.a(this.l, ofVar.l) && pn1.a(this.m, ofVar.m) && pn1.a(this.n, ofVar.n);
    }

    public final Double f() {
        return this.k;
    }

    public final Double g() {
        return this.l;
    }

    public final int getType() {
        return this.g;
    }

    public final String h() {
        return this.n;
    }

    public int hashCode() {
        int iA = ((((((((((((((((((lr4.a(this.f24811a) * 31) + this.f24812b.hashCode()) * 31) + lr4.a(this.f24813c)) * 31) + lr4.a(this.d)) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h.hashCode()) * 31) + lr4.a(this.i)) * 31) + this.j) * 31;
        Double d = this.k;
        int iHashCode = (iA + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.l;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        String str = this.m;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.n;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final long i() {
        return this.i;
    }

    public final int j() {
        return this.j;
    }

    public final String k() {
        return this.f24812b;
    }

    public final String l() {
        return IDBUtils.f9182a.f() ? this.m : new File(this.f24812b).getParent();
    }

    public final Uri m() {
        o62 o62Var = o62.f24744a;
        return o62Var.c(this.f24811a, o62Var.a(this.g));
    }

    public final int n() {
        return this.e;
    }

    public String toString() {
        return "AssetEntity(id=" + this.f24811a + ", path=" + this.f24812b + ", duration=" + this.f24813c + ", createDt=" + this.d + ", width=" + this.e + ", height=" + this.f + ", type=" + this.g + ", displayName=" + this.h + ", modifiedDate=" + this.i + ", orientation=" + this.j + ", lat=" + this.k + ", lng=" + this.l + ", androidQRelativePath=" + this.m + ", mimeType=" + this.n + ')';
    }

    public /* synthetic */ of(long j, String str, long j2, long j3, int i, int i2, int i3, String str2, long j4, int i4, Double d, Double d2, String str3, String str4, int i5, ce0 ce0Var) {
        this(j, str, j2, j3, i, i2, i3, str2, j4, i4, (i5 & 1024) != 0 ? null : d, (i5 & 2048) != 0 ? null : d2, (i5 & 4096) != 0 ? null : str3, (i5 & 8192) != 0 ? null : str4);
    }
}
