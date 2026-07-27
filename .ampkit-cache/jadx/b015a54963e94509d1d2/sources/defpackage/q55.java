package defpackage;

import com.bouncycastle.math.a;

/* JADX INFO: loaded from: classes.dex */
public interface q55 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lb5 f25459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final lb5 f25460b;

    static {
        if (!lb5.r("2.5.4.3")) {
            throw new IllegalArgumentException(a.a("string ", "2.5.4.3", " not an OID"));
        }
        if (!lb5.r("2.5.4.6")) {
            throw new IllegalArgumentException(a.a("string ", "2.5.4.6", " not an OID"));
        }
        if (!lb5.r("2.5.4.7")) {
            throw new IllegalArgumentException(a.a("string ", "2.5.4.7", " not an OID"));
        }
        if (!lb5.r("2.5.4.8")) {
            throw new IllegalArgumentException(a.a("string ", "2.5.4.8", " not an OID"));
        }
        if (!lb5.r("2.5.4.10")) {
            throw new IllegalArgumentException(a.a("string ", "2.5.4.10", " not an OID"));
        }
        if (!lb5.r("2.5.4.11")) {
            throw new IllegalArgumentException(a.a("string ", "2.5.4.11", " not an OID"));
        }
        f25459a = new lb5("2.5.4.20");
        f25460b = new lb5("2.5.4.41");
        if (!lb5.r("1.3.14.3.2.26")) {
            throw new IllegalArgumentException(a.a("string ", "1.3.14.3.2.26", " not an OID"));
        }
        if (!lb5.r("1.3.36.3.2.1")) {
            throw new IllegalArgumentException(a.a("string ", "1.3.36.3.2.1", " not an OID"));
        }
        if (!lb5.r("1.3.36.3.3.1.2")) {
            throw new IllegalArgumentException(a.a("string ", "1.3.36.3.3.1.2", " not an OID"));
        }
        if (!lb5.r("2.5.8.1.1")) {
            throw new IllegalArgumentException(a.a("string ", "2.5.8.1.1", " not an OID"));
        }
        if (!lb5.r("1.3.6.1.5.5.7")) {
            throw new IllegalArgumentException(a.a("string ", "1.3.6.1.5.5.7", " not an OID"));
        }
        if (!lb5.p("1", 0)) {
            throw new IllegalArgumentException(a.a("string ", "1", " not a valid OID branch"));
        }
        if (!lb5.r("2.5.29")) {
            throw new IllegalArgumentException(a.a("string ", "2.5.29", " not an OID"));
        }
        if (!lb5.p("48", 0)) {
            throw new IllegalArgumentException(a.a("string ", "48", " not a valid OID branch"));
        }
        a.a("1.3.6.1.5.5.7", ".", "48");
        if (!lb5.p("2", 0)) {
            throw new IllegalArgumentException(a.a("string ", "2", " not a valid OID branch"));
        }
        if (!lb5.p("1", 0)) {
            throw new IllegalArgumentException(a.a("string ", "1", " not a valid OID branch"));
        }
    }
}
