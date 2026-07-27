package b0;

import android.util.Base64;
import d0.i;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f2983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2984e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f2985f;

    public d(String str, String str2, String str3, List list) {
        this.f2980a = (String) i.c(str);
        this.f2981b = (String) i.c(str2);
        this.f2982c = (String) i.c(str3);
        this.f2983d = (List) i.c(list);
        this.f2985f = a(str, str2, str3);
    }

    private String a(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    public List b() {
        return this.f2983d;
    }

    public int c() {
        return this.f2984e;
    }

    String d() {
        return this.f2985f;
    }

    public String e() {
        return this.f2980a;
    }

    public String f() {
        return this.f2981b;
    }

    public String g() {
        return this.f2982c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f2980a + ", mProviderPackage: " + this.f2981b + ", mQuery: " + this.f2982c + ", mCertificates:");
        for (int i6 = 0; i6 < this.f2983d.size(); i6++) {
            sb.append(" [");
            List list = (List) this.f2983d.get(i6);
            for (int i7 = 0; i7 < list.size(); i7++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString((byte[]) list.get(i7), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f2984e);
        return sb.toString();
    }
}
