package defpackage;

import com.bouncycastle.math.a;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes6.dex */
public interface fq4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lb5 f20886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final lb5 f20887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final lb5 f20888c;
    public static final lb5 d;
    public static final lb5 e;
    public static final lb5 f;
    public static final lb5 g;

    static {
        lb5 lb5Var = new lb5("1.2.643.2.2");
        f20886a = new lb5(lb5Var, "9");
        if (!lb5.p(AgooConstants.ACK_REMOVE_PACKAGE, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.ACK_REMOVE_PACKAGE, " not a valid OID branch"));
        }
        if (!lb5.p(AgooConstants.REPORT_MESSAGE_NULL, 0)) {
            throw new IllegalArgumentException(a.a("string ", AgooConstants.REPORT_MESSAGE_NULL, " not a valid OID branch"));
        }
        if (!lb5.p("31.1", 0)) {
            throw new IllegalArgumentException(a.a("string ", "31.1", " not a valid OID branch"));
        }
        if (!lb5.p("31.2", 0)) {
            throw new IllegalArgumentException(a.a("string ", "31.2", " not a valid OID branch"));
        }
        if (!lb5.p("31.3", 0)) {
            throw new IllegalArgumentException(a.a("string ", "31.3", " not a valid OID branch"));
        }
        if (!lb5.p("31.4", 0)) {
            throw new IllegalArgumentException(a.a("string ", "31.4", " not a valid OID branch"));
        }
        if (!lb5.p("20", 0)) {
            throw new IllegalArgumentException(a.a("string ", "20", " not a valid OID branch"));
        }
        lb5Var.t();
        f20887b = new lb5(lb5Var, "19");
        if (!lb5.p("4", 0)) {
            throw new IllegalArgumentException(a.a("string ", "4", " not a valid OID branch"));
        }
        if (!lb5.p("3", 0)) {
            throw new IllegalArgumentException(a.a("string ", "3", " not a valid OID branch"));
        }
        if (!lb5.p("30.1", 0)) {
            throw new IllegalArgumentException(a.a("string ", "30.1", " not a valid OID branch"));
        }
        lb5Var.t();
        if (!lb5.p("32.2", 0)) {
            throw new IllegalArgumentException(a.a("string ", "32.2", " not a valid OID branch"));
        }
        if (!lb5.p("32.3", 0)) {
            throw new IllegalArgumentException(a.a("string ", "32.3", " not a valid OID branch"));
        }
        if (!lb5.p("32.4", 0)) {
            throw new IllegalArgumentException(a.a("string ", "32.4", " not a valid OID branch"));
        }
        if (!lb5.p("32.5", 0)) {
            throw new IllegalArgumentException(a.a("string ", "32.5", " not a valid OID branch"));
        }
        if (!lb5.p("33.1", 0)) {
            throw new IllegalArgumentException(a.a("string ", "33.1", " not a valid OID branch"));
        }
        if (!lb5.p("33.2", 0)) {
            throw new IllegalArgumentException(a.a("string ", "33.2", " not a valid OID branch"));
        }
        if (!lb5.p("33.3", 0)) {
            throw new IllegalArgumentException(a.a("string ", "33.3", " not a valid OID branch"));
        }
        f20888c = new lb5(lb5Var, "35.1");
        d = new lb5(lb5Var, "35.2");
        e = new lb5(lb5Var, "35.3");
        f = new lb5(lb5Var, "36.0");
        g = new lb5(lb5Var, "36.1");
        if (!lb5.p("36.0", 0)) {
            throw new IllegalArgumentException(a.a("string ", "36.0", " not a valid OID branch"));
        }
        if (!lb5.p("36.1", 0)) {
            throw new IllegalArgumentException(a.a("string ", "36.1", " not a valid OID branch"));
        }
    }
}
