package defpackage;

import com.bouncycastle.math.a;

/* JADX INFO: loaded from: classes5.dex */
public interface yo4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lb5 f28476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final lb5 f28477b;

    static {
        lb5 lb5Var = new lb5("1.3.6.1.4.1.8301.3.1.3.5.3.2");
        f28476a = lb5Var;
        if (!lb5.p("1", 0)) {
            throw new IllegalArgumentException(a.a("string ", "1", " not a valid OID branch"));
        }
        lb5Var.t();
        if (!lb5.p("2", 0)) {
            throw new IllegalArgumentException(a.a("string ", "2", " not a valid OID branch"));
        }
        lb5Var.t();
        if (!lb5.p("3", 0)) {
            throw new IllegalArgumentException(a.a("string ", "3", " not a valid OID branch"));
        }
        lb5Var.t();
        if (!lb5.p("4", 0)) {
            throw new IllegalArgumentException(a.a("string ", "4", " not a valid OID branch"));
        }
        lb5Var.t();
        if (!lb5.p("5", 0)) {
            throw new IllegalArgumentException(a.a("string ", "5", " not a valid OID branch"));
        }
        lb5Var.t();
        lb5 lb5Var2 = new lb5("1.3.6.1.4.1.8301.3.1.3.3");
        f28477b = lb5Var2;
        if (!lb5.p("1", 0)) {
            throw new IllegalArgumentException(a.a("string ", "1", " not a valid OID branch"));
        }
        lb5Var2.t();
        if (!lb5.p("2", 0)) {
            throw new IllegalArgumentException(a.a("string ", "2", " not a valid OID branch"));
        }
        lb5Var2.t();
        if (!lb5.p("3", 0)) {
            throw new IllegalArgumentException(a.a("string ", "3", " not a valid OID branch"));
        }
        lb5Var2.t();
        if (!lb5.p("4", 0)) {
            throw new IllegalArgumentException(a.a("string ", "4", " not a valid OID branch"));
        }
        lb5Var2.t();
        if (!lb5.p("5", 0)) {
            throw new IllegalArgumentException(a.a("string ", "5", " not a valid OID branch"));
        }
        lb5Var2.t();
        if (!lb5.r("1.3.6.1.4.1.8301.3.1.3.4.1")) {
            throw new IllegalArgumentException(a.a("string ", "1.3.6.1.4.1.8301.3.1.3.4.1", " not an OID"));
        }
        if (!lb5.r("1.3.6.1.4.1.8301.3.1.3.4.2")) {
            throw new IllegalArgumentException(a.a("string ", "1.3.6.1.4.1.8301.3.1.3.4.2", " not an OID"));
        }
    }
}
